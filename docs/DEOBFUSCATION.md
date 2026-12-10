# De-obfuscation notes

The released `hwelladdon-0.1.0-final.jar` (39 classes, ~296 KB) was protected with
**Stringer Java Obfuscator**. This document records every protection layer found in the
jar and how each was reversed for this reconstruction.

## Protection layers

| Layer | Where | What it does | How it was reversed |
|---|---|---|---|
| String encryption (condy) | 322 `CONSTANT_Dynamic` entries across 30 classes | Strings are stored as byte arrays plus two int keys; a per-class bootstrap method (`X.c/e/f/h/...`) decrypts them lazily via `invokedynamic` | The exact static args (2 ints + ciphertext) were extracted from every constant pool with an ASM pass, then the ORIGINAL bootstrap methods were invoked on a sandboxed JVM with generated stubs for Meteor/Minecraft types — 330 strings recovered verbatim |
| Integer encryption | `G` class | FNV-1a hash of the class name → table lookup → `value ^ seed`; used for every int literal | Seed tables dumped from a live `G` instance |
| Integrity check | `I` class + `289084b5-….bin` | A 2 652-byte table of 39 records (SHA-256 of each class file + an int). `I.b(Class, int)` re-hashes the caller's class file at runtime and NPEs the decode if the hash does not match | Table parsed and verified against the shipped class files; all 39 hashes match |
| Control-flow obfuscation | every method | flattened switches, opaque predicates, `GOTO` jumps | decompiled with Vineflower 1.10.1, which structures them cleanly |
| Name obfuscation | `com.hwell.hwelladdon.obf.*` | single-letter class names (`A`–`Z`, `a`–`z`) | renamed from the module names recovered by decryption (see docs/MODULES.md) |

## The bootstrap-method decode (core of this work)

1. **Constant-pool dump** — `tools`-equivalent of `DumpDyn.java` (ASM 9.7) walks every
   class file and records each dynamic constant: name (`s$0`, `s$1`, …), BSM owner
   (`com.hwell.hwelladdon.obf.X`), and static arguments (`int k1`, `int k2`, the
   encrypted string).
2. **Stub generation** — `GenStubs.java` synthesises empty classes for all 154 external
   types the addon references (Meteor, Minecraft intermediary names, Brigadier, JOML,
   SLF4J…), each with the exact method/field signatures the addon invokes, with correct
   static/instance modifiers. This lets every obf class initialise *far enough* to
   compute its decode tables without a real Minecraft instance.
3. **Decode run** — each class is loaded with `-Xverify:none` (stub signatures are
   intentionally wrong for the verifier, but irrelevant to the decode math), and its
   BSM is invoked reflectively with the recorded arguments. The bootstrap returns the
   plaintext string.

The decrypted strings are what name the modules — this is how `obf.B` became
`DropInvModule` (`"hwell-drop-inv"`), and so on for the whole catalogue.

## The integrity table

`289084b5-8da0-44cd-aa0b-fa7a02887cff.bin` holds 39 records of 68 bytes:

```
SHA-256 hex (64 bytes) + 4-byte int
```

`I` reads it as `(sha256(classfile bytes), int)`. During de-obfuscation every shipped
class file was hashed — **39/39 matched**, i.e. the jar in this archive is exactly the
build the integrity table covers.

## Final rewrite pass

After the decode pass the sources were **fully rewritten as clean idiomatic Java**:
- flattened `while(true){switch}` dispatchers removed (83 method CFGs recovered and
  re-linearised from runtime seed values dumped via reflection),
- every `G`/`I` integer-seed expression removed,
- fields and methods carry real names (settings named after their setting ids),
- `StringDecrypt`/`IntegrityCheck` are gone from the build — only this document
  describes them.

Behaviour follows the original bytecode: guard chains, state machines and Minecraft
intermediary calls (`method_*`/`field_*`) are preserved 1:1 from the traces.

## Known limitations

- Comments and local-variable names are lost (no debug info in the jar).
- A handful of very large methods (e.g. `KillAuraModule`) keep the flattened switch
  structure with `GOTO`-recovered labels where Vineflower could not fully reduce them.
- Sources reference Minecraft **intermediary** names (`class_310` = `MinecraftClient`),
  exactly as the shipped jar was compiled.
