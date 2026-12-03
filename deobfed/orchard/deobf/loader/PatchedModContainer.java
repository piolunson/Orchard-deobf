package orchard.deobf.loader;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00ba
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.util.Optional;
import java.util.Set;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.fabricmc.loader.impl.ModContainerImpl;
import net.fabricmc.loader.impl.discovery.ModCandidateImpl;

final class PatchedModContainer extends ModContainerImpl {
    private final ModContainerImpl a;
    private final Set b;

    private PatchedModContainer(ModCandidateImpl var1, ModContainerImpl var2, Set var3) {
        super(var1);
        this.a = var2;
        this.b = var3;
    }

    public Optional findPath(String param1) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 00: ldc 1773200632
        // 02: istore 3
        // 03: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 06: istore 2
        // 07: aload 0
        // 08: iload 2
        // 09: ifne 6b
        // 0c: getfield orchard/deobf/loader/PatchedModContainer.b Ljava/util/Set;
        // 0f: aload 1
        // 10: iload 3
        // 11: ldc 1773366193
        // 13: ixor
        // 14: iload 3
        // 15: ldc 1773970425
        // 17: ixor
        // 18: iadd
        // 19: ifge 1e
        // 1c: aconst_null
        // 1d: athrow
        // 1e: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
        // 23: ifeq 6a
        // 26: goto 38
        // 29: iload 3
        // 2a: ldc 1773187362
        // 2c: ixor
        // 2d: iload 3
        // 2e: ldc 1773200633
        // 30: ixor
        // 31: ior
        // 32: ifne 37
        // 35: aconst_null
        // 36: athrow
        // 37: athrow
        // 38: aload 0
        // 39: getfield orchard/deobf/loader/PatchedModContainer.a Lnet/fabricmc/loader/impl/ModContainerImpl;
        // 3c: aload 1
        // 3d: iload 3
        // 3e: ldc 1773204288
        // 40: ixor
        // 41: iload 3
        // 42: ldc 1773200633
        // 44: ixor
        // 45: ior
        // 46: ifne 4b
        // 49: aconst_null
        // 4a: athrow
        // 4b: invokevirtual net/fabricmc/loader/impl/ModContainerImpl.findPath (Ljava/lang/String;)Ljava/util/Optional;
        // 4e: goto 7d
        // 51: iload 3
        // 52: ldc 1773200402
        // 54: ixor
        // 55: iload 3
        // 56: ldc 1773200402
        // 58: ixor
        // 59: iload 3
        // 5a: ldc 1773200633
        // 5c: ixor
        // 5d: iadd
        // 5e: imul
        // 5f: iload 3
        // 60: ldc 1773200634
        // 62: ixor
        // 63: irem
        // 64: ifeq 69
        // 67: aconst_null
        // 68: athrow
        // 69: athrow
        // 6a: aload 0
        // 6b: aload 1
        // 6c: iload 3
        // 6d: ldc 1773180547
        // 6f: ixor
        // 70: iload 3
        // 71: ldc 1773200633
        // 73: ixor
        // 74: ior
        // 75: ifne 7a
        // 78: aconst_null
        // 79: athrow
        // 7a: invokespecial net/fabricmc/loader/impl/ModContainerImpl.findPath (Ljava/lang/String;)Ljava/util/Optional;
        // 7d: iload 3
        // 7e: ldc 1773664105
        // 80: ixor
        // 81: iload 3
        // 82: ldc 1773379993
        // 84: ixor
        // 85: iadd
        // 86: ifge 8b
        // 89: aconst_null
        // 8a: athrow
        // 8b: areturn
    }

    public ModOrigin getOrigin() {
        if ((516195310 ^ 516203000 | 516195310 ^ 516195311) == 0) {
            throw null;
        } else {
            return this.a.getOrigin();
        }
    }
}
