import org.objectweb.asm.*;
import java.util.*;
import java.util.jar.*;
import java.io.*;

/** Generate empty stub classes for every external (non-com.hwell) class
 *  referenced by the jar, INCLUDING the exact method/field signatures that
 *  the obf classes invoke on them (from full bytecode scan). Stubs return
 *  null/0/false. This lets <clinit> of the obf classes run far enough to
 *  compute the decode tables without any Meteor/Minecraft dependency. */
public class GenStubs {
    // owner -> (methodName+desc -> isMethod)
    static Map<String, Map<String, String>> needed = new LinkedHashMap<>();
    static Map<String, String> supers = new HashMap<>();       // ext owner -> super (if ext)
    static Map<String, List<String>> ifaces = new HashMap<>();

    public static void main(String[] args) throws Exception {
        String jarPath = args[0], outDir = args[1];
        Set<String> internal = new HashSet<>();
        try (JarFile jar = new JarFile(jarPath)) {
            var es = jar.entries();
            while (es.hasMoreElements()) {
                JarEntry je = es.nextElement();
                if (!je.getName().endsWith(".class")) continue;
                internal.add(je.getName().replace(".class", ""));
                byte[] data = jar.getInputStream(je).readAllBytes();
                ClassReader cr = new ClassReader(data);
                cr.accept(new ClassVisitor(Opcodes.ASM9) {
                    public void visit(int v, int a, String name, String superName, String[] ifs) {
                        if (superName != null) {
                            note(superName);
                            supers.putIfAbsent(superName, "java/lang/Object");
                        }
                        for (String i : ifs) { note(i); ifaces.computeIfAbsent(i, k -> new ArrayList<>()).add(name); }
                    }
                    public MethodVisitor visitMethod(int a, String n, String d, String s, String[] ex) {
                        for (String t : typesOf(d)) if (!t.startsWith("com/hwell")) note(t);
                        for (String e2 : (ex == null ? new String[0] : ex)) note(e2);
                        return new MethodVisitor(Opcodes.ASM9) {
                            void owner(String o, String n2, String d2, boolean isStatic) {
                                if (o.startsWith("[") || o.startsWith("java/") || o.startsWith("jdk/")) return;
                                if (o.startsWith("com/hwell")) return; // internal
                                needed.computeIfAbsent(o, k -> new LinkedHashMap<String,String>()).putIfAbsent(n2 + d2, isStatic ? "M" : "m");
                            }
                            public void visitMethodInsn(int op, String owner, String n2, String d2, boolean itf) {
                                boolean st = op == Opcodes.INVOKESTATIC;
                                if (owner.equals("com/mojang/logging/LogUtils") && n2.equals("getLogger")) {
                                    needed.computeIfAbsent(owner, k -> new LinkedHashMap<String,String>()).put(n2 + d2, "M");
                                    return;
                                }
                                owner(owner, n2, d2, st);
                            }
                            public void visitFieldInsn(int op, String owner, String n2, String d2) {
                                if (owner.startsWith("com/hwell") || owner.startsWith("[")) return;
                                boolean st = op == Opcodes.GETSTATIC || op == Opcodes.PUTSTATIC;
                                needed.computeIfAbsent(owner, k -> new LinkedHashMap<String,String>()).put(n2 + ":" + d2, st ? "F" : "f");
                            }
                        };
                    }
                }, 0);
            }
        }
        // pool-level class refs (from DumpRefs2 output) — every referenced class exists as stub
        if (args.length > 2) {
            for (String line : java.nio.file.Files.readAllLines(java.nio.file.Paths.get(args[2]))) {
                String t = line.trim();
                if (t.isEmpty() || t.startsWith("[")) continue;
                needed.computeIfAbsent(t, k -> new LinkedHashMap<String,String>());
            }
        }
        // outer classes of every referenced inner (InnerClasses resolution at link time)
        Set<String> outers = new HashSet<>();
        for (String o : needed.keySet()) {
            int d = o.lastIndexOf('$');
            if (d > 0) outers.add(o.substring(0, d));
        }
        for (String o : outers) needed.computeIfAbsent(o, k -> new LinkedHashMap<String,String>());
        // remove internals from needed
        needed.keySet().removeAll(internal);
        // also stub superclasses of external classes we stub? not needed for loading.
        int files = 0;
        for (Map.Entry<String, Map<String, String>> en : needed.entrySet()) {
            String owner = en.getKey();
            if (owner.startsWith("java/") || owner.startsWith("jdk/") || owner.startsWith("javax/")
                || owner.startsWith("sun/") || owner.startsWith("com/sun/")) continue;
            // real external classes (meteor, mojang, net.minecraft, org.joml...)
            String cw = owner.replace('.', '/');
            ClassWriter w = new ClassWriter(0);
            String superCls = supers.getOrDefault(owner, "java/lang/Object");
            w.visit(Opcodes.V21, Opcodes.ACC_PUBLIC, cw, null, superCls, null);
            for (Map.Entry<String, String> m : en.getValue().entrySet()) {
                String sig = m.getKey();
                if (m.getValue().equals("f") || m.getValue().equals("F")) {
                    String[] parts = sig.split(":", 2);
                    int fAcc = Opcodes.ACC_PUBLIC | (m.getValue().equals("F") ? Opcodes.ACC_STATIC : 0);
                    w.visitField(fAcc, parts[0], parts[1], null, null).visitEnd();
                } else {
                    String name = sig.substring(0, sig.indexOf('('));
                    String desc = sig.substring(sig.indexOf('('));
                    boolean isStatic = m.getValue().equals("M");
                    addStubMethod(w, name, desc, isStatic);
                }
            }
            // always add no-arg ctor
            addStubMethod(w, "<init>", "()V", false);
            if (owner.contains("LogUtils")) System.out.println("DBG owner=" + owner + " sigs: " + en.getValue());
            if (owner.contains("LogUtils")) System.out.println("DBG owner=" + owner + " sigs: " + en.getValue());
            w.visitEnd();
            File f = new File(outDir, cw + ".class");
            f.getParentFile().mkdirs();
            try (FileOutputStream fos = new FileOutputStream(f)) { fos.write(w.toByteArray()); }
            files++;
        }
        System.out.println("stub files: " + files + " for " + needed.size() + " external owners");
    }
    static int[] maxes(String desc) {
        // returns {maxStack, maxLocals} respecting param sizes
        int locals = 1; // this
        int i = 1; // skip '('
        while (desc.charAt(i) != ')') {
            char c = desc.charAt(i);
            if (c == 'L') { while (desc.charAt(i) != ';') i++; locals += 1; }
            else if (c == 'J' || c == 'D') { locals += 2; }
            else locals += 1;
            i++;
        }
        return new int[]{2, Math.max(locals, 1)};
    }
    static void addStubMethod(ClassWriter w, String name, String desc, boolean isStatic) {
        String ret = desc.substring(desc.indexOf(')') + 1);
        int acc = Opcodes.ACC_PUBLIC | (isStatic ? Opcodes.ACC_STATIC : 0);
        if (name.equals("<init>") || name.equals("<clinit>")) {
            MethodVisitor mv = w.visitMethod(Opcodes.ACC_PUBLIC, name, desc, null, null);
            mv.visitCode();
            int[] mx = maxes(desc);
            if (name.equals("<init>")) { mv.visitVarInsn(Opcodes.ALOAD, 0); mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false); }
            mv.visitInsn(Opcodes.RETURN);
            mv.visitMaxs(1, mx[1]);
            mv.visitEnd();
            return;
        }
        MethodVisitor mv = w.visitMethod(acc, name, desc, null, null);
        mv.visitCode();
        int[] mxx = maxes(desc);
        int loc = isStatic && mxx[1] > 1 ? mxx[1] - 1 : mxx[1];
        switch (ret.charAt(0)) {
            case 'V': mv.visitInsn(Opcodes.RETURN); break;
            case 'I', 'Z', 'B', 'C', 'S': mv.visitInsn(Opcodes.ICONST_0); mv.visitInsn(Opcodes.IRETURN); break;
            case 'J': mv.visitInsn(Opcodes.LCONST_0); mv.visitInsn(Opcodes.LRETURN); break;
            case 'F': mv.visitInsn(Opcodes.FCONST_0); mv.visitInsn(Opcodes.FRETURN); break;
            case 'D': mv.visitInsn(Opcodes.DCONST_0); mv.visitInsn(Opcodes.DRETURN); break;
            default: mv.visitInsn(Opcodes.ACONST_NULL); mv.visitInsn(Opcodes.ARETURN); break;
        }
        int[] mx = maxes(desc); mv.visitMaxs(Math.max(2, mx[0]), mx[1]);
        mv.visitEnd();
    }
    static void note(String x) { if (x != null && !x.isEmpty()) needed.computeIfAbsent(x, k -> new LinkedHashMap<String,String>()); }
    static List<String> typesOf(String desc) {
        List<String> out = new ArrayList<>();
        if (desc == null) return out;
        int i = 0;
        while (i < desc.length()) {
            char c = desc.charAt(i);
            if (c == 'L') {
                int e = desc.indexOf(';', i);
                if (e > 0) { out.add(desc.substring(i + 1, e)); i = e + 1; }
                else i = desc.length();
            } else i++;
        }
        return out;
    }
}
