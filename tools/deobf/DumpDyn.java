import org.objectweb.asm.*;
import java.util.*;
import java.util.jar.*;
import java.io.*;

/** Dump every dynamic-constant ldc: condy name, BSM owner/method/desc, and the
 *  exact static arguments (ints + encrypted string). Output JSON lines. */
public class DumpDyn {
    public static void main(String[] args) throws Exception {
        try (JarFile jar = new JarFile(args[0])) {
            java.util.Enumeration<JarEntry> es = jar.entries();
            java.io.PrintWriter out = new java.io.PrintWriter(new OutputStreamWriter(new FileOutputStream(args[1]), "UTF-8"));
            out.write("{");
            boolean firstClass = true;
            while (es.hasMoreElements()) {
                JarEntry je = es.nextElement();
                if (!je.getName().endsWith(".class")) continue;
                byte[] data = jar.getInputStream(je).readAllBytes();
                ClassReader cr = new ClassReader(data);
                final String cls = je.getName().replace('/', '.');
                final List<String> entries = new ArrayList<>();
                cr.accept(new ClassVisitor(Opcodes.ASM9) {
                    public MethodVisitor visitMethod(int a, final String mname, String d, String s, String[] ex) {
                        return new MethodVisitor(Opcodes.ASM9) {
                            public void visitLdcInsn(Object cst) {
                                if (cst instanceof ConstantDynamic) {
                                    ConstantDynamic cd = (ConstantDynamic) cst;
                                    StringBuilder ints = new StringBuilder();
                                    String str = "";
                                    int n = cd.getBootstrapMethodArgumentCount();
                                    for (int i = 0; i < n; i++) {
                                        Object o = cd.getBootstrapMethodArgument(i);
                                        if (o instanceof Integer in) { if (ints.length()>0) ints.append(", "); ints.append(in); }
                                        else if (o instanceof String s2) str = s2;
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("      {\"method\": \"").append(esc(mname)).append("\", \"name\": \"").append(esc(cd.getName()))
                                      .append("\", \"desc\": \"").append(esc(cd.getDescriptor())).append("\", \"bsm\": \"")
                                      .append(esc(cd.getBootstrapMethod().getOwner().replace('/','.'))).append('.').append(cd.getBootstrapMethod().getName())
                                      .append("\", \"ints\": [").append(ints).append("], \"str\": \"").append(esc(str)).append("\"}");
                                    entries.add(sb.toString());
                                }
                            }
                        };
                    }
                }, ClassReader.SKIP_FRAMES);
                if (!entries.isEmpty()) {
                    if (!firstClass) out.write(",");
                    firstClass = false;
                    out.write("    \"" + cls + "\": [");
                    for (int i = 0; i < entries.size(); i++) {
                        out.write(entries.get(i));
                        if (i < entries.size()-1) out.write(",");
                    }
                    out.write("\n    ]");
                }
            }
            out.write("}");
            out.close();
            System.out.println("dumped to " + args[1]);
        }
    }
    static String esc(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '"' || c == '\\') sb.append('\\').append(c);
            else if (c < 0x20 || c > 0x7e) sb.append(String.format("\\u%04x", (int) c));
            else sb.append(c);
        }
        return sb.toString();
    }
}
