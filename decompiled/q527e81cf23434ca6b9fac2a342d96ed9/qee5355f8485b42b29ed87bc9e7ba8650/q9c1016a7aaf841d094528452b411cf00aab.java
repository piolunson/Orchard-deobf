package q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650;

import java.lang.StackWalker.StackFrame;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.fabricmc.loader.api.metadata.ModDependency;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.fabricmc.loader.impl.ModContainerImpl;
import net.fabricmc.loader.impl.discovery.ModCandidateImpl;
import net.fabricmc.loader.impl.metadata.LoaderModMetadata;

final class q9c1016a7aaf841d094528452b411cf00aab {
    private static final long[] aa;
    private static final Long[] ab;
    private static final long ba;
    private final FabricLoaderImpl bb;
    private static final Object[] aaaa;
    private static final int[] bba;
    private static final String[] aaa;
    private final ModContainerImpl b;
    private static final Integer[] aab;
    private final Path aba;
    private static final Integer[] abb;
    private static final String[] baa;
    private static final long[] a;
    private static final String[] bbb;
    private static final long[] bab;

    private static boolean aa(String var0, ModDependency var1) {
        int var2 = 466407088;
        String var10000 = var1.getModId();
        if ((var2 ^ 466401074 | var2 ^ 466407089) == 0) {
            throw null;
        } else {
            boolean var3 = var10000.equals(var0);
            if ((var2 ^ 466407001) * ((var2 ^ 466407001) + (var2 ^ 466407089)) % (var2 ^ 466407090) != 0) {
                throw null;
            } else {
                return var3;
            }
        }
    }

    private q9c1016a7aaf841d094528452b411cf00aab(FabricLoaderImpl var1, ModContainerImpl var2, Path var3) {
        this.bb = var1;
        this.b = var2;
        this.aba = var3;
    }

    private static long ab(int var0, long var1) {
        int var4 = 1210683439;
        int var10000 = var0 ^ (int)var1;
        int var10002 = var4 ^ 911884594;
        if ((var4 ^ 1210489838) + (var4 ^ 1210290891) < 0) {
            throw null;
        } else {
            var10000 ^= aabb(1851385339, var10002);
            var10002 = var4 ^ 1853043008;
            if ((var4 ^ 1210704312 | var4 ^ 1210683438) == 0) {
                throw null;
            } else {
                int var3 = var10000 & aabb(1851385338, var10002);
                if (ab[var3] == null) {
                    long var7 = a[var3] ^ var1;
                    if ((var4 ^ 1210706417 | var4 ^ 1210683438) == 0) {
                        throw null;
                    }

                    ab[var3] = var7;
                }

                return ab[var3];
            }
        }
    }

    private Map ba() throws q9c1016a7aaf841d094528452b411cf00bab {
        int var3 = 1332874663;
        int var2 = 1332874662;

        Map var10000;
        try {
            int var10002 = var3 ^ -839236836;
            if ((var3 ^ 1332899720 | var3 ^ var2) == 0) {
                throw null;
            }

            int var10001 = aabb(1851385337, var10002);
            if ((var3 ^ 1332883947 | var3 ^ var2) == 0) {
                throw null;
            }

            var10001 = aaaa(var10001, 4574319508406825525L);
            int var10003 = var3 ^ 2117481750;
            if ((var3 ^ 1332874492) * ((var3 ^ 1332874492) + (var3 ^ var2)) % (var3 ^ 1332874661) != 0) {
                throw null;
            }

            var10002 = aabb(1851385336, var10003);
            if ((var3 ^ 1333699654) + (var3 ^ 1332958518) < 0) {
                throw null;
            }

            var10002 = aaaa(var10002, 6135087420043359742L);
            if ((var3 ^ 1333160918) + (var3 ^ 1333493454) < 0) {
                throw null;
            }

            Field var1 = FabricLoaderImpl.class.getDeclaredField(aaba(var10001, var10002));
            if ((var3 ^ 1332902702 | var3 ^ var2) == 0) {
                throw null;
            }

            var1.setAccessible(true);
            if ((var3 ^ 1332874371) * ((var3 ^ 1332874371) + (var3 ^ var2)) % (var3 ^ 1332874661) != 0) {
                throw null;
            }

            var10000 = (Map)var1.get(this.bb);
        } catch (RuntimeException | ReflectiveOperationException var4) {
            if ((var3 ^ 1332874403) * ((var3 ^ 1332874403) + (var3 ^ var2)) % (var3 ^ 1332874661) != 0) {
                throw null;
            }

            throw abb(var4);
        }

        if ((var3 ^ 1332899899 | var3 ^ var2) == 0) {
            throw null;
        } else {
            return var10000;
        }
    }

    private static Boolean bb(Stream var0) {
        Predicate var10001 = q9c1016a7aaf841d094528452b411cf00aab::aba;
        if ((-52644955 ^ -52628218 | -52644955 ^ -52644956) == 0) {
            throw null;
        } else {
            return var0.anyMatch(var10001);
        }
    }

    private static int aaa(int param0, long param1) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 00: ldc 8610596
        // 02: istore 6
        // 04: ldc 8610597
        // 06: istore 5
        // 08: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.a I
        // 0b: istore 3
        // 0c: iload 0
        // 0d: lload 1
        // 0e: ldc 1851385343
        // 10: iload 5
        // 12: ldc 1413130182
        // 14: ixor
        // 15: iload 5
        // 17: ldc 8607878
        // 19: ixor
        // 1a: iload 5
        // 1c: iload 6
        // 1e: ixor
        // 1f: ior
        // 20: ifne 25
        // 23: aconst_null
        // 24: athrow
        // 25: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 28: ldc2_w 7240184812287215910
        // 2b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // 2e: land
        // 2f: l2i
        // 30: ixor
        // 31: ldc 1851385342
        // 33: iload 5
        // 35: ldc 1949966414
        // 37: ixor
        // 38: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3b: ldc2_w 8317697560380699293
        // 3e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 41: ixor
        // 42: istore 4
        // 44: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abb [Ljava/lang/Integer;
        // 47: iload 3
        // 48: ifne c2
        // 4b: iload 4
        // 4d: aaload
        // 4e: ifnonnull bf
        // 51: goto 71
        // 54: iload 5
        // 56: ldc 8610385
        // 58: ixor
        // 59: iload 5
        // 5b: ldc 8610385
        // 5d: ixor
        // 5e: iload 5
        // 60: iload 6
        // 62: ixor
        // 63: iadd
        // 64: imul
        // 65: iload 5
        // 67: ldc 8610599
        // 69: ixor
        // 6a: irem
        // 6b: ifeq 70
        // 6e: aconst_null
        // 6f: athrow
        // 70: athrow
        // 71: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abb [Ljava/lang/Integer;
        // 74: iload 4
        // 76: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bab [J
        // 79: iload 4
        // 7b: laload
        // 7c: lload 1
        // 7d: lxor
        // 7e: l2i
        // 7f: iload 5
        // 81: ldc 8610696
        // 83: ixor
        // 84: iload 5
        // 86: ldc 8610696
        // 88: ixor
        // 89: iload 5
        // 8b: iload 6
        // 8d: ixor
        // 8e: iadd
        // 8f: imul
        // 90: iload 5
        // 92: ldc 8610599
        // 94: ixor
        // 95: irem
        // 96: ifeq 9b
        // 99: aconst_null
        // 9a: athrow
        // 9b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
        // 9e: aastore
        // 9f: goto bf
        // a2: iload 5
        // a4: ldc 8610729
        // a6: ixor
        // a7: iload 5
        // a9: ldc 8610729
        // ab: ixor
        // ac: iload 5
        // ae: iload 6
        // b0: ixor
        // b1: iadd
        // b2: imul
        // b3: iload 5
        // b5: ldc 8610599
        // b7: ixor
        // b8: irem
        // b9: ifeq be
        // bc: aconst_null
        // bd: athrow
        // be: athrow
        // bf: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abb [Ljava/lang/Integer;
        // c2: iload 4
        // c4: aaload
        // c5: iload 5
        // c7: ldc 9120929
        // c9: ixor
        // ca: iload 5
        // cc: ldc 8609057
        // ce: ixor
        // cf: iadd
        // d0: ifge d5
        // d3: aconst_null
        // d4: athrow
        // d5: invokevirtual java/lang/Integer.intValue ()I
        // d8: iload 5
        // da: ldc 8610572
        // dc: ixor
        // dd: iload 5
        // df: ldc 8610572
        // e1: ixor
        // e2: iload 5
        // e4: iload 6
        // e6: ixor
        // e7: iadd
        // e8: imul
        // e9: iload 5
        // eb: ldc 8610599
        // ed: ixor
        // ee: irem
        // ef: ifeq f4
        // f2: aconst_null
        // f3: athrow
        // f4: ireturn
    }

    private ModContainerImpl aab(ModContainerImpl param1, String param2, ModContainerImpl param3) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 00: ldc 1691896416
        // 02: istore 5
        // 04: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 07: istore 4
        // 09: aload 3
        // 0a: iload 4
        // 0c: ifne 2f
        // 0f: aload 0
        // 10: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.b Lnet/fabricmc/loader/impl/ModContainerImpl;
        // 13: if_acmpne 32
        // 16: goto 2a
        // 19: iload 5
        // 1b: ldc 1691420697
        // 1d: ixor
        // 1e: iload 5
        // 20: ldc 1691885552
        // 22: ixor
        // 23: iadd
        // 24: ifge 29
        // 27: aconst_null
        // 28: athrow
        // 29: athrow
        // 2a: aload 1
        // 2b: goto 2f
        // 2e: athrow
        // 2f: goto 33
        // 32: aload 3
        // 33: iload 5
        // 35: ldc 1691896539
        // 37: ixor
        // 38: iload 5
        // 3a: ldc 1691896539
        // 3c: ixor
        // 3d: iload 5
        // 3f: ldc 1691896417
        // 41: ixor
        // 42: iadd
        // 43: imul
        // 44: iload 5
        // 46: ldc 1691896418
        // 48: ixor
        // 49: irem
        // 4a: ifeq 4f
        // 4d: aconst_null
        // 4e: athrow
        // 4f: areturn
    }

    private static String abaa(char var0, int var1, char var2) {
        int var11 = 49832873;
        int var3 = var2 ^ '裏';
        char[] var4 = bbb[var3].toCharArray();
        StackTraceElement[] var5 = (StackTraceElement[])aaaa[var3];
        StackTraceElement[] var6;
        if (var5 != null) {
            var6 = var5;
        } else {
            Throwable var10000 = new Throwable();
            if ((var11 ^ 50000653) + (var11 ^ 49386985) < 0) {
                throw null;
            }

            var6 = var10000.getStackTrace();
            aaaa[var3] = var6;
        }

        StackTraceElement var7 = var6[1];
        if ((var11 ^ 49552361) + (var11 ^ 49846157) < 0) {
            throw null;
        } else {
            String var18 = var7.getClassName();
            if ((var11 ^ 49832625) * ((var11 ^ 49832625) + (var11 ^ 49832872)) % (var11 ^ 49832875) != 0) {
                throw null;
            } else {
                int var19 = var18.hashCode();
                if ((var11 ^ 49832576) * ((var11 ^ 49832576) + (var11 ^ 49832872)) % (var11 ^ 49832875) != 0) {
                    throw null;
                } else {
                    String var10001 = var7.getMethodName();
                    if ((var11 ^ 49832792) * ((var11 ^ 49832792) + (var11 ^ 49832872)) % (var11 ^ 49832875) != 0) {
                        throw null;
                    } else {
                        int var8 = (var19 ^ var10001.hashCode()) >> 16 ^ 3057;
                        int var9 = 0;

                        do {
                            int var10 = var4[var9] - '耋';
                            var10 ^= 32661;
                            var10 += 57696;
                            var10 += 36462;
                            var10 -= 45477;
                            var10 -= 867;
                            var10 -= 24095;
                            var4[var9] = (char)(var10 ^ var8 ^ var0 ^ var1 >> 16);
                        } while (++var9 < var4.length);

                        var18 = new String(var4);
                        if ((var11 ^ 49814216 | var11 ^ 49832872) == 0) {
                            throw null;
                        } else {
                            var18 = var18.intern();
                            if ((var11 ^ 49730893) + (var11 ^ 50058944) < 0) {
                                throw null;
                            } else {
                                return var18;
                            }
                        }
                    }
                }
            }
        }
    }

    private static boolean aba(StackFrame param0) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 000: ldc_w 427118690
        // 003: istore 3
        // 004: ldc_w 427118691
        // 007: istore 2
        // 008: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 00b: istore 1
        // 00c: aload 0
        // 00d: iload 3
        // 00e: ldc_w 427109632
        // 011: ixor
        // 012: iload 3
        // 013: iload 2
        // 014: ixor
        // 015: ior
        // 016: ifne 01b
        // 019: aconst_null
        // 01a: athrow
        // 01b: invokeinterface java/lang/StackWalker$StackFrame.getClassName ()Ljava/lang/String; 1
        // 020: ldc net/fabricmc/loader/impl/FabricLoaderImpl
        // 022: iload 3
        // 023: ldc_w 427119078
        // 026: ixor
        // 027: iload 3
        // 028: ldc_w 427119078
        // 02b: ixor
        // 02c: iload 3
        // 02d: iload 2
        // 02e: ixor
        // 02f: iadd
        // 030: imul
        // 031: iload 3
        // 032: ldc_w 427118688
        // 035: ixor
        // 036: irem
        // 037: ifeq 03c
        // 03a: aconst_null
        // 03b: athrow
        // 03c: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
        // 03f: iload 1
        // 040: ifne 0d8
        // 043: iload 3
        // 044: ldc_w 426800891
        // 047: ixor
        // 048: iload 3
        // 049: ldc_w 427150370
        // 04c: ixor
        // 04d: iadd
        // 04e: ifge 053
        // 051: aconst_null
        // 052: athrow
        // 053: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
        // 056: ifeq 104
        // 059: goto 06b
        // 05c: iload 3
        // 05d: ldc_w 427113134
        // 060: ixor
        // 061: iload 3
        // 062: iload 2
        // 063: ixor
        // 064: ior
        // 065: ifne 06a
        // 068: aconst_null
        // 069: athrow
        // 06a: athrow
        // 06b: aload 0
        // 06c: invokeinterface java/lang/StackWalker$StackFrame.getMethodName ()Ljava/lang/String; 1
        // 071: ldc_w 1851385341
        // 074: iload 3
        // 075: ldc_w -720869792
        // 078: ixor
        // 079: iload 3
        // 07a: ldc_w 427089379
        // 07d: ixor
        // 07e: iload 3
        // 07f: ldc_w 426901126
        // 082: ixor
        // 083: iadd
        // 084: ifge 089
        // 087: aconst_null
        // 088: athrow
        // 089: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 08c: ldc2_w 7511100137835728838
        // 08f: iload 3
        // 090: ldc_w 427123954
        // 093: ixor
        // 094: iload 3
        // 095: ldc_w 427014435
        // 098: ixor
        // 099: iadd
        // 09a: ifge 09f
        // 09d: aconst_null
        // 09e: athrow
        // 09f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0a2: ldc_w 1851385340
        // 0a5: iload 3
        // 0a6: ldc_w 1112911734
        // 0a9: ixor
        // 0aa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0ad: ldc2_w 2476554679293285457
        // 0b0: iload 3
        // 0b1: ldc_w 427239947
        // 0b4: ixor
        // 0b5: iload 3
        // 0b6: ldc_w 427672870
        // 0b9: ixor
        // 0ba: iadd
        // 0bb: ifge 0c0
        // 0be: aconst_null
        // 0bf: athrow
        // 0c0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0c3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 0c6: goto 0d8
        // 0c9: iload 3
        // 0ca: ldc_w 427122100
        // 0cd: ixor
        // 0ce: iload 3
        // 0cf: iload 2
        // 0d0: ixor
        // 0d1: ior
        // 0d2: ifne 0d7
        // 0d5: aconst_null
        // 0d6: athrow
        // 0d7: athrow
        // 0d8: iload 3
        // 0d9: ldc_w 427118860
        // 0dc: ixor
        // 0dd: iload 3
        // 0de: ldc_w 427118860
        // 0e1: ixor
        // 0e2: iload 3
        // 0e3: iload 2
        // 0e4: ixor
        // 0e5: iadd
        // 0e6: imul
        // 0e7: iload 3
        // 0e8: ldc_w 427118688
        // 0eb: ixor
        // 0ec: irem
        // 0ed: ifeq 0f2
        // 0f0: aconst_null
        // 0f1: athrow
        // 0f2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
        // 0f5: iload 1
        // 0f6: ifne 101
        // 0f9: ifeq 104
        // 0fc: goto 100
        // 0ff: athrow
        // 100: bipush 1
        // 101: goto 105
        // 104: bipush 0
        // 105: iload 3
        // 106: ldc_w 427128101
        // 109: ixor
        // 10a: iload 3
        // 10b: iload 2
        // 10c: ixor
        // 10d: ior
        // 10e: ifne 113
        // 111: aconst_null
        // 112: athrow
        // 113: ireturn
    }

    static q9c1016a7aaf841d094528452b411cf00bab abb(Throwable var0) {
        int var6 = 921980586;
        int var5 = 921980585;
        int var4 = 921980584;
        q9c1016a7aaf841d094528452b411cf00bab var10000 = new q9c1016a7aaf841d094528452b411cf00bab;
        int var10002 = aabb(1851385331, var4 ^ 634040912);
        if ((var4 ^ 921980918) * ((var4 ^ 921980918) + (var4 ^ var5)) % (var4 ^ var6) != 0) {
            throw null;
        } else {
            var10002 = aaaa(var10002, 5481593805433705586L);
            int var10004 = var4 ^ 180310203;
            if ((var4 ^ 921980589) * ((var4 ^ 921980589) + (var4 ^ var5)) % (var4 ^ var6) != 0) {
                throw null;
            } else {
                int var10003 = aabb(1851385330, var10004);
                if ((var4 ^ 922031180) + (var4 ^ 922136625) < 0) {
                    throw null;
                } else {
                    String var8 = aaba(var10002, aaaa(var10003, 2493403241366682680L));
                    var10004 = var4 ^ 2047424657;
                    if ((var4 ^ 921980505) * ((var4 ^ 921980505) + (var4 ^ var5)) % (var4 ^ var6) != 0) {
                        throw null;
                    } else {
                        var10003 = aabb(1851385329, var10004);
                        if ((var4 ^ 921968535 | var4 ^ var5) == 0) {
                            throw null;
                        } else {
                            var10003 = aaaa(var10003, 8981625739730449523L);
                            int var10005 = var4 ^ 902652684;
                            if ((var4 ^ 922652728) + (var4 ^ 921710953) < 0) {
                                throw null;
                            } else {
                                var10004 = aaaa(aabb(1851385328, var10005), 774131563976268113L);
                                if ((var4 ^ 921980547) * ((var4 ^ 921980547) + (var4 ^ var5)) % (var4 ^ var6) != 0) {
                                    throw null;
                                } else {
                                    String var11 = String.join(aaba(var10003, var10004), q9c1016a7aaf841d094528452b411cf00aa.a);
                                    var10004 = aabb(1851385335, var4 ^ -2110324956);
                                    if ((var4 ^ 922112465) + (var4 ^ 922082220) < 0) {
                                        throw null;
                                    } else {
                                        var10004 = aaaa(var10004, 2770233857917376667L);
                                        var10005 = aabb(1851385334, var4 ^ 738493494);
                                        if ((var4 ^ 921962543 | var4 ^ var5) == 0) {
                                            throw null;
                                        } else {
                                            var10005 = aaaa(var10005, 2102513807421441622L);
                                            if ((var4 ^ 921977098 | var4 ^ var5) == 0) {
                                                throw null;
                                            } else {
                                                String var21 = aaba(var10004, var10005);
                                                String var3 = ".";
                                                String var2 = var11;
                                                String var1 = var21;
                                                StringBuilder var12 = new StringBuilder().append((Object)var1);
                                                if ((var4 ^ 921987115 | var4 ^ var5) == 0) {
                                                    throw null;
                                                } else {
                                                    StringBuilder var13 = var12.append((Object)var2);
                                                    if ((var4 ^ 921980439) * ((var4 ^ 921980439) + (var4 ^ var5)) % (var4 ^ var6) != 0) {
                                                        throw null;
                                                    } else {
                                                        String var14 = var13.append((Object)var3).toString();
                                                        if ((var4 ^ 921980897) * ((var4 ^ 921980897) + (var4 ^ var5)) % (var4 ^ var6) != 0) {
                                                            throw null;
                                                        } else {
                                                            var10000./* $VF: Unable to resugar constructor */<init>(var8, var14, var0);
                                                            if ((var4 ^ 921967770 | var4 ^ var5) == 0) {
                                                                throw null;
                                                            } else {
                                                                return var10000;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static q9c1016a7aaf841d094528452b411cf00bab baa() {
        int var1 = 1286160184;
        int var0 = 1286160185;
        q9c1016a7aaf841d094528452b411cf00bab var10000 = new q9c1016a7aaf841d094528452b411cf00bab;
        int var10002 = aabb(1851385333, var1 ^ 1245972285);
        if ((var1 ^ 1286159875) * ((var1 ^ 1286159875) + (var1 ^ var0)) % (var1 ^ 1286160186) != 0) {
            throw null;
        } else {
            var10002 = aaaa(var10002, 8690480956024511808L);
            int var10004 = var1 ^ -134901155;
            if ((var1 ^ 1286150830 | var1 ^ var0) == 0) {
                throw null;
            } else {
                int var10003 = aabb(1851385332, var10004);
                if ((var1 ^ 1286147182 | var1 ^ var0) == 0) {
                    throw null;
                } else {
                    var10003 = aaaa(var10003, 3168472729997438817L);
                    if ((var1 ^ 1286164443 | var1 ^ var0) == 0) {
                        throw null;
                    } else {
                        String var3 = aaba(var10002, var10003);
                        var10004 = var1 ^ 258309346;
                        if ((var1 ^ 1286171717 | var1 ^ var0) == 0) {
                            throw null;
                        } else {
                            var10003 = aabb(1851385323, var10004);
                            if ((var1 ^ 1286158199 | var1 ^ var0) == 0) {
                                throw null;
                            } else {
                                var10003 = aaaa(var10003, 2272385519730787754L);
                                var10004 = aabb(1851385322, var1 ^ -1366420601);
                                if ((var1 ^ 1286160229) * ((var1 ^ 1286160229) + (var1 ^ var0)) % (var1 ^ 1286160186) != 0) {
                                    throw null;
                                } else {
                                    var10000./* $VF: Unable to resugar constructor */<init>(var3, aaba(var10003, aaaa(var10004, 5176405263056788963L)));
                                    if ((var1 ^ 1286147640) + (var1 ^ 1286059576) < 0) {
                                        throw null;
                                    } else {
                                        return var10000;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // $VF: Irreducible bytecode was duplicated to produce valid code
    private static Set bab(LoaderModMetadata var0) {
        int var7 = 193274090;
        int var6 = 193274091;
        int var5 = 193274088;
        int var1 = q9c1016a7aaf841d094528452b411cf00bab.a;
        int var10001 = var7 ^ 1774184224;
        if ((var7 ^ 193289938 | var7 ^ var6) == 0) {
            throw null;
        } else {
            int var10000 = aabb(1851385321, var10001);
            if ((var7 ^ 193289017 | var7 ^ var6) == 0) {
                throw null;
            } else {
                var10000 = aaaa(var10000, 7848671853789726232L);
                var10001 = q9c1016a7aaf841d094528452b411cf00bab.b;
                HashSet var10002 = new HashSet;
                if ((var7 ^ 193274221) * ((var7 ^ 193274221) + (var7 ^ var6)) % (var7 ^ var5) != 0) {
                    throw null;
                } else {
                    var10002./* $VF: Unable to resugar constructor */<init>();
                    HashSet var3 = var10002;
                    int var2 = var10001;
                    long var12 = ab(aabb(1851385320, var7 ^ 1894011533), 742262667814089147L);
                    int var10004 = var7 ^ -1060962749;
                    if ((var7 ^ 193273994) * ((var7 ^ 193273994) + (var7 ^ var6)) % (var7 ^ var5) != 0) {
                        throw null;
                    } else {
                        int var10003 = aabb(1851385327, var10004);
                        if ((var7 ^ 193269134 | var7 ^ var6) == 0) {
                            throw null;
                        } else {
                            var10003 = aaaa(var10003, 1155090703768756219L);
                            int var10005 = var7 ^ 1329823799;
                            if ((var7 ^ 193295545 | var7 ^ var6) == 0) {
                                throw null;
                            } else {
                                var10004 = aabb(1851385326, var10005);
                                if ((var7 ^ 193107547) + (var7 ^ 193934595) < 0) {
                                    throw null;
                                } else {
                                    var10004 = aaaa(var10004, 5516551613887653946L);
                                    if ((var7 ^ 193273918) * ((var7 ^ 193273918) + (var7 ^ var6)) % (var7 ^ var5) != 0) {
                                        throw null;
                                    } else {
                                        String var20 = aaba(var10003, var10004);
                                        if ((var7 ^ 193269149 | var7 ^ var6) == 0) {
                                            throw null;
                                        } else {
                                            var3.add(var20);
                                            if ((var7 ^ 193180138) + (var7 ^ 193069946) < 0) {
                                                throw null;
                                            } else {
                                                int var4 = aaa(var10000, var12);

                                                label114:
                                                while (true) {
                                                    int var16 = var7 ^ 2003608654;
                                                    if ((var7 ^ 193274366) * ((var7 ^ 193274366) + (var7 ^ var6)) % (var7 ^ var5) != 0) {
                                                        throw null;
                                                    }

                                                    var10001 = aabb(1851385325, var16);
                                                    if ((var7 ^ 193273862) * ((var7 ^ 193273862) + (var7 ^ var6)) % (var7 ^ var5) != 0) {
                                                        throw null;
                                                    }

                                                    var10001 = aaaa(var10001, 2377056922232801462L);
                                                    int var17 = aabb(1851385324, var7 ^ 925021670);
                                                    if ((var7 ^ 193426907) + (var7 ^ 193723827) < 0) {
                                                        throw null;
                                                    }

                                                    long var18 = ab(var17, 1341443982041211857L);
                                                    if ((var7 ^ 193517923) + (var7 ^ 193313230) < 0) {
                                                        throw null;
                                                    }

                                                    if (var4 <= aaa(var10001, var18)) {
                                                        Optional var9 = var0.getIconPath(var4);
                                                        if ((var7 ^ 193274990) + (var7 ^ 193274315) < 0) {
                                                            throw null;
                                                        }

                                                        Consumer var15 = var3::add;
                                                        if ((var7 ^ 193278487 | var7 ^ var6) == 0) {
                                                            throw null;
                                                        }

                                                        var9.ifPresent(var15);
                                                        var4 *= 2;
                                                        if (var2 == 0) {
                                                            continue;
                                                        }
                                                    }

                                                    while (var1 != 0) {
                                                        var4 *= 2;
                                                        if (var2 == 0) {
                                                            continue label114;
                                                        }
                                                    }

                                                    if ((var7 ^ 193274365) * ((var7 ^ 193274365) + (var7 ^ var6)) % (var7 ^ var5) != 0) {
                                                        throw null;
                                                    }

                                                    Set var10 = Set.copyOf(var3);
                                                    if ((var7 ^ 193275603 | var7 ^ var6) == 0) {
                                                        throw null;
                                                    }

                                                    return var10;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void bba(LoaderModMetadata param1, LoaderModMetadata param2) throws q9c1016a7aaf841d094528452b411cf00bab {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 000: ldc_w -1330591681
        // 003: istore 18
        // 005: ldc_w -1330591682
        // 008: istore 17
        // 00a: ldc_w -1330591683
        // 00d: istore 16
        // 00f: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.a I
        // 012: istore 3
        // 013: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 016: aload 1
        // 017: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getDependencies ()Ljava/util/Collection; 1
        // 01c: iload 18
        // 01e: ldc_w -1330606020
        // 021: ixor
        // 022: iload 18
        // 024: iload 17
        // 026: ixor
        // 027: ior
        // 028: ifne 02d
        // 02b: aconst_null
        // 02c: athrow
        // 02d: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
        // 032: astore 5
        // 034: istore 4
        // 036: aload 5
        // 038: iload 18
        // 03a: ldc_w -1329827810
        // 03d: ixor
        // 03e: iload 18
        // 040: ldc_w -1330526145
        // 043: ixor
        // 044: iadd
        // 045: ifge 04a
        // 048: aconst_null
        // 049: athrow
        // 04a: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 04f: ifeq 768
        // 052: aload 5
        // 054: iload 3
        // 055: ifne 7ac
        // 058: iload 18
        // 05a: ldc_w -1329809138
        // 05d: ixor
        // 05e: iload 18
        // 060: ldc_w -1330592786
        // 063: ixor
        // 064: iadd
        // 065: ifge 06a
        // 068: aconst_null
        // 069: athrow
        // 06a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 06f: goto 084
        // 072: iload 18
        // 074: ldc_w -1330590368
        // 077: ixor
        // 078: iload 18
        // 07a: iload 17
        // 07c: ixor
        // 07d: ior
        // 07e: ifne 083
        // 081: aconst_null
        // 082: athrow
        // 083: athrow
        // 084: checkcast net/fabricmc/loader/api/metadata/ModDependency
        // 087: astore 6
        // 089: iload 4
        // 08b: ifne 7aa
        // 08e: aload 0
        // 08f: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bb Lnet/fabricmc/loader/impl/FabricLoaderImpl;
        // 092: aload 6
        // 094: iload 18
        // 096: ldc_w -1330591562
        // 099: ixor
        // 09a: iload 18
        // 09c: ldc_w -1330591562
        // 09f: ixor
        // 0a0: iload 18
        // 0a2: iload 17
        // 0a4: ixor
        // 0a5: iadd
        // 0a6: imul
        // 0a7: iload 18
        // 0a9: iload 16
        // 0ab: ixor
        // 0ac: irem
        // 0ad: ifeq 0b2
        // 0b0: aconst_null
        // 0b1: athrow
        // 0b2: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getModId ()Ljava/lang/String; 1
        // 0b7: iload 18
        // 0b9: ldc_w -1330591399
        // 0bc: ixor
        // 0bd: iload 18
        // 0bf: ldc_w -1330591399
        // 0c2: ixor
        // 0c3: iload 18
        // 0c5: iload 17
        // 0c7: ixor
        // 0c8: iadd
        // 0c9: imul
        // 0ca: iload 18
        // 0cc: iload 16
        // 0ce: ixor
        // 0cf: irem
        // 0d0: ifeq 0d5
        // 0d3: aconst_null
        // 0d4: athrow
        // 0d5: invokevirtual net/fabricmc/loader/impl/FabricLoaderImpl.getModContainer (Ljava/lang/String;)Ljava/util/Optional;
        // 0d8: astore 7
        // 0da: aload 7
        // 0dc: iload 18
        // 0de: ldc_w -1330591656
        // 0e1: ixor
        // 0e2: iload 18
        // 0e4: ldc_w -1330591656
        // 0e7: ixor
        // 0e8: iload 18
        // 0ea: iload 17
        // 0ec: ixor
        // 0ed: iadd
        // 0ee: imul
        // 0ef: iload 18
        // 0f1: iload 16
        // 0f3: ixor
        // 0f4: irem
        // 0f5: ifeq 0fa
        // 0f8: aconst_null
        // 0f9: athrow
        // 0fa: invokevirtual java/util/Optional.isPresent ()Z
        // 0fd: iload 4
        // 0ff: iload 3
        // 100: ifne 182
        // 103: ifne 180
        // 106: goto 128
        // 109: iload 18
        // 10b: ldc_w -1330591409
        // 10e: ixor
        // 10f: iload 18
        // 111: ldc_w -1330591409
        // 114: ixor
        // 115: iload 18
        // 117: iload 17
        // 119: ixor
        // 11a: iadd
        // 11b: imul
        // 11c: iload 18
        // 11e: iload 16
        // 120: ixor
        // 121: irem
        // 122: ifeq 127
        // 125: aconst_null
        // 126: athrow
        // 127: athrow
        // 128: ifeq 1a2
        // 12b: goto 12f
        // 12e: athrow
        // 12f: aload 6
        // 131: aload 7
        // 133: iload 18
        // 135: ldc_w -1330566786
        // 138: ixor
        // 139: iload 18
        // 13b: ldc_w -1330007633
        // 13e: ixor
        // 13f: iadd
        // 140: ifge 145
        // 143: aconst_null
        // 144: athrow
        // 145: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
        // 148: checkcast net/fabricmc/loader/api/ModContainer
        // 14b: invokeinterface net/fabricmc/loader/api/ModContainer.getMetadata ()Lnet/fabricmc/loader/api/metadata/ModMetadata; 1
        // 150: iload 18
        // 152: ldc_w -1330588857
        // 155: ixor
        // 156: iload 18
        // 158: iload 17
        // 15a: ixor
        // 15b: ior
        // 15c: ifne 161
        // 15f: aconst_null
        // 160: athrow
        // 161: invokeinterface net/fabricmc/loader/api/metadata/ModMetadata.getVersion ()Lnet/fabricmc/loader/api/Version; 1
        // 166: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.matches (Lnet/fabricmc/loader/api/Version;)Z 2
        // 16b: goto 180
        // 16e: iload 18
        // 170: ldc_w -1330604340
        // 173: ixor
        // 174: iload 18
        // 176: iload 17
        // 178: ixor
        // 179: ior
        // 17a: ifne 17f
        // 17d: aconst_null
        // 17e: athrow
        // 17f: athrow
        // 180: iload 4
        // 182: ifne 19f
        // 185: ifeq 1a2
        // 188: goto 19e
        // 18b: iload 18
        // 18d: ldc_w -1330469410
        // 190: ixor
        // 191: iload 18
        // 193: ldc_w -1330558693
        // 196: ixor
        // 197: iadd
        // 198: ifge 19d
        // 19b: aconst_null
        // 19c: athrow
        // 19d: athrow
        // 19e: bipush 1
        // 19f: goto 1a3
        // 1a2: bipush 0
        // 1a3: istore 8
        // 1a5: aload 6
        // 1a7: iload 4
        // 1a9: ifne 549
        // 1ac: iload 18
        // 1ae: ldc_w -1330151794
        // 1b1: ixor
        // 1b2: iload 18
        // 1b4: ldc_w -1330460026
        // 1b7: ixor
        // 1b8: iadd
        // 1b9: ifge 1be
        // 1bc: aconst_null
        // 1bd: athrow
        // 1be: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getKind ()Lnet/fabricmc/loader/api/metadata/ModDependency$Kind; 1
        // 1c3: getstatic net/fabricmc/loader/api/metadata/ModDependency$Kind.DEPENDS Lnet/fabricmc/loader/api/metadata/ModDependency$Kind;
        // 1c6: if_acmpne 547
        // 1c9: goto 1de
        // 1cc: iload 18
        // 1ce: ldc_w -1330581529
        // 1d1: ixor
        // 1d2: iload 18
        // 1d4: iload 17
        // 1d6: ixor
        // 1d7: ior
        // 1d8: ifne 1dd
        // 1db: aconst_null
        // 1dc: athrow
        // 1dd: athrow
        // 1de: iload 8
        // 1e0: ifne 547
        // 1e3: goto 1e7
        // 1e6: athrow
        // 1e7: aload 6
        // 1e9: iload 18
        // 1eb: ldc_w -1330591578
        // 1ee: ixor
        // 1ef: iload 18
        // 1f1: ldc_w -1330591578
        // 1f4: ixor
        // 1f5: iload 18
        // 1f7: iload 17
        // 1f9: ixor
        // 1fa: iadd
        // 1fb: imul
        // 1fc: iload 18
        // 1fe: iload 16
        // 200: ixor
        // 201: irem
        // 202: ifeq 207
        // 205: aconst_null
        // 206: athrow
        // 207: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getVersionRequirements ()Ljava/util/Collection; 1
        // 20c: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
        // 211: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Object.toString ()Ljava/lang/String;, (Lnet/fabricmc/loader/api/metadata/version/VersionPredicate;)Ljava/lang/String; ]
        // 216: iload 18
        // 218: ldc_w -1330608922
        // 21b: ixor
        // 21c: iload 18
        // 21e: iload 17
        // 220: ixor
        // 221: ior
        // 222: ifne 227
        // 225: aconst_null
        // 226: athrow
        // 227: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
        // 22c: ldc_w 1851385315
        // 22f: iload 18
        // 231: ldc_w -128513610
        // 234: ixor
        // 235: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 238: ldc2_w 639584890563134772
        // 23b: iload 18
        // 23d: ldc_w -1330591673
        // 240: ixor
        // 241: iload 18
        // 243: ldc_w -1330591673
        // 246: ixor
        // 247: iload 18
        // 249: iload 17
        // 24b: ixor
        // 24c: iadd
        // 24d: imul
        // 24e: iload 18
        // 250: iload 16
        // 252: ixor
        // 253: irem
        // 254: ifeq 259
        // 257: aconst_null
        // 258: athrow
        // 259: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 25c: ldc_w 1851385314
        // 25f: iload 18
        // 261: ldc_w -1543228461
        // 264: ixor
        // 265: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 268: ldc2_w 964601734904122418
        // 26b: iload 18
        // 26d: ldc_w -1330598355
        // 270: ixor
        // 271: iload 18
        // 273: iload 17
        // 275: ixor
        // 276: ior
        // 277: ifne 27c
        // 27a: aconst_null
        // 27b: athrow
        // 27c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 27f: iload 18
        // 281: ldc_w -1330591388
        // 284: ixor
        // 285: iload 18
        // 287: ldc_w -1330591388
        // 28a: ixor
        // 28b: iload 18
        // 28d: iload 17
        // 28f: ixor
        // 290: iadd
        // 291: imul
        // 292: iload 18
        // 294: iload 16
        // 296: ixor
        // 297: irem
        // 298: ifeq 29d
        // 29b: aconst_null
        // 29c: athrow
        // 29d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 2a0: iload 18
        // 2a2: ldc_w -1330591466
        // 2a5: ixor
        // 2a6: iload 18
        // 2a8: ldc_w -1330591466
        // 2ab: ixor
        // 2ac: iload 18
        // 2ae: iload 17
        // 2b0: ixor
        // 2b1: iadd
        // 2b2: imul
        // 2b3: iload 18
        // 2b5: iload 16
        // 2b7: ixor
        // 2b8: irem
        // 2b9: ifeq 2be
        // 2bc: aconst_null
        // 2bd: athrow
        // 2be: invokestatic java/util/stream/Collectors.joining (Ljava/lang/CharSequence;)Ljava/util/stream/Collector;
        // 2c1: iload 18
        // 2c3: ldc_w -1330583050
        // 2c6: ixor
        // 2c7: iload 18
        // 2c9: ldc_w -1330331786
        // 2cc: ixor
        // 2cd: iadd
        // 2ce: ifge 2d3
        // 2d1: aconst_null
        // 2d2: athrow
        // 2d3: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
        // 2d8: checkcast java/lang/String
        // 2db: astore 9
        // 2dd: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 2e0: dup
        // 2e1: ldc_w 1851385313
        // 2e4: iload 18
        // 2e6: ldc_w -67336452
        // 2e9: ixor
        // 2ea: iload 18
        // 2ec: ldc_w -1330591478
        // 2ef: ixor
        // 2f0: iload 18
        // 2f2: ldc_w -1330591478
        // 2f5: ixor
        // 2f6: iload 18
        // 2f8: iload 17
        // 2fa: ixor
        // 2fb: iadd
        // 2fc: imul
        // 2fd: iload 18
        // 2ff: iload 16
        // 301: ixor
        // 302: irem
        // 303: ifeq 308
        // 306: aconst_null
        // 307: athrow
        // 308: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 30b: ldc2_w 1383049733667168196
        // 30e: iload 18
        // 310: ldc_w -1330591283
        // 313: ixor
        // 314: iload 18
        // 316: ldc_w -1330591283
        // 319: ixor
        // 31a: iload 18
        // 31c: iload 17
        // 31e: ixor
        // 31f: iadd
        // 320: imul
        // 321: iload 18
        // 323: iload 16
        // 325: ixor
        // 326: irem
        // 327: ifeq 32c
        // 32a: aconst_null
        // 32b: athrow
        // 32c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 32f: ldc_w 1851385312
        // 332: iload 18
        // 334: ldc_w -277075245
        // 337: ixor
        // 338: iload 18
        // 33a: ldc_w -1330591710
        // 33d: ixor
        // 33e: iload 18
        // 340: ldc_w -1330591710
        // 343: ixor
        // 344: iload 18
        // 346: iload 17
        // 348: ixor
        // 349: iadd
        // 34a: imul
        // 34b: iload 18
        // 34d: iload 16
        // 34f: ixor
        // 350: irem
        // 351: ifeq 356
        // 354: aconst_null
        // 355: athrow
        // 356: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 359: ldc2_w 9158263681248707945
        // 35c: iload 18
        // 35e: ldc_w -1330578257
        // 361: ixor
        // 362: iload 18
        // 364: ldc_w -1329773957
        // 367: ixor
        // 368: iadd
        // 369: ifge 36e
        // 36c: aconst_null
        // 36d: athrow
        // 36e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 371: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 374: aload 6
        // 376: iload 18
        // 378: ldc_w -1330586180
        // 37b: ixor
        // 37c: iload 18
        // 37e: iload 17
        // 380: ixor
        // 381: ior
        // 382: ifne 387
        // 385: aconst_null
        // 386: athrow
        // 387: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getModId ()Ljava/lang/String; 1
        // 38c: aload 9
        // 38e: ldc_w 1851385319
        // 391: iload 18
        // 393: ldc_w -427060919
        // 396: ixor
        // 397: iload 18
        // 399: ldc_w -1330591340
        // 39c: ixor
        // 39d: iload 18
        // 39f: ldc_w -1330591340
        // 3a2: ixor
        // 3a3: iload 18
        // 3a5: iload 17
        // 3a7: ixor
        // 3a8: iadd
        // 3a9: imul
        // 3aa: iload 18
        // 3ac: iload 16
        // 3ae: ixor
        // 3af: irem
        // 3b0: ifeq 3b5
        // 3b3: aconst_null
        // 3b4: athrow
        // 3b5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3b8: ldc2_w 6172990183946516964
        // 3bb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3be: ldc_w 1851385318
        // 3c1: iload 18
        // 3c3: ldc_w -1331137353
        // 3c6: ixor
        // 3c7: iload 18
        // 3c9: ldc_w -1330591327
        // 3cc: ixor
        // 3cd: iload 18
        // 3cf: iload 17
        // 3d1: ixor
        // 3d2: ior
        // 3d3: ifne 3d8
        // 3d6: aconst_null
        // 3d7: athrow
        // 3d8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3db: ldc2_w 636675774346581315
        // 3de: iload 18
        // 3e0: ldc_w -1330572298
        // 3e3: ixor
        // 3e4: iload 18
        // 3e6: ldc_w -1329758545
        // 3e9: ixor
        // 3ea: iadd
        // 3eb: ifge 3f0
        // 3ee: aconst_null
        // 3ef: athrow
        // 3f0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3f3: iload 18
        // 3f5: ldc_w -1330591498
        // 3f8: ixor
        // 3f9: iload 18
        // 3fb: ldc_w -1330591498
        // 3fe: ixor
        // 3ff: iload 18
        // 401: iload 17
        // 403: ixor
        // 404: iadd
        // 405: imul
        // 406: iload 18
        // 408: iload 16
        // 40a: ixor
        // 40b: irem
        // 40c: ifeq 411
        // 40f: aconst_null
        // 410: athrow
        // 411: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 414: dup_x2
        // 415: pop
        // 416: ldc_w " "
        // 419: swap
        // 41a: ldc_w 1851385317
        // 41d: iload 18
        // 41f: ldc_w 1716800012
        // 422: ixor
        // 423: iload 18
        // 425: ldc_w -1330586325
        // 428: ixor
        // 429: iload 18
        // 42b: iload 17
        // 42d: ixor
        // 42e: ior
        // 42f: ifne 434
        // 432: aconst_null
        // 433: athrow
        // 434: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 437: ldc2_w 8202885008850812074
        // 43a: iload 18
        // 43c: ldc_w -1330281706
        // 43f: ixor
        // 440: iload 18
        // 442: ldc_w -1329847681
        // 445: ixor
        // 446: iadd
        // 447: ifge 44c
        // 44a: aconst_null
        // 44b: athrow
        // 44c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 44f: ldc_w 1851385316
        // 452: iload 18
        // 454: ldc_w 297719680
        // 457: ixor
        // 458: iload 18
        // 45a: ldc_w -1330591473
        // 45d: ixor
        // 45e: iload 18
        // 460: ldc_w -1330591473
        // 463: ixor
        // 464: iload 18
        // 466: iload 17
        // 468: ixor
        // 469: iadd
        // 46a: imul
        // 46b: iload 18
        // 46d: iload 16
        // 46f: ixor
        // 470: irem
        // 471: ifeq 476
        // 474: aconst_null
        // 475: athrow
        // 476: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 479: ldc2_w 3282175035860164479
        // 47c: iload 18
        // 47e: ldc_w -1330593258
        // 481: ixor
        // 482: iload 18
        // 484: ldc_w -1330580698
        // 487: ixor
        // 488: iadd
        // 489: ifge 48e
        // 48c: aconst_null
        // 48d: athrow
        // 48e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 491: iload 18
        // 493: ldc_w -1330591377
        // 496: ixor
        // 497: iload 18
        // 499: ldc_w -1330591377
        // 49c: ixor
        // 49d: iload 18
        // 49f: iload 17
        // 4a1: ixor
        // 4a2: iadd
        // 4a3: imul
        // 4a4: iload 18
        // 4a6: iload 16
        // 4a8: ixor
        // 4a9: irem
        // 4aa: ifeq 4af
        // 4ad: aconst_null
        // 4ae: athrow
        // 4af: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 4b2: astore 14
        // 4b4: astore 13
        // 4b6: astore 12
        // 4b8: astore 11
        // 4ba: astore 10
        // 4bc: new java/lang/StringBuilder
        // 4bf: dup
        // 4c0: invokespecial java/lang/StringBuilder.<init> ()V
        // 4c3: aload 10
        // 4c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 4c8: aload 11
        // 4ca: iload 18
        // 4cc: ldc_w -1330566081
        // 4cf: ixor
        // 4d0: iload 18
        // 4d2: ldc_w -1330609573
        // 4d5: ixor
        // 4d6: iadd
        // 4d7: ifge 4dc
        // 4da: aconst_null
        // 4db: athrow
        // 4dc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 4df: aload 12
        // 4e1: iload 18
        // 4e3: ldc_w -1330590792
        // 4e6: ixor
        // 4e7: iload 18
        // 4e9: iload 17
        // 4eb: ixor
        // 4ec: ior
        // 4ed: ifne 4f2
        // 4f0: aconst_null
        // 4f1: athrow
        // 4f2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 4f5: aload 13
        // 4f7: iload 18
        // 4f9: ldc_w -1330461154
        // 4fc: ixor
        // 4fd: iload 18
        // 4ff: ldc_w -1330611026
        // 502: ixor
        // 503: iadd
        // 504: ifge 509
        // 507: aconst_null
        // 508: athrow
        // 509: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 50c: aload 14
        // 50e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 511: iload 18
        // 513: ldc_w -1330608312
        // 516: ixor
        // 517: iload 18
        // 519: iload 17
        // 51b: ixor
        // 51c: ior
        // 51d: ifne 522
        // 520: aconst_null
        // 521: athrow
        // 522: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 525: iload 18
        // 527: ldc_w -1330591297
        // 52a: ixor
        // 52b: iload 18
        // 52d: ldc_w -1330591297
        // 530: ixor
        // 531: iload 18
        // 533: iload 17
        // 535: ixor
        // 536: iadd
        // 537: imul
        // 538: iload 18
        // 53a: iload 16
        // 53c: ixor
        // 53d: irem
        // 53e: ifeq 543
        // 541: aconst_null
        // 542: athrow
        // 543: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 546: athrow
        // 547: aload 6
        // 549: iload 18
        // 54b: ldc_w -1330591453
        // 54e: ixor
        // 54f: iload 18
        // 551: ldc_w -1330591453
        // 554: ixor
        // 555: iload 18
        // 557: iload 17
        // 559: ixor
        // 55a: iadd
        // 55b: imul
        // 55c: iload 18
        // 55e: iload 16
        // 560: ixor
        // 561: irem
        // 562: ifeq 567
        // 565: aconst_null
        // 566: athrow
        // 567: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getKind ()Lnet/fabricmc/loader/api/metadata/ModDependency$Kind; 1
        // 56c: getstatic net/fabricmc/loader/api/metadata/ModDependency$Kind.BREAKS Lnet/fabricmc/loader/api/metadata/ModDependency$Kind;
        // 56f: if_acmpne 763
        // 572: iload 8
        // 574: iload 3
        // 575: ifne 765
        // 578: ifeq 763
        // 57b: goto 59d
        // 57e: iload 18
        // 580: ldc_w -1330591439
        // 583: ixor
        // 584: iload 18
        // 586: ldc_w -1330591439
        // 589: ixor
        // 58a: iload 18
        // 58c: iload 17
        // 58e: ixor
        // 58f: iadd
        // 590: imul
        // 591: iload 18
        // 593: iload 16
        // 595: ixor
        // 596: irem
        // 597: ifeq 59c
        // 59a: aconst_null
        // 59b: athrow
        // 59c: athrow
        // 59d: goto 5a1
        // 5a0: athrow
        // 5a1: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 5a4: dup
        // 5a5: ldc_w 1851385307
        // 5a8: iload 18
        // 5aa: ldc_w 98403798
        // 5ad: ixor
        // 5ae: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5b1: ldc2_w 1201289823240700608
        // 5b4: iload 18
        // 5b6: ldc_w -1330580485
        // 5b9: ixor
        // 5ba: iload 18
        // 5bc: iload 17
        // 5be: ixor
        // 5bf: ior
        // 5c0: ifne 5c5
        // 5c3: aconst_null
        // 5c4: athrow
        // 5c5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 5c8: ldc_w 1851385306
        // 5cb: iload 18
        // 5cd: ldc_w -1417861907
        // 5d0: ixor
        // 5d1: iload 18
        // 5d3: ldc_w -1330607213
        // 5d6: ixor
        // 5d7: iload 18
        // 5d9: iload 17
        // 5db: ixor
        // 5dc: ior
        // 5dd: ifne 5e2
        // 5e0: aconst_null
        // 5e1: athrow
        // 5e2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5e5: ldc2_w 824451217483978022
        // 5e8: iload 18
        // 5ea: ldc_w -1330578455
        // 5ed: ixor
        // 5ee: iload 18
        // 5f0: iload 17
        // 5f2: ixor
        // 5f3: ior
        // 5f4: ifne 5f9
        // 5f7: aconst_null
        // 5f8: athrow
        // 5f9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 5fc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 5ff: aload 6
        // 601: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getModId ()Ljava/lang/String; 1
        // 606: aload 7
        // 608: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
        // 60b: checkcast net/fabricmc/loader/api/ModContainer
        // 60e: iload 18
        // 610: ldc_w -1330605512
        // 613: ixor
        // 614: iload 18
        // 616: iload 17
        // 618: ixor
        // 619: ior
        // 61a: ifne 61f
        // 61d: aconst_null
        // 61e: athrow
        // 61f: invokeinterface net/fabricmc/loader/api/ModContainer.getMetadata ()Lnet/fabricmc/loader/api/metadata/ModMetadata; 1
        // 624: iload 18
        // 626: ldc_w -1329868282
        // 629: ixor
        // 62a: iload 18
        // 62c: ldc_w -1330542082
        // 62f: ixor
        // 630: iadd
        // 631: ifge 636
        // 634: aconst_null
        // 635: athrow
        // 636: invokeinterface net/fabricmc/loader/api/metadata/ModMetadata.getVersion ()Lnet/fabricmc/loader/api/Version; 1
        // 63b: invokeinterface net/fabricmc/loader/api/Version.getFriendlyString ()Ljava/lang/String; 1
        // 640: ldc_w 1851385305
        // 643: iload 18
        // 645: ldc_w -553457307
        // 648: ixor
        // 649: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 64c: ldc2_w 1667905237871450429
        // 64f: iload 18
        // 651: ldc_w -1330593304
        // 654: ixor
        // 655: iload 18
        // 657: iload 17
        // 659: ixor
        // 65a: ior
        // 65b: ifne 660
        // 65e: aconst_null
        // 65f: athrow
        // 660: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 663: ldc_w 1851385304
        // 666: iload 18
        // 668: ldc_w 858463681
        // 66b: ixor
        // 66c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 66f: ldc2_w 3915642483729427094
        // 672: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 675: iload 18
        // 677: ldc_w -1330591671
        // 67a: ixor
        // 67b: iload 18
        // 67d: ldc_w -1330591671
        // 680: ixor
        // 681: iload 18
        // 683: iload 17
        // 685: ixor
        // 686: iadd
        // 687: imul
        // 688: iload 18
        // 68a: iload 16
        // 68c: ixor
        // 68d: irem
        // 68e: ifeq 693
        // 691: aconst_null
        // 692: athrow
        // 693: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 696: dup_x2
        // 697: pop
        // 698: ldc_w " "
        // 69b: swap
        // 69c: ldc_w "."
        // 69f: astore 15
        // 6a1: astore 14
        // 6a3: astore 13
        // 6a5: astore 12
        // 6a7: astore 11
        // 6a9: new java/lang/StringBuilder
        // 6ac: dup
        // 6ad: invokespecial java/lang/StringBuilder.<init> ()V
        // 6b0: aload 11
        // 6b2: iload 18
        // 6b4: ldc_w -1330591338
        // 6b7: ixor
        // 6b8: iload 18
        // 6ba: ldc_w -1330591338
        // 6bd: ixor
        // 6be: iload 18
        // 6c0: iload 17
        // 6c2: ixor
        // 6c3: iadd
        // 6c4: imul
        // 6c5: iload 18
        // 6c7: iload 16
        // 6c9: ixor
        // 6ca: irem
        // 6cb: ifeq 6d0
        // 6ce: aconst_null
        // 6cf: athrow
        // 6d0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 6d3: aload 12
        // 6d5: iload 18
        // 6d7: ldc_w -1330268545
        // 6da: ixor
        // 6db: iload 18
        // 6dd: ldc_w -1330311034
        // 6e0: ixor
        // 6e1: iadd
        // 6e2: ifge 6e7
        // 6e5: aconst_null
        // 6e6: athrow
        // 6e7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 6ea: aload 13
        // 6ec: iload 18
        // 6ee: ldc_w -1330591346
        // 6f1: ixor
        // 6f2: iload 18
        // 6f4: iload 17
        // 6f6: ixor
        // 6f7: ior
        // 6f8: ifne 6fd
        // 6fb: aconst_null
        // 6fc: athrow
        // 6fd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 700: aload 14
        // 702: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 705: aload 15
        // 707: iload 18
        // 709: ldc_w -1330583746
        // 70c: ixor
        // 70d: iload 18
        // 70f: iload 17
        // 711: ixor
        // 712: ior
        // 713: ifne 718
        // 716: aconst_null
        // 717: athrow
        // 718: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 71b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 71e: iload 18
        // 720: ldc_w -1330591601
        // 723: ixor
        // 724: iload 18
        // 726: ldc_w -1330591601
        // 729: ixor
        // 72a: iload 18
        // 72c: iload 17
        // 72e: ixor
        // 72f: iadd
        // 730: imul
        // 731: iload 18
        // 733: iload 16
        // 735: ixor
        // 736: irem
        // 737: ifeq 73c
        // 73a: aconst_null
        // 73b: athrow
        // 73c: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 73f: iload 18
        // 741: ldc_w -1330602408
        // 744: ixor
        // 745: iload 18
        // 747: iload 17
        // 749: ixor
        // 74a: ior
        // 74b: ifne 750
        // 74e: aconst_null
        // 74f: athrow
        // 750: athrow
        // 751: iload 18
        // 753: ldc_w -1330584008
        // 756: ixor
        // 757: iload 18
        // 759: iload 17
        // 75b: ixor
        // 75c: ior
        // 75d: ifne 762
        // 760: aconst_null
        // 761: athrow
        // 762: athrow
        // 763: iload 4
        // 765: ifeq 036
        // 768: aload 0
        // 769: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bb Lnet/fabricmc/loader/impl/FabricLoaderImpl;
        // 76c: iload 18
        // 76e: ldc_w -1330591244
        // 771: ixor
        // 772: iload 18
        // 774: ldc_w -1330591244
        // 777: ixor
        // 778: iload 18
        // 77a: iload 17
        // 77c: ixor
        // 77d: iadd
        // 77e: imul
        // 77f: iload 18
        // 781: iload 16
        // 783: ixor
        // 784: irem
        // 785: ifeq 78a
        // 788: aconst_null
        // 789: athrow
        // 78a: invokevirtual net/fabricmc/loader/impl/FabricLoaderImpl.getModsInternal ()Ljava/util/List;
        // 78d: iload 3
        // 78e: ifne 084
        // 791: iload 18
        // 793: ldc_w -1330531858
        // 796: ixor
        // 797: iload 18
        // 799: ldc_w -1329712002
        // 79c: ixor
        // 79d: iadd
        // 79e: ifge 7a3
        // 7a1: aconst_null
        // 7a2: athrow
        // 7a3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
        // 7a8: astore 5
        // 7aa: aload 5
        // 7ac: iload 18
        // 7ae: ldc_w -1330609983
        // 7b1: ixor
        // 7b2: iload 18
        // 7b4: iload 17
        // 7b6: ixor
        // 7b7: ior
        // 7b8: ifne 7bd
        // 7bb: aconst_null
        // 7bc: athrow
        // 7bd: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 7c2: ifeq bf5
        // 7c5: aload 5
        // 7c7: iload 18
        // 7c9: ldc_w -1330641253
        // 7cc: ixor
        // 7cd: iload 18
        // 7cf: ldc_w -1330607057
        // 7d2: ixor
        // 7d3: iadd
        // 7d4: ifge 7d9
        // 7d7: aconst_null
        // 7d8: athrow
        // 7d9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 7de: checkcast net/fabricmc/loader/impl/ModContainerImpl
        // 7e1: astore 6
        // 7e3: aload 6
        // 7e5: iload 4
        // 7e7: ifne 819
        // 7ea: aload 0
        // 7eb: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.b Lnet/fabricmc/loader/impl/ModContainerImpl;
        // 7ee: if_acmpne 817
        // 7f1: goto 813
        // 7f4: iload 18
        // 7f6: ldc_w -1330591370
        // 7f9: ixor
        // 7fa: iload 18
        // 7fc: ldc_w -1330591370
        // 7ff: ixor
        // 800: iload 18
        // 802: iload 17
        // 804: ixor
        // 805: iadd
        // 806: imul
        // 807: iload 18
        // 809: iload 16
        // 80b: ixor
        // 80c: irem
        // 80d: ifeq 812
        // 810: aconst_null
        // 811: athrow
        // 812: athrow
        // 813: goto 7aa
        // 816: athrow
        // 817: aload 6
        // 819: iload 18
        // 81b: ldc_w -1330591591
        // 81e: ixor
        // 81f: iload 18
        // 821: ldc_w -1330591591
        // 824: ixor
        // 825: iload 18
        // 827: iload 17
        // 829: ixor
        // 82a: iadd
        // 82b: imul
        // 82c: iload 18
        // 82e: iload 16
        // 830: ixor
        // 831: irem
        // 832: ifeq 837
        // 835: aconst_null
        // 836: athrow
        // 837: invokevirtual net/fabricmc/loader/impl/ModContainerImpl.getMetadata ()Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;
        // 83a: iload 18
        // 83c: ldc_w -1330511866
        // 83f: ixor
        // 840: iload 18
        // 842: ldc_w -1330368530
        // 845: ixor
        // 846: iadd
        // 847: ifge 84c
        // 84a: aconst_null
        // 84b: athrow
        // 84c: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getDependencies ()Ljava/util/Collection; 1
        // 851: iload 18
        // 853: ldc_w -1330460026
        // 856: ixor
        // 857: iload 18
        // 859: ldc_w -1330331786
        // 85c: ixor
        // 85d: iadd
        // 85e: ifge 863
        // 861: aconst_null
        // 862: athrow
        // 863: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
        // 868: astore 7
        // 86a: aload 7
        // 86c: iload 18
        // 86e: ldc_w -1330596302
        // 871: ixor
        // 872: iload 18
        // 874: iload 17
        // 876: ixor
        // 877: ior
        // 878: ifne 87d
        // 87b: aconst_null
        // 87c: athrow
        // 87d: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 882: ifeq bec
        // 885: aload 7
        // 887: iload 3
        // 888: ifne 7ac
        // 88b: goto 8a1
        // 88e: iload 18
        // 890: ldc_w -1330119778
        // 893: ixor
        // 894: iload 18
        // 896: ldc_w -1330591186
        // 899: ixor
        // 89a: iadd
        // 89b: ifge 8a0
        // 89e: aconst_null
        // 89f: athrow
        // 8a0: athrow
        // 8a1: iload 18
        // 8a3: ldc_w -1330414250
        // 8a6: ixor
        // 8a7: iload 18
        // 8a9: ldc_w -1329992677
        // 8ac: ixor
        // 8ad: iadd
        // 8ae: ifge 8b3
        // 8b1: aconst_null
        // 8b2: athrow
        // 8b3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 8b8: checkcast net/fabricmc/loader/api/metadata/ModDependency
        // 8bb: iload 3
        // 8bc: ifne 7de
        // 8bf: astore 8
        // 8c1: iload 4
        // 8c3: ifne 7aa
        // 8c6: aload 8
        // 8c8: iload 4
        // 8ca: ifne 92a
        // 8cd: iload 18
        // 8cf: ldc_w -1330591269
        // 8d2: ixor
        // 8d3: iload 18
        // 8d5: ldc_w -1330591269
        // 8d8: ixor
        // 8d9: iload 18
        // 8db: iload 17
        // 8dd: ixor
        // 8de: iadd
        // 8df: imul
        // 8e0: iload 18
        // 8e2: iload 16
        // 8e4: ixor
        // 8e5: irem
        // 8e6: ifeq 8eb
        // 8e9: aconst_null
        // 8ea: athrow
        // 8eb: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getModId ()Ljava/lang/String; 1
        // 8f0: aload 2
        // 8f1: iload 18
        // 8f3: ldc_w -1329978373
        // 8f6: ixor
        // 8f7: iload 18
        // 8f9: ldc_w -1330587458
        // 8fc: ixor
        // 8fd: iadd
        // 8fe: ifge 903
        // 901: aconst_null
        // 902: athrow
        // 903: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getId ()Ljava/lang/String; 1
        // 908: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
        // 90b: ifne 928
        // 90e: goto 912
        // 911: athrow
        // 912: goto 86a
        // 915: iload 18
        // 917: ldc_w -1329995250
        // 91a: ixor
        // 91b: iload 18
        // 91d: ldc_w -1330311034
        // 920: ixor
        // 921: iadd
        // 922: ifge 927
        // 925: aconst_null
        // 926: athrow
        // 927: athrow
        // 928: aload 8
        // 92a: aload 2
        // 92b: iload 18
        // 92d: ldc_w -1329815013
        // 930: ixor
        // 931: iload 18
        // 933: ldc_w -1330586497
        // 936: ixor
        // 937: iadd
        // 938: ifge 93d
        // 93b: aconst_null
        // 93c: athrow
        // 93d: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getVersion ()Lnet/fabricmc/loader/api/Version; 1
        // 942: iload 18
        // 944: ldc_w -1330580452
        // 947: ixor
        // 948: iload 18
        // 94a: iload 17
        // 94c: ixor
        // 94d: ior
        // 94e: ifne 953
        // 951: aconst_null
        // 952: athrow
        // 953: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.matches (Lnet/fabricmc/loader/api/Version;)Z 2
        // 958: istore 9
        // 95a: aload 8
        // 95c: iload 4
        // 95e: ifne 9c0
        // 961: iload 18
        // 963: ldc_w -1329921506
        // 966: ixor
        // 967: iload 18
        // 969: ldc_w -1330456762
        // 96c: ixor
        // 96d: iadd
        // 96e: ifge 973
        // 971: aconst_null
        // 972: athrow
        // 973: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getKind ()Lnet/fabricmc/loader/api/metadata/ModDependency$Kind; 1
        // 978: getstatic net/fabricmc/loader/api/metadata/ModDependency$Kind.DEPENDS Lnet/fabricmc/loader/api/metadata/ModDependency$Kind;
        // 97b: if_acmpne 9a9
        // 97e: goto 9a0
        // 981: iload 18
        // 983: ldc_w -1330591496
        // 986: ixor
        // 987: iload 18
        // 989: ldc_w -1330591496
        // 98c: ixor
        // 98d: iload 18
        // 98f: iload 17
        // 991: ixor
        // 992: iadd
        // 993: imul
        // 994: iload 18
        // 996: iload 16
        // 998: ixor
        // 999: irem
        // 99a: ifeq 99f
        // 99d: aconst_null
        // 99e: athrow
        // 99f: athrow
        // 9a0: iload 9
        // 9a2: ifeq a11
        // 9a5: goto 9a9
        // 9a8: athrow
        // 9a9: aload 8
        // 9ab: goto 9c0
        // 9ae: iload 18
        // 9b0: ldc_w -1330608874
        // 9b3: ixor
        // 9b4: iload 18
        // 9b6: iload 17
        // 9b8: ixor
        // 9b9: ior
        // 9ba: ifne 9bf
        // 9bd: aconst_null
        // 9be: athrow
        // 9bf: athrow
        // 9c0: iload 18
        // 9c2: ldc_w -1330586373
        // 9c5: ixor
        // 9c6: iload 18
        // 9c8: iload 17
        // 9ca: ixor
        // 9cb: ior
        // 9cc: ifne 9d1
        // 9cf: aconst_null
        // 9d0: athrow
        // 9d1: invokeinterface net/fabricmc/loader/api/metadata/ModDependency.getKind ()Lnet/fabricmc/loader/api/metadata/ModDependency$Kind; 1
        // 9d6: getstatic net/fabricmc/loader/api/metadata/ModDependency$Kind.BREAKS Lnet/fabricmc/loader/api/metadata/ModDependency$Kind;
        // 9d9: if_acmpne bcd
        // 9dc: iload 9
        // 9de: iload 3
        // 9df: ifne bcf
        // 9e2: ifeq bcd
        // 9e5: goto 9fb
        // 9e8: iload 18
        // 9ea: ldc_w -1329755857
        // 9ed: ixor
        // 9ee: iload 18
        // 9f0: ldc_w -1330073554
        // 9f3: ixor
        // 9f4: iadd
        // 9f5: ifge 9fa
        // 9f8: aconst_null
        // 9f9: athrow
        // 9fa: athrow
        // 9fb: goto a11
        // 9fe: iload 18
        // a00: ldc_w -1330600321
        // a03: ixor
        // a04: iload 18
        // a06: ldc_w -1330336178
        // a09: ixor
        // a0a: iadd
        // a0b: ifge a10
        // a0e: aconst_null
        // a0f: athrow
        // a10: athrow
        // a11: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // a14: dup
        // a15: ldc_w 1851385311
        // a18: iload 18
        // a1a: ldc_w -2040166977
        // a1d: ixor
        // a1e: iload 18
        // a20: ldc_w -1330601219
        // a23: ixor
        // a24: iload 18
        // a26: iload 17
        // a28: ixor
        // a29: ior
        // a2a: ifne a2f
        // a2d: aconst_null
        // a2e: athrow
        // a2f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a32: ldc2_w 2479781754995525401
        // a35: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // a38: ldc_w 1851385310
        // a3b: iload 18
        // a3d: ldc_w -1272937488
        // a40: ixor
        // a41: iload 18
        // a43: ldc_w -1330589656
        // a46: ixor
        // a47: iload 18
        // a49: iload 17
        // a4b: ixor
        // a4c: ior
        // a4d: ifne a52
        // a50: aconst_null
        // a51: athrow
        // a52: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a55: ldc2_w 7062160828878793251
        // a58: iload 18
        // a5a: ldc_w -1330627557
        // a5d: ixor
        // a5e: iload 18
        // a60: ldc_w -1330400069
        // a63: ixor
        // a64: iadd
        // a65: ifge a6a
        // a68: aconst_null
        // a69: athrow
        // a6a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // a6d: iload 18
        // a6f: ldc_w -1329756261
        // a72: ixor
        // a73: iload 18
        // a75: ldc_w -1330232354
        // a78: ixor
        // a79: iadd
        // a7a: ifge a7f
        // a7d: aconst_null
        // a7e: athrow
        // a7f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // a82: aload 6
        // a84: invokevirtual net/fabricmc/loader/impl/ModContainerImpl.getMetadata ()Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;
        // a87: iload 18
        // a89: ldc_w -1330578549
        // a8c: ixor
        // a8d: iload 18
        // a8f: iload 17
        // a91: ixor
        // a92: ior
        // a93: ifne a98
        // a96: aconst_null
        // a97: athrow
        // a98: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getName ()Ljava/lang/String; 1
        // a9d: aload 2
        // a9e: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getVersion ()Lnet/fabricmc/loader/api/Version; 1
        // aa3: iload 18
        // aa5: ldc_w -1330591561
        // aa8: ixor
        // aa9: iload 18
        // aab: ldc_w -1330591561
        // aae: ixor
        // aaf: iload 18
        // ab1: iload 17
        // ab3: ixor
        // ab4: iadd
        // ab5: imul
        // ab6: iload 18
        // ab8: iload 16
        // aba: ixor
        // abb: irem
        // abc: ifeq ac1
        // abf: aconst_null
        // ac0: athrow
        // ac1: invokeinterface net/fabricmc/loader/api/Version.getFriendlyString ()Ljava/lang/String; 1
        // ac6: ldc_w 1851385309
        // ac9: iload 18
        // acb: ldc_w 1969733219
        // ace: ixor
        // acf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // ad2: ldc2_w 6362518917386329301
        // ad5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // ad8: ldc_w 1851385308
        // adb: iload 18
        // add: ldc_w -831600206
        // ae0: ixor
        // ae1: iload 18
        // ae3: ldc_w -1330591387
        // ae6: ixor
        // ae7: iload 18
        // ae9: ldc_w -1330591387
        // aec: ixor
        // aed: iload 18
        // aef: iload 17
        // af1: ixor
        // af2: iadd
        // af3: imul
        // af4: iload 18
        // af6: iload 16
        // af8: ixor
        // af9: irem
        // afa: ifeq aff
        // afd: aconst_null
        // afe: athrow
        // aff: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b02: ldc2_w 2737804045990245207
        // b05: iload 18
        // b07: ldc_w -1330595283
        // b0a: ixor
        // b0b: iload 18
        // b0d: iload 17
        // b0f: ixor
        // b10: ior
        // b11: ifne b16
        // b14: aconst_null
        // b15: athrow
        // b16: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // b19: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // b1c: swap
        // b1d: ldc_w "."
        // b20: astore 15
        // b22: astore 14
        // b24: astore 13
        // b26: astore 12
        // b28: new java/lang/StringBuilder
        // b2b: dup
        // b2c: iload 18
        // b2e: ldc_w -1330270506
        // b31: ixor
        // b32: iload 18
        // b34: ldc_w -1330591653
        // b37: ixor
        // b38: iadd
        // b39: ifge b3e
        // b3c: aconst_null
        // b3d: athrow
        // b3e: invokespecial java/lang/StringBuilder.<init> ()V
        // b41: aload 12
        // b43: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // b46: aload 13
        // b48: iload 18
        // b4a: ldc_w -1330596535
        // b4d: ixor
        // b4e: iload 18
        // b50: iload 17
        // b52: ixor
        // b53: ior
        // b54: ifne b59
        // b57: aconst_null
        // b58: athrow
        // b59: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // b5c: aload 14
        // b5e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // b61: aload 15
        // b63: iload 18
        // b65: ldc_w -1330606322
        // b68: ixor
        // b69: iload 18
        // b6b: ldc_w -1330371457
        // b6e: ixor
        // b6f: iadd
        // b70: ifge b75
        // b73: aconst_null
        // b74: athrow
        // b75: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // b78: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // b7b: iload 18
        // b7d: ldc_w -1330591447
        // b80: ixor
        // b81: iload 18
        // b83: ldc_w -1330591447
        // b86: ixor
        // b87: iload 18
        // b89: iload 17
        // b8b: ixor
        // b8c: iadd
        // b8d: imul
        // b8e: iload 18
        // b90: iload 16
        // b92: ixor
        // b93: irem
        // b94: ifeq b99
        // b97: aconst_null
        // b98: athrow
        // b99: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // b9c: iload 18
        // b9e: ldc_w -1330591719
        // ba1: ixor
        // ba2: iload 18
        // ba4: ldc_w -1330591719
        // ba7: ixor
        // ba8: iload 18
        // baa: iload 17
        // bac: ixor
        // bad: iadd
        // bae: imul
        // baf: iload 18
        // bb1: iload 16
        // bb3: ixor
        // bb4: irem
        // bb5: ifeq bba
        // bb8: aconst_null
        // bb9: athrow
        // bba: athrow
        // bbb: iload 18
        // bbd: ldc_w -1330601009
        // bc0: ixor
        // bc1: iload 18
        // bc3: iload 17
        // bc5: ixor
        // bc6: ior
        // bc7: ifne bcc
        // bca: aconst_null
        // bcb: athrow
        // bcc: athrow
        // bcd: iload 4
        // bcf: iload 3
        // bd0: ifne bee
        // bd3: ifeq 86a
        // bd6: goto bec
        // bd9: iload 18
        // bdb: ldc_w -1330642129
        // bde: ixor
        // bdf: iload 18
        // be1: ldc_w -1330446085
        // be4: ixor
        // be5: iadd
        // be6: ifge beb
        // be9: aconst_null
        // bea: athrow
        // beb: athrow
        // bec: iload 4
        // bee: iload 3
        // bef: ifne 7c2
        // bf2: ifeq 7aa
        // bf5: iload 18
        // bf7: ldc_w -1330591539
        // bfa: ixor
        // bfb: iload 18
        // bfd: ldc_w -1330591539
        // c00: ixor
        // c01: iload 18
        // c03: iload 17
        // c05: ixor
        // c06: iadd
        // c07: imul
        // c08: iload 18
        // c0a: iload 16
        // c0c: ixor
        // c0d: irem
        // c0e: ifeq c13
        // c11: aconst_null
        // c12: athrow
        // c13: return
    }

    static q9c1016a7aaf841d094528452b411cf00aab bbb(FabricLoaderImpl param0, String param1) throws q9c1016a7aaf841d094528452b411cf00bab {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 000: ldc_w 225187927
        // 003: istore 10
        // 005: ldc_w 225187926
        // 008: istore 9
        // 00a: ldc_w 225187925
        // 00d: istore 8
        // 00f: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.a I
        // 012: istore 2
        // 013: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 016: iload 10
        // 018: ldc_w 225191667
        // 01b: ixor
        // 01c: iload 10
        // 01e: iload 9
        // 020: ixor
        // 021: ior
        // 022: ifne 027
        // 025: aconst_null
        // 026: athrow
        // 027: invokestatic java/lang/StackWalker.getInstance ()Ljava/lang/StackWalker;
        // 02a: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bb (Ljava/util/stream/Stream;)Ljava/lang/Boolean;, (Ljava/util/stream/Stream;)Ljava/lang/Boolean; ]
        // 02f: iload 10
        // 031: ldc_w 225187954
        // 034: ixor
        // 035: iload 10
        // 037: ldc_w 225187954
        // 03a: ixor
        // 03b: iload 10
        // 03d: iload 9
        // 03f: ixor
        // 040: iadd
        // 041: imul
        // 042: iload 10
        // 044: iload 8
        // 046: ixor
        // 047: irem
        // 048: ifeq 04d
        // 04b: aconst_null
        // 04c: athrow
        // 04d: invokevirtual java/lang/StackWalker.walk (Ljava/util/function/Function;)Ljava/lang/Object;
        // 050: checkcast java/lang/Boolean
        // 053: invokevirtual java/lang/Boolean.booleanValue ()Z
        // 056: istore 4
        // 058: istore 3
        // 059: iload 4
        // 05b: ifne 1af
        // 05e: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 061: dup
        // 062: ldc_w 1851385299
        // 065: iload 10
        // 067: ldc_w 785889731
        // 06a: ixor
        // 06b: iload 10
        // 06d: ldc_w 225210618
        // 070: ixor
        // 071: iload 10
        // 073: iload 9
        // 075: ixor
        // 076: ior
        // 077: ifne 07c
        // 07a: aconst_null
        // 07b: athrow
        // 07c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 07f: ldc2_w 2245009537577913893
        // 082: iload 10
        // 084: ldc_w 225187989
        // 087: ixor
        // 088: iload 10
        // 08a: ldc_w 225187989
        // 08d: ixor
        // 08e: iload 10
        // 090: iload 9
        // 092: ixor
        // 093: iadd
        // 094: imul
        // 095: iload 10
        // 097: iload 8
        // 099: ixor
        // 09a: irem
        // 09b: ifeq 0a0
        // 09e: aconst_null
        // 09f: athrow
        // 0a0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0a3: ldc_w 1851385298
        // 0a6: iload 10
        // 0a8: ldc_w -498601388
        // 0ab: ixor
        // 0ac: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0af: ldc2_w 3390619080286797515
        // 0b2: iload 10
        // 0b4: ldc_w 225194971
        // 0b7: ixor
        // 0b8: iload 10
        // 0ba: iload 9
        // 0bc: ixor
        // 0bd: ior
        // 0be: ifne 0c3
        // 0c1: aconst_null
        // 0c2: athrow
        // 0c3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0c6: iload 10
        // 0c8: ldc_w 225188018
        // 0cb: ixor
        // 0cc: iload 10
        // 0ce: ldc_w 225188018
        // 0d1: ixor
        // 0d2: iload 10
        // 0d4: iload 9
        // 0d6: ixor
        // 0d7: iadd
        // 0d8: imul
        // 0d9: iload 10
        // 0db: iload 8
        // 0dd: ixor
        // 0de: irem
        // 0df: ifeq 0e4
        // 0e2: aconst_null
        // 0e3: athrow
        // 0e4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 0e7: ldc_w 1851385297
        // 0ea: iload 10
        // 0ec: ldc_w 1782482808
        // 0ef: ixor
        // 0f0: iload 10
        // 0f2: ldc_w 225188157
        // 0f5: ixor
        // 0f6: iload 10
        // 0f8: ldc_w 225188157
        // 0fb: ixor
        // 0fc: iload 10
        // 0fe: iload 9
        // 100: ixor
        // 101: iadd
        // 102: imul
        // 103: iload 10
        // 105: iload 8
        // 107: ixor
        // 108: irem
        // 109: ifeq 10e
        // 10c: aconst_null
        // 10d: athrow
        // 10e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 111: ldc2_w 308976395166012662
        // 114: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 117: ldc_w 1851385296
        // 11a: iload 10
        // 11c: ldc_w -1994455811
        // 11f: ixor
        // 120: iload 10
        // 122: ldc_w 225206526
        // 125: ixor
        // 126: iload 10
        // 128: iload 9
        // 12a: ixor
        // 12b: ior
        // 12c: ifne 131
        // 12f: aconst_null
        // 130: athrow
        // 131: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 134: ldc2_w 8231244265839909420
        // 137: iload 10
        // 139: ldc_w 225188312
        // 13c: ixor
        // 13d: iload 10
        // 13f: ldc_w 225188312
        // 142: ixor
        // 143: iload 10
        // 145: iload 9
        // 147: ixor
        // 148: iadd
        // 149: imul
        // 14a: iload 10
        // 14c: iload 8
        // 14e: ixor
        // 14f: irem
        // 150: ifeq 155
        // 153: aconst_null
        // 154: athrow
        // 155: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 158: iload 10
        // 15a: ldc_w 225188276
        // 15d: ixor
        // 15e: iload 10
        // 160: ldc_w 225188276
        // 163: ixor
        // 164: iload 10
        // 166: iload 9
        // 168: ixor
        // 169: iadd
        // 16a: imul
        // 16b: iload 10
        // 16d: iload 8
        // 16f: ixor
        // 170: irem
        // 171: ifeq 176
        // 174: aconst_null
        // 175: athrow
        // 176: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 179: iload 10
        // 17b: ldc_w 225188315
        // 17e: ixor
        // 17f: iload 10
        // 181: ldc_w 225188315
        // 184: ixor
        // 185: iload 10
        // 187: iload 9
        // 189: ixor
        // 18a: iadd
        // 18b: imul
        // 18c: iload 10
        // 18e: iload 8
        // 190: ixor
        // 191: irem
        // 192: ifeq 197
        // 195: aconst_null
        // 196: athrow
        // 197: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 19a: iload 10
        // 19c: ldc_w 225195463
        // 19f: ixor
        // 1a0: iload 10
        // 1a2: ldc_w 224571059
        // 1a5: ixor
        // 1a6: iadd
        // 1a7: ifge 1ac
        // 1aa: aconst_null
        // 1ab: athrow
        // 1ac: athrow
        // 1ad: athrow
        // 1ae: athrow
        // 1af: aconst_null
        // 1b0: astore 5
        // 1b2: aload 0
        // 1b3: iload 10
        // 1b5: ldc_w 225188148
        // 1b8: ixor
        // 1b9: iload 10
        // 1bb: ldc_w 225188148
        // 1be: ixor
        // 1bf: iload 10
        // 1c1: iload 9
        // 1c3: ixor
        // 1c4: iadd
        // 1c5: imul
        // 1c6: iload 10
        // 1c8: iload 8
        // 1ca: ixor
        // 1cb: irem
        // 1cc: ifeq 1d1
        // 1cf: aconst_null
        // 1d0: athrow
        // 1d1: invokevirtual net/fabricmc/loader/impl/FabricLoaderImpl.getModsInternal ()Ljava/util/List;
        // 1d4: iload 10
        // 1d6: ldc_w 225189959
        // 1d9: ixor
        // 1da: iload 10
        // 1dc: iload 9
        // 1de: ixor
        // 1df: ior
        // 1e0: ifne 1e5
        // 1e3: aconst_null
        // 1e4: athrow
        // 1e5: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
        // 1ea: astore 6
        // 1ec: aload 6
        // 1ee: iload 10
        // 1f0: ldc_w 225183252
        // 1f3: ixor
        // 1f4: iload 10
        // 1f6: iload 9
        // 1f8: ixor
        // 1f9: ior
        // 1fa: ifne 1ff
        // 1fd: aconst_null
        // 1fe: athrow
        // 1ff: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 204: ifeq 40f
        // 207: aload 6
        // 209: iload 10
        // 20b: ldc_w 225188390
        // 20e: ixor
        // 20f: iload 10
        // 211: ldc_w 224438035
        // 214: ixor
        // 215: iadd
        // 216: ifge 21b
        // 219: aconst_null
        // 21a: athrow
        // 21b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 220: checkcast net/fabricmc/loader/impl/ModContainerImpl
        // 223: iload 2
        // 224: ifne 411
        // 227: astore 7
        // 229: iload 3
        // 22a: ifne 559
        // 22d: aload 7
        // 22f: iload 3
        // 230: iload 2
        // 231: ifne 2bb
        // 234: ifne 2ba
        // 237: goto 24d
        // 23a: iload 10
        // 23c: ldc_w 225202438
        // 23f: ixor
        // 240: iload 10
        // 242: ldc_w 224889638
        // 245: ixor
        // 246: iadd
        // 247: ifge 24c
        // 24a: aconst_null
        // 24b: athrow
        // 24c: athrow
        // 24d: goto 251
        // 250: athrow
        // 251: iload 10
        // 253: ldc_w 225188067
        // 256: ixor
        // 257: iload 10
        // 259: ldc_w 225188067
        // 25c: ixor
        // 25d: iload 10
        // 25f: iload 9
        // 261: ixor
        // 262: iadd
        // 263: imul
        // 264: iload 10
        // 266: iload 8
        // 268: ixor
        // 269: irem
        // 26a: ifeq 26f
        // 26d: aconst_null
        // 26e: athrow
        // 26f: invokevirtual net/fabricmc/loader/impl/ModContainerImpl.getMetadata ()Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;
        // 272: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getLanguageAdapterDefinitions ()Ljava/util/Map; 1
        // 277: aload 1
        // 278: iload 10
        // 27a: ldc_w 225188108
        // 27d: ixor
        // 27e: iload 10
        // 280: ldc_w 225188108
        // 283: ixor
        // 284: iload 10
        // 286: iload 9
        // 288: ixor
        // 289: iadd
        // 28a: imul
        // 28b: iload 10
        // 28d: iload 8
        // 28f: ixor
        // 290: irem
        // 291: ifeq 296
        // 294: aconst_null
        // 295: athrow
        // 296: invokeinterface java/util/Map.containsValue (Ljava/lang/Object;)Z 2
        // 29b: ifne 2b8
        // 29e: goto 2b4
        // 2a1: iload 10
        // 2a3: ldc_w 224881107
        // 2a6: ixor
        // 2a7: iload 10
        // 2a9: ldc_w 225228974
        // 2ac: ixor
        // 2ad: iadd
        // 2ae: ifge 2b3
        // 2b1: aconst_null
        // 2b2: athrow
        // 2b3: athrow
        // 2b4: goto 1ec
        // 2b7: athrow
        // 2b8: aload 5
        // 2ba: iload 3
        // 2bb: ifne 405
        // 2be: ifnull 403
        // 2c1: goto 2d6
        // 2c4: iload 10
        // 2c6: ldc_w 225213278
        // 2c9: ixor
        // 2ca: iload 10
        // 2cc: iload 9
        // 2ce: ixor
        // 2cf: ior
        // 2d0: ifne 2d5
        // 2d3: aconst_null
        // 2d4: athrow
        // 2d5: athrow
        // 2d6: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 2d9: dup
        // 2da: ldc_w 1851385303
        // 2dd: iload 10
        // 2df: ldc_w -1711738569
        // 2e2: ixor
        // 2e3: iload 10
        // 2e5: ldc_w 225212446
        // 2e8: ixor
        // 2e9: iload 10
        // 2eb: ldc_w 225067342
        // 2ee: ixor
        // 2ef: iadd
        // 2f0: ifge 2f5
        // 2f3: aconst_null
        // 2f4: athrow
        // 2f5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2f8: ldc2_w 7765159157478001765
        // 2fb: iload 10
        // 2fd: ldc_w 225306547
        // 300: ixor
        // 301: iload 10
        // 303: ldc_w 225278398
        // 306: ixor
        // 307: iadd
        // 308: ifge 30d
        // 30b: aconst_null
        // 30c: athrow
        // 30d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 310: ldc_w 1851385302
        // 313: iload 10
        // 315: ldc_w -2078294001
        // 318: ixor
        // 319: iload 10
        // 31b: ldc_w 224889638
        // 31e: ixor
        // 31f: iload 10
        // 321: ldc_w 224848438
        // 324: ixor
        // 325: iadd
        // 326: ifge 32b
        // 329: aconst_null
        // 32a: athrow
        // 32b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 32e: ldc2_w 867135081380636090
        // 331: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 334: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 337: ldc_w 1851385301
        // 33a: iload 10
        // 33c: ldc_w -1084866316
        // 33f: ixor
        // 340: iload 10
        // 342: ldc_w 224507958
        // 345: ixor
        // 346: iload 10
        // 348: ldc_w 224429054
        // 34b: ixor
        // 34c: iadd
        // 34d: ifge 352
        // 350: aconst_null
        // 351: athrow
        // 352: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 355: ldc2_w 7111167605646400863
        // 358: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 35b: ldc_w 1851385300
        // 35e: iload 10
        // 360: ldc_w 1654497644
        // 363: ixor
        // 364: iload 10
        // 366: ldc_w 225087094
        // 369: ixor
        // 36a: iload 10
        // 36c: ldc_w 224934918
        // 36f: ixor
        // 370: iadd
        // 371: ifge 376
        // 374: aconst_null
        // 375: athrow
        // 376: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 379: ldc2_w 6708821453802110594
        // 37c: iload 10
        // 37e: ldc_w 225187923
        // 381: ixor
        // 382: iload 10
        // 384: ldc_w 225187923
        // 387: ixor
        // 388: iload 10
        // 38a: iload 9
        // 38c: ixor
        // 38d: iadd
        // 38e: imul
        // 38f: iload 10
        // 391: iload 8
        // 393: ixor
        // 394: irem
        // 395: ifeq 39a
        // 398: aconst_null
        // 399: athrow
        // 39a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 39d: iload 10
        // 39f: ldc_w 225188001
        // 3a2: ixor
        // 3a3: iload 10
        // 3a5: ldc_w 225188001
        // 3a8: ixor
        // 3a9: iload 10
        // 3ab: iload 9
        // 3ad: ixor
        // 3ae: iadd
        // 3af: imul
        // 3b0: iload 10
        // 3b2: iload 8
        // 3b4: ixor
        // 3b5: irem
        // 3b6: ifeq 3bb
        // 3b9: aconst_null
        // 3ba: athrow
        // 3bb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 3be: iload 10
        // 3c0: ldc_w 225195476
        // 3c3: ixor
        // 3c4: iload 10
        // 3c6: iload 9
        // 3c8: ixor
        // 3c9: ior
        // 3ca: ifne 3cf
        // 3cd: aconst_null
        // 3ce: athrow
        // 3cf: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 3d2: iload 10
        // 3d4: ldc_w 225188327
        // 3d7: ixor
        // 3d8: iload 10
        // 3da: ldc_w 225188327
        // 3dd: ixor
        // 3de: iload 10
        // 3e0: iload 9
        // 3e2: ixor
        // 3e3: iadd
        // 3e4: imul
        // 3e5: iload 10
        // 3e7: iload 8
        // 3e9: ixor
        // 3ea: irem
        // 3eb: ifeq 3f0
        // 3ee: aconst_null
        // 3ef: athrow
        // 3f0: athrow
        // 3f1: iload 10
        // 3f3: ldc_w 225198647
        // 3f6: ixor
        // 3f7: iload 10
        // 3f9: iload 9
        // 3fb: ixor
        // 3fc: ior
        // 3fd: ifne 402
        // 400: aconst_null
        // 401: athrow
        // 402: athrow
        // 403: aload 7
        // 405: astore 5
        // 407: iload 3
        // 408: iload 2
        // 409: ifne 204
        // 40c: ifeq 1ec
        // 40f: aload 5
        // 411: iload 3
        // 412: ifne 55b
        // 415: ifnonnull 559
        // 418: goto 42d
        // 41b: iload 10
        // 41d: ldc_w 225211054
        // 420: ixor
        // 421: iload 10
        // 423: iload 9
        // 425: ixor
        // 426: ior
        // 427: ifne 42c
        // 42a: aconst_null
        // 42b: athrow
        // 42c: athrow
        // 42d: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 430: dup
        // 431: ldc_w 1851385291
        // 434: iload 10
        // 436: ldc_w 487468383
        // 439: ixor
        // 43a: iload 10
        // 43c: ldc_w 225188589
        // 43f: ixor
        // 440: iload 10
        // 442: iload 9
        // 444: ixor
        // 445: ior
        // 446: ifne 44b
        // 449: aconst_null
        // 44a: athrow
        // 44b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 44e: ldc2_w 5481593805433705586
        // 451: iload 10
        // 453: ldc_w 225188059
        // 456: ixor
        // 457: iload 10
        // 459: ldc_w 225188059
        // 45c: ixor
        // 45d: iload 10
        // 45f: iload 9
        // 461: ixor
        // 462: iadd
        // 463: imul
        // 464: iload 10
        // 466: iload 8
        // 468: ixor
        // 469: irem
        // 46a: ifeq 46f
        // 46d: aconst_null
        // 46e: athrow
        // 46f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 472: ldc_w 1851385290
        // 475: iload 10
        // 477: ldc_w -1882953833
        // 47a: ixor
        // 47b: iload 10
        // 47d: ldc_w 225192901
        // 480: ixor
        // 481: iload 10
        // 483: iload 9
        // 485: ixor
        // 486: ior
        // 487: ifne 48c
        // 48a: aconst_null
        // 48b: athrow
        // 48c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 48f: ldc2_w 2493403241366682680
        // 492: iload 10
        // 494: ldc_w 225186102
        // 497: ixor
        // 498: iload 10
        // 49a: ldc_w 224510950
        // 49d: ixor
        // 49e: iadd
        // 49f: ifge 4a4
        // 4a2: aconst_null
        // 4a3: athrow
        // 4a4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 4a7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 4aa: ldc_w 1851385289
        // 4ad: iload 10
        // 4af: ldc_w 141916212
        // 4b2: ixor
        // 4b3: iload 10
        // 4b5: ldc_w 225188080
        // 4b8: ixor
        // 4b9: iload 10
        // 4bb: ldc_w 225188080
        // 4be: ixor
        // 4bf: iload 10
        // 4c1: iload 9
        // 4c3: ixor
        // 4c4: iadd
        // 4c5: imul
        // 4c6: iload 10
        // 4c8: iload 8
        // 4ca: ixor
        // 4cb: irem
        // 4cc: ifeq 4d1
        // 4cf: aconst_null
        // 4d0: athrow
        // 4d1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4d4: ldc2_w 3825763477719102042
        // 4d7: iload 10
        // 4d9: ldc_w 225187894
        // 4dc: ixor
        // 4dd: iload 10
        // 4df: ldc_w 225187894
        // 4e2: ixor
        // 4e3: iload 10
        // 4e5: iload 9
        // 4e7: ixor
        // 4e8: iadd
        // 4e9: imul
        // 4ea: iload 10
        // 4ec: iload 8
        // 4ee: ixor
        // 4ef: irem
        // 4f0: ifeq 4f5
        // 4f3: aconst_null
        // 4f4: athrow
        // 4f5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 4f8: ldc_w 1851385288
        // 4fb: iload 10
        // 4fd: ldc_w -1740671079
        // 500: ixor
        // 501: iload 10
        // 503: ldc_w 225195582
        // 506: ixor
        // 507: iload 10
        // 509: ldc_w 224781510
        // 50c: ixor
        // 50d: iadd
        // 50e: ifge 513
        // 511: aconst_null
        // 512: athrow
        // 513: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 516: ldc2_w 3572553428859648943
        // 519: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 51c: iload 10
        // 51e: ldc_w 224934918
        // 521: ixor
        // 522: iload 10
        // 524: ldc_w 224483655
        // 527: ixor
        // 528: iadd
        // 529: ifge 52e
        // 52c: aconst_null
        // 52d: athrow
        // 52e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 531: iload 10
        // 533: ldc_w 224732211
        // 536: ixor
        // 537: iload 10
        // 539: ldc_w 225186694
        // 53c: ixor
        // 53d: iadd
        // 53e: ifge 543
        // 541: aconst_null
        // 542: athrow
        // 543: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 546: athrow
        // 547: iload 10
        // 549: ldc_w 225211276
        // 54c: ixor
        // 54d: iload 10
        // 54f: iload 9
        // 551: ixor
        // 552: ior
        // 553: ifne 558
        // 556: aconst_null
        // 557: athrow
        // 558: athrow
        // 559: aload 5
        // 55b: invokevirtual net/fabricmc/loader/impl/ModContainerImpl.getCodeSourcePaths ()Ljava/util/List;
        // 55e: astore 6
        // 560: aload 6
        // 562: iload 3
        // 563: ifne 5d0
        // 566: iload 10
        // 568: ldc_w 225210510
        // 56b: ixor
        // 56c: iload 10
        // 56e: iload 9
        // 570: ixor
        // 571: ior
        // 572: ifne 577
        // 575: aconst_null
        // 576: athrow
        // 577: invokeinterface java/util/List.size ()I 1
        // 57c: bipush 1
        // 57d: if_icmpne 6d5
        // 580: goto 584
        // 583: athrow
        // 584: aload 6
        // 586: iload 2
        // 587: ifne 62b
        // 58a: bipush 0
        // 58b: iload 3
        // 58c: ifne 608
        // 58f: goto 593
        // 592: athrow
        // 593: goto 597
        // 596: athrow
        // 597: iload 10
        // 599: ldc_w 225187893
        // 59c: ixor
        // 59d: iload 10
        // 59f: ldc_w 225187893
        // 5a2: ixor
        // 5a3: iload 10
        // 5a5: iload 9
        // 5a7: ixor
        // 5a8: iadd
        // 5a9: imul
        // 5aa: iload 10
        // 5ac: iload 8
        // 5ae: ixor
        // 5af: irem
        // 5b0: ifeq 5b5
        // 5b3: aconst_null
        // 5b4: athrow
        // 5b5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
        // 5ba: goto 5d0
        // 5bd: iload 10
        // 5bf: ldc_w 225179382
        // 5c2: ixor
        // 5c3: iload 10
        // 5c5: ldc_w 225189822
        // 5c8: ixor
        // 5c9: iadd
        // 5ca: ifge 5cf
        // 5cd: aconst_null
        // 5ce: athrow
        // 5cf: athrow
        // 5d0: checkcast java/nio/file/Path
        // 5d3: bipush 0
        // 5d4: anewarray 963
        // 5d7: invokestatic java/nio/file/Files.isRegularFile (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
        // 5da: ifeq 6d5
        // 5dd: aload 6
        // 5df: bipush 0
        // 5e0: goto 608
        // 5e3: iload 10
        // 5e5: ldc_w 225188214
        // 5e8: ixor
        // 5e9: iload 10
        // 5eb: ldc_w 225202099
        // 5ee: ixor
        // 5ef: iadd
        // 5f0: ifge 5f5
        // 5f3: aconst_null
        // 5f4: athrow
        // 5f5: athrow
        // 5f6: iload 10
        // 5f8: ldc_w 225193561
        // 5fb: ixor
        // 5fc: iload 10
        // 5fe: iload 9
        // 600: ixor
        // 601: ior
        // 602: ifne 607
        // 605: aconst_null
        // 606: athrow
        // 607: athrow
        // 608: iload 10
        // 60a: ldc_w 225188334
        // 60d: ixor
        // 60e: iload 10
        // 610: ldc_w 225188334
        // 613: ixor
        // 614: iload 10
        // 616: iload 9
        // 618: ixor
        // 619: iadd
        // 61a: imul
        // 61b: iload 10
        // 61d: iload 8
        // 61f: ixor
        // 620: irem
        // 621: ifeq 626
        // 624: aconst_null
        // 625: athrow
        // 626: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
        // 62b: checkcast java/nio/file/Path
        // 62e: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
        // 633: iload 10
        // 635: ldc_w 225188328
        // 638: ixor
        // 639: iload 10
        // 63b: ldc_w 225188328
        // 63e: ixor
        // 63f: iload 10
        // 641: iload 9
        // 643: ixor
        // 644: iadd
        // 645: imul
        // 646: iload 10
        // 648: iload 8
        // 64a: ixor
        // 64b: irem
        // 64c: ifeq 651
        // 64f: aconst_null
        // 650: athrow
        // 651: invokeinterface java/nio/file/Path.toString ()Ljava/lang/String; 1
        // 656: ldc_w 1851385295
        // 659: iload 10
        // 65b: ldc_w 1499418123
        // 65e: ixor
        // 65f: iload 10
        // 661: ldc_w 225209765
        // 664: ixor
        // 665: iload 10
        // 667: iload 9
        // 669: ixor
        // 66a: ior
        // 66b: ifne 670
        // 66e: aconst_null
        // 66f: athrow
        // 670: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 673: ldc2_w 7067153719491426206
        // 676: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 679: ldc_w 1851385294
        // 67c: iload 10
        // 67e: ldc_w -1753845729
        // 681: ixor
        // 682: iload 10
        // 684: ldc_w 225186254
        // 687: ixor
        // 688: iload 10
        // 68a: iload 9
        // 68c: ixor
        // 68d: ior
        // 68e: ifne 693
        // 691: aconst_null
        // 692: athrow
        // 693: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 696: ldc2_w 8300961536722186872
        // 699: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 69c: iload 10
        // 69e: ldc_w 225188332
        // 6a1: ixor
        // 6a2: iload 10
        // 6a4: ldc_w 225188332
        // 6a7: ixor
        // 6a8: iload 10
        // 6aa: iload 9
        // 6ac: ixor
        // 6ad: iadd
        // 6ae: imul
        // 6af: iload 10
        // 6b1: iload 8
        // 6b3: ixor
        // 6b4: irem
        // 6b5: ifeq 6ba
        // 6b8: aconst_null
        // 6b9: athrow
        // 6ba: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 6bd: iload 10
        // 6bf: ldc_w 225188951
        // 6c2: ixor
        // 6c3: iload 10
        // 6c5: ldc_w 225338823
        // 6c8: ixor
        // 6c9: iadd
        // 6ca: ifge 6cf
        // 6cd: aconst_null
        // 6ce: athrow
        // 6cf: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
        // 6d2: ifne 7ee
        // 6d5: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 6d8: dup
        // 6d9: ldc_w 1851385293
        // 6dc: iload 10
        // 6de: ldc_w -256947419
        // 6e1: ixor
        // 6e2: iload 10
        // 6e4: ldc_w 225188166
        // 6e7: ixor
        // 6e8: iload 10
        // 6ea: ldc_w 225188166
        // 6ed: ixor
        // 6ee: iload 10
        // 6f0: iload 9
        // 6f2: ixor
        // 6f3: iadd
        // 6f4: imul
        // 6f5: iload 10
        // 6f7: iload 8
        // 6f9: ixor
        // 6fa: irem
        // 6fb: ifeq 700
        // 6fe: aconst_null
        // 6ff: athrow
        // 700: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 703: ldc2_w 5481593805433705586
        // 706: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 709: ldc_w 1851385292
        // 70c: iload 10
        // 70e: ldc_w 1438425914
        // 711: ixor
        // 712: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 715: ldc2_w 2493403241366682680
        // 718: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 71b: iload 10
        // 71d: ldc_w 225214041
        // 720: ixor
        // 721: iload 10
        // 723: iload 9
        // 725: ixor
        // 726: ior
        // 727: ifne 72c
        // 72a: aconst_null
        // 72b: athrow
        // 72c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 72f: ldc_w 1851385283
        // 732: iload 10
        // 734: ldc_w 1040900052
        // 737: ixor
        // 738: iload 10
        // 73a: ldc_w 225188171
        // 73d: ixor
        // 73e: iload 10
        // 740: ldc_w 225188171
        // 743: ixor
        // 744: iload 10
        // 746: iload 9
        // 748: ixor
        // 749: iadd
        // 74a: imul
        // 74b: iload 10
        // 74d: iload 8
        // 74f: ixor
        // 750: irem
        // 751: ifeq 756
        // 754: aconst_null
        // 755: athrow
        // 756: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 759: ldc2_w 2877047250724331973
        // 75c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 75f: ldc_w 1851385282
        // 762: iload 10
        // 764: ldc_w 2038013358
        // 767: ixor
        // 768: iload 10
        // 76a: ldc_w 225193915
        // 76d: ixor
        // 76e: iload 10
        // 770: iload 9
        // 772: ixor
        // 773: ior
        // 774: ifne 779
        // 777: aconst_null
        // 778: athrow
        // 779: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 77c: ldc2_w 4661398399813485139
        // 77f: iload 10
        // 781: ldc_w 224672243
        // 784: ixor
        // 785: iload 10
        // 787: ldc_w 224795315
        // 78a: ixor
        // 78b: iadd
        // 78c: ifge 791
        // 78f: aconst_null
        // 790: athrow
        // 791: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 794: iload 10
        // 796: ldc_w 225205410
        // 799: ixor
        // 79a: iload 10
        // 79c: iload 9
        // 79e: ixor
        // 79f: ior
        // 7a0: ifne 7a5
        // 7a3: aconst_null
        // 7a4: athrow
        // 7a5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 7a8: iload 10
        // 7aa: ldc_w 225191596
        // 7ad: ixor
        // 7ae: iload 10
        // 7b0: iload 9
        // 7b2: ixor
        // 7b3: ior
        // 7b4: ifne 7b9
        // 7b7: aconst_null
        // 7b8: athrow
        // 7b9: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 7bc: iload 10
        // 7be: ldc_w 225213663
        // 7c1: ixor
        // 7c2: iload 10
        // 7c4: iload 9
        // 7c6: ixor
        // 7c7: ior
        // 7c8: ifne 7cd
        // 7cb: aconst_null
        // 7cc: athrow
        // 7cd: athrow
        // 7ce: athrow
        // 7cf: iload 10
        // 7d1: ldc_w 225188069
        // 7d4: ixor
        // 7d5: iload 10
        // 7d7: ldc_w 225188069
        // 7da: ixor
        // 7db: iload 10
        // 7dd: iload 9
        // 7df: ixor
        // 7e0: iadd
        // 7e1: imul
        // 7e2: iload 10
        // 7e4: iload 8
        // 7e6: ixor
        // 7e7: irem
        // 7e8: ifeq 7ed
        // 7eb: aconst_null
        // 7ec: athrow
        // 7ed: athrow
        // 7ee: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab
        // 7f1: dup
        // 7f2: aload 0
        // 7f3: aload 5
        // 7f5: aload 6
        // 7f7: bipush 0
        // 7f8: iload 10
        // 7fa: ldc_w 225188208
        // 7fd: ixor
        // 7fe: iload 10
        // 800: ldc_w 225188208
        // 803: ixor
        // 804: iload 10
        // 806: iload 9
        // 808: ixor
        // 809: iadd
        // 80a: imul
        // 80b: iload 10
        // 80d: iload 8
        // 80f: ixor
        // 810: irem
        // 811: ifeq 816
        // 814: aconst_null
        // 815: athrow
        // 816: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
        // 81b: checkcast java/nio/file/Path
        // 81e: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.<init> (Lnet/fabricmc/loader/impl/FabricLoaderImpl;Lnet/fabricmc/loader/impl/ModContainerImpl;Ljava/nio/file/Path;)V
        // 821: iload 10
        // 823: ldc_w 224483315
        // 826: ixor
        // 827: iload 10
        // 829: ldc_w 224828243
        // 82c: ixor
        // 82d: iadd
        // 82e: ifge 833
        // 831: aconst_null
        // 832: athrow
        // 833: areturn
    }

    private static int aaaa(int var0, long var1) {
        int var4 = -538703132;
        int var10000 = var0 ^ (int)(var1 & 32767L);
        int var10002 = var4 ^ 524464092;
        if ((var4 ^ -538451264) + (var4 ^ -538360512) < 0) {
            throw null;
        } else {
            int var3 = var10000 ^ aabb(1851385281, var10002);
            if (aab[var3] == null) {
                var10002 = (int)(aa[var3] ^ var1);
                if ((var4 ^ -538167251) + (var4 ^ -538305820) < 0) {
                    throw null;
                }

                aab[var3] = var10002;
            }

            var10000 = aab[var3];
            if ((var4 ^ -538690381 | var4 ^ -538703131) == 0) {
                throw null;
            } else {
                return var10000;
            }
        }
    }

    void install(Path param1) throws q9c1016a7aaf841d094528452b411cf00bab {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 000: ldc_w 164730610
        // 003: istore 21
        // 005: ldc_w 164730611
        // 008: istore 20
        // 00a: ldc_w 164730609
        // 00d: istore 19
        // 00f: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.a I
        // 012: istore 2
        // 013: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 016: aload 0
        // 017: aload 1
        // 018: iload 20
        // 01a: ldc_w 164730386
        // 01d: ixor
        // 01e: iload 20
        // 020: ldc_w 164730386
        // 023: ixor
        // 024: iload 20
        // 026: iload 21
        // 028: ixor
        // 029: iadd
        // 02a: imul
        // 02b: iload 20
        // 02d: iload 19
        // 02f: ixor
        // 030: irem
        // 031: ifeq 036
        // 034: aconst_null
        // 035: athrow
        // 036: invokevirtual q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.b (Ljava/nio/file/Path;)Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;
        // 039: astore 6
        // 03b: istore 4
        // 03d: aload 6
        // 03f: iload 4
        // 041: iload 2
        // 042: ifne 114
        // 045: ifne 112
        // 048: goto 06a
        // 04b: iload 20
        // 04d: ldc_w 164730692
        // 050: ixor
        // 051: iload 20
        // 053: ldc_w 164730692
        // 056: ixor
        // 057: iload 20
        // 059: iload 21
        // 05b: ixor
        // 05c: iadd
        // 05d: imul
        // 05e: iload 20
        // 060: iload 19
        // 062: ixor
        // 063: irem
        // 064: ifeq 069
        // 067: aconst_null
        // 068: athrow
        // 069: athrow
        // 06a: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getId ()Ljava/lang/String; 1
        // 06f: ldc_w 1851385280
        // 072: iload 20
        // 074: ldc_w 1672636994
        // 077: ixor
        // 078: iload 20
        // 07a: ldc_w 164730571
        // 07d: ixor
        // 07e: iload 20
        // 080: ldc_w 164730571
        // 083: ixor
        // 084: iload 20
        // 086: iload 21
        // 088: ixor
        // 089: iadd
        // 08a: imul
        // 08b: iload 20
        // 08d: iload 19
        // 08f: ixor
        // 090: irem
        // 091: ifeq 096
        // 094: aconst_null
        // 095: athrow
        // 096: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 099: ldc2_w 5936932176723546024
        // 09c: iload 20
        // 09e: ldc_w 164730678
        // 0a1: ixor
        // 0a2: iload 20
        // 0a4: ldc_w 164730678
        // 0a7: ixor
        // 0a8: iload 20
        // 0aa: iload 21
        // 0ac: ixor
        // 0ad: iadd
        // 0ae: imul
        // 0af: iload 20
        // 0b1: iload 19
        // 0b3: ixor
        // 0b4: irem
        // 0b5: ifeq 0ba
        // 0b8: aconst_null
        // 0b9: athrow
        // 0ba: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0bd: ldc_w 1851385287
        // 0c0: iload 20
        // 0c2: ldc_w 562034634
        // 0c5: ixor
        // 0c6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0c9: ldc2_w 5023876411905598597
        // 0cc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0cf: iload 20
        // 0d1: ldc_w 165135075
        // 0d4: ixor
        // 0d5: iload 20
        // 0d7: ldc_w 165042698
        // 0da: ixor
        // 0db: iadd
        // 0dc: ifge 0e1
        // 0df: aconst_null
        // 0e0: athrow
        // 0e1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 0e4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
        // 0e7: ifeq 23c
        // 0ea: goto 0ee
        // 0ed: athrow
        // 0ee: aload 6
        // 0f0: goto 112
        // 0f3: iload 20
        // 0f5: ldc_w 164730747
        // 0f8: ixor
        // 0f9: iload 20
        // 0fb: ldc_w 164730747
        // 0fe: ixor
        // 0ff: iload 20
        // 101: iload 21
        // 103: ixor
        // 104: iadd
        // 105: imul
        // 106: iload 20
        // 108: iload 19
        // 10a: ixor
        // 10b: irem
        // 10c: ifeq 111
        // 10f: aconst_null
        // 110: athrow
        // 111: athrow
        // 112: iload 4
        // 114: iload 2
        // 115: ifne 169
        // 118: ifne 167
        // 11b: goto 11f
        // 11e: athrow
        // 11f: getstatic net/fabricmc/api/EnvType.CLIENT Lnet/fabricmc/api/EnvType;
        // 122: iload 20
        // 124: ldc_w 164728546
        // 127: ixor
        // 128: iload 20
        // 12a: iload 21
        // 12c: ixor
        // 12d: ior
        // 12e: ifne 133
        // 131: aconst_null
        // 132: athrow
        // 133: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.loadsInEnvironment (Lnet/fabricmc/api/EnvType;)Z 2
        // 138: ifeq 23c
        // 13b: goto 150
        // 13e: iload 20
        // 140: ldc_w 164739958
        // 143: ixor
        // 144: iload 20
        // 146: iload 21
        // 148: ixor
        // 149: ior
        // 14a: ifne 14f
        // 14d: aconst_null
        // 14e: athrow
        // 14f: athrow
        // 150: aload 6
        // 152: goto 167
        // 155: iload 20
        // 157: ldc_w 164752827
        // 15a: ixor
        // 15b: iload 20
        // 15d: iload 21
        // 15f: ixor
        // 160: ior
        // 161: ifne 166
        // 164: aconst_null
        // 165: athrow
        // 166: athrow
        // 167: iload 4
        // 169: ifne 1a1
        // 16c: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getJars ()Ljava/util/Collection; 1
        // 171: iload 20
        // 173: ldc_w 164729411
        // 176: ixor
        // 177: iload 20
        // 179: iload 21
        // 17b: ixor
        // 17c: ior
        // 17d: ifne 182
        // 180: aconst_null
        // 181: athrow
        // 182: invokeinterface java/util/Collection.isEmpty ()Z 1
        // 187: ifeq 23c
        // 18a: goto 18e
        // 18d: athrow
        // 18e: aload 6
        // 190: iload 4
        // 192: iload 2
        // 193: ifne 205
        // 196: ifne 203
        // 199: goto 19d
        // 19c: athrow
        // 19d: goto 1a1
        // 1a0: athrow
        // 1a1: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getLanguageAdapterDefinitions ()Ljava/util/Map; 1
        // 1a6: iload 20
        // 1a8: ldc_w 164730737
        // 1ab: ixor
        // 1ac: iload 20
        // 1ae: ldc_w 164730737
        // 1b1: ixor
        // 1b2: iload 20
        // 1b4: iload 21
        // 1b6: ixor
        // 1b7: iadd
        // 1b8: imul
        // 1b9: iload 20
        // 1bb: iload 19
        // 1bd: ixor
        // 1be: irem
        // 1bf: ifeq 1c4
        // 1c2: aconst_null
        // 1c3: athrow
        // 1c4: invokeinterface java/util/Map.isEmpty ()Z 1
        // 1c9: ifeq 23c
        // 1cc: aload 6
        // 1ce: goto 203
        // 1d1: iload 20
        // 1d3: ldc_w 164730839
        // 1d6: ixor
        // 1d7: iload 20
        // 1d9: ldc_w 164730839
        // 1dc: ixor
        // 1dd: iload 20
        // 1df: iload 21
        // 1e1: ixor
        // 1e2: iadd
        // 1e3: imul
        // 1e4: iload 20
        // 1e6: iload 19
        // 1e8: ixor
        // 1e9: irem
        // 1ea: ifeq 1ef
        // 1ed: aconst_null
        // 1ee: athrow
        // 1ef: athrow
        // 1f0: iload 20
        // 1f2: ldc_w 164716003
        // 1f5: ixor
        // 1f6: iload 20
        // 1f8: ldc_w 165087219
        // 1fb: ixor
        // 1fc: iadd
        // 1fd: ifge 202
        // 200: aconst_null
        // 201: athrow
        // 202: athrow
        // 203: iload 4
        // 205: ifne 343
        // 208: iload 20
        // 20a: ldc_w 164746746
        // 20d: ixor
        // 20e: iload 20
        // 210: ldc_w 165388234
        // 213: ixor
        // 214: iadd
        // 215: ifge 21a
        // 218: aconst_null
        // 219: athrow
        // 21a: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getProvides ()Ljava/util/Collection; 1
        // 21f: iload 20
        // 221: ldc_w 164742670
        // 224: ixor
        // 225: iload 20
        // 227: iload 21
        // 229: ixor
        // 22a: ior
        // 22b: ifne 230
        // 22e: aconst_null
        // 22f: athrow
        // 230: invokeinterface java/util/Collection.isEmpty ()Z 1
        // 235: ifne 32b
        // 238: goto 23c
        // 23b: athrow
        // 23c: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 23f: dup
        // 240: ldc_w 1851385286
        // 243: iload 20
        // 245: ldc_w -883929349
        // 248: ixor
        // 249: iload 20
        // 24b: ldc_w 164734220
        // 24e: ixor
        // 24f: iload 20
        // 251: iload 21
        // 253: ixor
        // 254: ior
        // 255: ifne 25a
        // 258: aconst_null
        // 259: athrow
        // 25a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 25d: ldc2_w 4242343486829232345
        // 260: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 263: ldc_w 1851385285
        // 266: iload 20
        // 268: ldc_w 2007321839
        // 26b: ixor
        // 26c: iload 20
        // 26e: ldc_w 164726957
        // 271: ixor
        // 272: iload 20
        // 274: iload 21
        // 276: ixor
        // 277: ior
        // 278: ifne 27d
        // 27b: aconst_null
        // 27c: athrow
        // 27d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 280: ldc2_w 7316785908758828429
        // 283: iload 20
        // 285: ldc_w 164668595
        // 288: ixor
        // 289: iload 20
        // 28b: ldc_w 164993786
        // 28e: ixor
        // 28f: iadd
        // 290: ifge 295
        // 293: aconst_null
        // 294: athrow
        // 295: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 298: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 29b: ldc_w 1851385284
        // 29e: iload 20
        // 2a0: ldc_w -1695951795
        // 2a3: ixor
        // 2a4: iload 20
        // 2a6: ldc_w 164742489
        // 2a9: ixor
        // 2aa: iload 20
        // 2ac: iload 21
        // 2ae: ixor
        // 2af: ior
        // 2b0: ifne 2b5
        // 2b3: aconst_null
        // 2b4: athrow
        // 2b5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2b8: ldc2_w 2151399950315274714
        // 2bb: iload 20
        // 2bd: ldc_w 164730538
        // 2c0: ixor
        // 2c1: iload 20
        // 2c3: ldc_w 164730538
        // 2c6: ixor
        // 2c7: iload 20
        // 2c9: iload 21
        // 2cb: ixor
        // 2cc: iadd
        // 2cd: imul
        // 2ce: iload 20
        // 2d0: iload 19
        // 2d2: ixor
        // 2d3: irem
        // 2d4: ifeq 2d9
        // 2d7: aconst_null
        // 2d8: athrow
        // 2d9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2dc: ldc_w 1851385275
        // 2df: iload 20
        // 2e1: ldc_w -860652324
        // 2e4: ixor
        // 2e5: iload 20
        // 2e7: ldc_w 164808375
        // 2ea: ixor
        // 2eb: iload 20
        // 2ed: ldc_w 165488627
        // 2f0: ixor
        // 2f1: iadd
        // 2f2: ifge 2f7
        // 2f5: aconst_null
        // 2f6: athrow
        // 2f7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2fa: ldc2_w 2824972089310838468
        // 2fd: iload 20
        // 2ff: ldc_w 164742074
        // 302: ixor
        // 303: iload 20
        // 305: iload 21
        // 307: ixor
        // 308: ior
        // 309: ifne 30e
        // 30c: aconst_null
        // 30d: athrow
        // 30e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 311: iload 20
        // 313: ldc_w 165264355
        // 316: ixor
        // 317: iload 20
        // 319: ldc_w 165505322
        // 31c: ixor
        // 31d: iadd
        // 31e: ifge 323
        // 321: aconst_null
        // 322: athrow
        // 323: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 326: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 329: athrow
        // 32a: athrow
        // 32b: aload 0
        // 32c: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.b Lnet/fabricmc/loader/impl/ModContainerImpl;
        // 32f: iload 20
        // 331: ldc_w 164733881
        // 334: ixor
        // 335: iload 20
        // 337: iload 21
        // 339: ixor
        // 33a: ior
        // 33b: ifne 340
        // 33e: aconst_null
        // 33f: athrow
        // 340: invokevirtual net/fabricmc/loader/impl/ModContainerImpl.getMetadata ()Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;
        // 343: astore 7
        // 345: aload 7
        // 347: iload 20
        // 349: ldc_w 164844055
        // 34c: ixor
        // 34d: iload 20
        // 34f: ldc_w 165432642
        // 352: ixor
        // 353: iadd
        // 354: ifge 359
        // 357: aconst_null
        // 358: athrow
        // 359: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getId ()Ljava/lang/String; 1
        // 35e: ldc_w 1851385274
        // 361: iload 20
        // 363: ldc_w 1209260686
        // 366: ixor
        // 367: iload 20
        // 369: ldc_w 164730654
        // 36c: ixor
        // 36d: iload 20
        // 36f: ldc_w 164730654
        // 372: ixor
        // 373: iload 20
        // 375: iload 21
        // 377: ixor
        // 378: iadd
        // 379: imul
        // 37a: iload 20
        // 37c: iload 19
        // 37e: ixor
        // 37f: irem
        // 380: ifeq 385
        // 383: aconst_null
        // 384: athrow
        // 385: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 388: ldc2_w 3957163794886344186
        // 38b: iload 20
        // 38d: ldc_w 164644354
        // 390: ixor
        // 391: iload 20
        // 393: ldc_w 164869271
        // 396: ixor
        // 397: iadd
        // 398: ifge 39d
        // 39b: aconst_null
        // 39c: athrow
        // 39d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3a0: ldc_w 1851385273
        // 3a3: iload 20
        // 3a5: ldc_w 1935627974
        // 3a8: ixor
        // 3a9: iload 20
        // 3ab: ldc_w 164731322
        // 3ae: ixor
        // 3af: iload 20
        // 3b1: iload 21
        // 3b3: ixor
        // 3b4: ior
        // 3b5: ifne 3ba
        // 3b8: aconst_null
        // 3b9: athrow
        // 3ba: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3bd: ldc2_w 2065354093422475641
        // 3c0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3c3: iload 20
        // 3c5: ldc_w 164738834
        // 3c8: ixor
        // 3c9: iload 20
        // 3cb: iload 21
        // 3cd: ixor
        // 3ce: ior
        // 3cf: ifne 3d4
        // 3d2: aconst_null
        // 3d3: athrow
        // 3d4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 3d7: iload 20
        // 3d9: ldc_w 164756109
        // 3dc: ixor
        // 3dd: iload 20
        // 3df: iload 21
        // 3e1: ixor
        // 3e2: ior
        // 3e3: ifne 3e8
        // 3e6: aconst_null
        // 3e7: athrow
        // 3e8: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
        // 3eb: iload 4
        // 3ed: ifne 42c
        // 3f0: ifne 42f
        // 3f3: goto 415
        // 3f6: iload 20
        // 3f8: ldc_w 164730602
        // 3fb: ixor
        // 3fc: iload 20
        // 3fe: ldc_w 164730602
        // 401: ixor
        // 402: iload 20
        // 404: iload 21
        // 406: ixor
        // 407: iadd
        // 408: imul
        // 409: iload 20
        // 40b: iload 19
        // 40d: ixor
        // 40e: irem
        // 40f: ifeq 414
        // 412: aconst_null
        // 413: athrow
        // 414: athrow
        // 415: goto 42b
        // 418: iload 20
        // 41a: ldc_w 164642058
        // 41d: ixor
        // 41e: iload 20
        // 420: ldc_w 164626810
        // 423: ixor
        // 424: iadd
        // 425: ifge 42a
        // 428: aconst_null
        // 429: athrow
        // 42a: athrow
        // 42b: bipush 1
        // 42c: goto 430
        // 42f: bipush 0
        // 430: istore 8
        // 432: iload 8
        // 434: iload 4
        // 436: ifne 461
        // 439: ifeq 57e
        // 43c: goto 440
        // 43f: athrow
        // 440: aload 7
        // 442: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getId ()Ljava/lang/String; 1
        // 447: aload 6
        // 449: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaab (Ljava/lang/String;Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;)Z
        // 44c: goto 461
        // 44f: iload 20
        // 451: ldc_w 164743841
        // 454: ixor
        // 455: iload 20
        // 457: iload 21
        // 459: ixor
        // 45a: ior
        // 45b: ifne 460
        // 45e: aconst_null
        // 45f: athrow
        // 460: athrow
        // 461: ifeq 57e
        // 464: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 467: dup
        // 468: ldc_w 1851385272
        // 46b: iload 20
        // 46d: ldc_w -537600063
        // 470: ixor
        // 471: iload 20
        // 473: ldc_w 165520631
        // 476: ixor
        // 477: iload 20
        // 479: ldc_w 164940626
        // 47c: ixor
        // 47d: iadd
        // 47e: ifge 483
        // 481: aconst_null
        // 482: athrow
        // 483: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 486: ldc2_w 9078325121685589967
        // 489: iload 20
        // 48b: ldc_w 164730766
        // 48e: ixor
        // 48f: iload 20
        // 491: ldc_w 164730766
        // 494: ixor
        // 495: iload 20
        // 497: iload 21
        // 499: ixor
        // 49a: iadd
        // 49b: imul
        // 49c: iload 20
        // 49e: iload 19
        // 4a0: ixor
        // 4a1: irem
        // 4a2: ifeq 4a7
        // 4a5: aconst_null
        // 4a6: athrow
        // 4a7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 4aa: ldc_w 1851385279
        // 4ad: iload 20
        // 4af: ldc_w 1936519433
        // 4b2: ixor
        // 4b3: iload 20
        // 4b5: ldc_w 164726995
        // 4b8: ixor
        // 4b9: iload 20
        // 4bb: iload 21
        // 4bd: ixor
        // 4be: ior
        // 4bf: ifne 4c4
        // 4c2: aconst_null
        // 4c3: athrow
        // 4c4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4c7: ldc2_w 755814855405110232
        // 4ca: iload 20
        // 4cc: ldc_w 164730495
        // 4cf: ixor
        // 4d0: iload 20
        // 4d2: ldc_w 164730495
        // 4d5: ixor
        // 4d6: iload 20
        // 4d8: iload 21
        // 4da: ixor
        // 4db: iadd
        // 4dc: imul
        // 4dd: iload 20
        // 4df: iload 19
        // 4e1: ixor
        // 4e2: irem
        // 4e3: ifeq 4e8
        // 4e6: aconst_null
        // 4e7: athrow
        // 4e8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 4eb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 4ee: ldc_w 1851385278
        // 4f1: iload 20
        // 4f3: ldc_w 1153996472
        // 4f6: ixor
        // 4f7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4fa: ldc2_w 1464089556437405584
        // 4fd: iload 20
        // 4ff: ldc_w 164742833
        // 502: ixor
        // 503: iload 20
        // 505: iload 21
        // 507: ixor
        // 508: ior
        // 509: ifne 50e
        // 50c: aconst_null
        // 50d: athrow
        // 50e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 511: ldc_w 1851385277
        // 514: iload 20
        // 516: ldc_w -1354898767
        // 519: ixor
        // 51a: iload 20
        // 51c: ldc_w 164730478
        // 51f: ixor
        // 520: iload 20
        // 522: ldc_w 164730478
        // 525: ixor
        // 526: iload 20
        // 528: iload 21
        // 52a: ixor
        // 52b: iadd
        // 52c: imul
        // 52d: iload 20
        // 52f: iload 19
        // 531: ixor
        // 532: irem
        // 533: ifeq 538
        // 536: aconst_null
        // 537: athrow
        // 538: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 53b: ldc2_w 1864611179741735312
        // 53e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 541: iload 20
        // 543: ldc_w 165032163
        // 546: ixor
        // 547: iload 20
        // 549: ldc_w 164762355
        // 54c: ixor
        // 54d: iadd
        // 54e: ifge 553
        // 551: aconst_null
        // 552: athrow
        // 553: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 556: iload 20
        // 558: ldc_w 164747478
        // 55b: ixor
        // 55c: iload 20
        // 55e: iload 21
        // 560: ixor
        // 561: ior
        // 562: ifne 567
        // 565: aconst_null
        // 566: athrow
        // 567: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 56a: athrow
        // 56b: athrow
        // 56c: iload 20
        // 56e: ldc_w 164746468
        // 571: ixor
        // 572: iload 20
        // 574: iload 21
        // 576: ixor
        // 577: ior
        // 578: ifne 57d
        // 57b: aconst_null
        // 57c: athrow
        // 57d: athrow
        // 57e: aload 0
        // 57f: invokevirtual q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ba ()Ljava/util/Map;
        // 582: astore 9
        // 584: iload 8
        // 586: iload 4
        // 588: ifne 676
        // 58b: ifeq 67c
        // 58e: goto 5a3
        // 591: iload 20
        // 593: ldc_w 164757251
        // 596: ixor
        // 597: iload 20
        // 599: iload 21
        // 59b: ixor
        // 59c: ior
        // 59d: ifne 5a2
        // 5a0: aconst_null
        // 5a1: athrow
        // 5a2: athrow
        // 5a3: aload 9
        // 5a5: ldc_w 1851385276
        // 5a8: iload 20
        // 5aa: ldc_w -452953282
        // 5ad: ixor
        // 5ae: iload 20
        // 5b0: ldc_w 164730162
        // 5b3: ixor
        // 5b4: iload 20
        // 5b6: ldc_w 165622115
        // 5b9: ixor
        // 5ba: iadd
        // 5bb: ifge 5c0
        // 5be: aconst_null
        // 5bf: athrow
        // 5c0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5c3: ldc2_w 605269207211686789
        // 5c6: iload 20
        // 5c8: ldc_w 164667479
        // 5cb: ixor
        // 5cc: iload 20
        // 5ce: ldc_w 164970714
        // 5d1: ixor
        // 5d2: iadd
        // 5d3: ifge 5d8
        // 5d6: aconst_null
        // 5d7: athrow
        // 5d8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 5db: ldc_w 1851385267
        // 5de: iload 20
        // 5e0: ldc_w 1129716412
        // 5e3: ixor
        // 5e4: iload 20
        // 5e6: ldc_w 164843507
        // 5e9: ixor
        // 5ea: iload 20
        // 5ec: ldc_w 164731250
        // 5ef: ixor
        // 5f0: iadd
        // 5f1: ifge 5f6
        // 5f4: aconst_null
        // 5f5: athrow
        // 5f6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5f9: ldc2_w 2854950209196346631
        // 5fc: iload 20
        // 5fe: ldc_w 164730813
        // 601: ixor
        // 602: iload 20
        // 604: ldc_w 164730813
        // 607: ixor
        // 608: iload 20
        // 60a: iload 21
        // 60c: ixor
        // 60d: iadd
        // 60e: imul
        // 60f: iload 20
        // 611: iload 19
        // 613: ixor
        // 614: irem
        // 615: ifeq 61a
        // 618: aconst_null
        // 619: athrow
        // 61a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 61d: iload 20
        // 61f: ldc_w 164730674
        // 622: ixor
        // 623: iload 20
        // 625: ldc_w 164730674
        // 628: ixor
        // 629: iload 20
        // 62b: iload 21
        // 62d: ixor
        // 62e: iadd
        // 62f: imul
        // 630: iload 20
        // 632: iload 19
        // 634: ixor
        // 635: irem
        // 636: ifeq 63b
        // 639: aconst_null
        // 63a: athrow
        // 63b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 63e: iload 20
        // 640: ldc_w 164746990
        // 643: ixor
        // 644: iload 20
        // 646: iload 21
        // 648: ixor
        // 649: ior
        // 64a: ifne 64f
        // 64d: aconst_null
        // 64e: athrow
        // 64f: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
        // 654: goto 676
        // 657: iload 20
        // 659: ldc_w 164730440
        // 65c: ixor
        // 65d: iload 20
        // 65f: ldc_w 164730440
        // 662: ixor
        // 663: iload 20
        // 665: iload 21
        // 667: ixor
        // 668: iadd
        // 669: imul
        // 66a: iload 20
        // 66c: iload 19
        // 66e: ixor
        // 66f: irem
        // 670: ifeq 675
        // 673: aconst_null
        // 674: athrow
        // 675: athrow
        // 676: ifeq 76b
        // 679: goto 723
        // 67c: aload 9
        // 67e: ldc_w 1851385266
        // 681: iload 20
        // 683: ldc_w -2122316781
        // 686: ixor
        // 687: iload 20
        // 689: ldc_w 164730877
        // 68c: ixor
        // 68d: iload 20
        // 68f: ldc_w 164730877
        // 692: ixor
        // 693: iload 20
        // 695: iload 21
        // 697: ixor
        // 698: iadd
        // 699: imul
        // 69a: iload 20
        // 69c: iload 19
        // 69e: ixor
        // 69f: irem
        // 6a0: ifeq 6a5
        // 6a3: aconst_null
        // 6a4: athrow
        // 6a5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 6a8: ldc2_w 605269207211686789
        // 6ab: iload 20
        // 6ad: ldc_w 164749495
        // 6b0: ixor
        // 6b1: iload 20
        // 6b3: ldc_w 164880378
        // 6b6: ixor
        // 6b7: iadd
        // 6b8: ifge 6bd
        // 6bb: aconst_null
        // 6bc: athrow
        // 6bd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 6c0: ldc_w 1851385265
        // 6c3: iload 20
        // 6c5: ldc_w 1149584571
        // 6c8: ixor
        // 6c9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 6cc: ldc2_w 2854950209196346631
        // 6cf: iload 20
        // 6d1: ldc_w 164730832
        // 6d4: ixor
        // 6d5: iload 20
        // 6d7: ldc_w 164730832
        // 6da: ixor
        // 6db: iload 20
        // 6dd: iload 21
        // 6df: ixor
        // 6e0: iadd
        // 6e1: imul
        // 6e2: iload 20
        // 6e4: iload 19
        // 6e6: ixor
        // 6e7: irem
        // 6e8: ifeq 6ed
        // 6eb: aconst_null
        // 6ec: athrow
        // 6ed: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 6f0: iload 20
        // 6f2: ldc_w 164667479
        // 6f5: ixor
        // 6f6: iload 20
        // 6f8: ldc_w 164665538
        // 6fb: ixor
        // 6fc: iadd
        // 6fd: ifge 702
        // 700: aconst_null
        // 701: athrow
        // 702: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 705: iload 20
        // 707: ldc_w 164891058
        // 70a: ixor
        // 70b: iload 20
        // 70d: ldc_w 165066935
        // 710: ixor
        // 711: iadd
        // 712: ifge 717
        // 715: aconst_null
        // 716: athrow
        // 717: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
        // 71c: aload 0
        // 71d: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.b Lnet/fabricmc/loader/impl/ModContainerImpl;
        // 720: if_acmpeq 76b
        // 723: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.baa ()Lq527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab;
        // 726: iload 20
        // 728: ldc_w 164740578
        // 72b: ixor
        // 72c: iload 20
        // 72e: ldc_w 164653335
        // 731: ixor
        // 732: iadd
        // 733: ifge 738
        // 736: aconst_null
        // 737: athrow
        // 738: athrow
        // 739: iload 20
        // 73b: ldc_w 164885091
        // 73e: ixor
        // 73f: iload 20
        // 741: ldc_w 164669815
        // 744: ixor
        // 745: iadd
        // 746: ifge 74b
        // 749: aconst_null
        // 74a: athrow
        // 74b: athrow
        // 74c: iload 20
        // 74e: ldc_w 164730682
        // 751: ixor
        // 752: iload 20
        // 754: ldc_w 164730682
        // 757: ixor
        // 758: iload 20
        // 75a: iload 21
        // 75c: ixor
        // 75d: iadd
        // 75e: imul
        // 75f: iload 20
        // 761: iload 19
        // 763: ixor
        // 764: irem
        // 765: ifeq 76a
        // 768: aconst_null
        // 769: athrow
        // 76a: athrow
        // 76b: iload 20
        // 76d: ldc_w 164735318
        // 770: ixor
        // 771: iload 20
        // 773: iload 21
        // 775: ixor
        // 776: ior
        // 777: ifne 77c
        // 77a: aconst_null
        // 77b: athrow
        // 77c: invokestatic net/fabricmc/loader/impl/launch/FabricLauncherBase.getLauncher ()Lnet/fabricmc/loader/impl/launch/FabricLauncher;
        // 77f: iload 20
        // 781: ldc_w 165157602
        // 784: ixor
        // 785: iload 20
        // 787: ldc_w 165298450
        // 78a: ixor
        // 78b: iadd
        // 78c: ifge 791
        // 78f: aconst_null
        // 790: athrow
        // 791: invokeinterface net/fabricmc/loader/impl/launch/FabricLauncher.getTargetClassLoader ()Ljava/lang/ClassLoader; 1
        // 796: astore 10
        // 798: aload 6
        // 79a: iload 20
        // 79c: ldc_w 164883610
        // 79f: ixor
        // 7a0: iload 20
        // 7a2: ldc_w 165277410
        // 7a5: ixor
        // 7a6: iadd
        // 7a7: ifge 7ac
        // 7aa: aconst_null
        // 7ab: athrow
        // 7ac: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getEntrypointKeys ()Ljava/util/Collection; 1
        // 7b1: iload 20
        // 7b3: ldc_w 164730723
        // 7b6: ixor
        // 7b7: iload 20
        // 7b9: ldc_w 164730723
        // 7bc: ixor
        // 7bd: iload 20
        // 7bf: iload 21
        // 7c1: ixor
        // 7c2: iadd
        // 7c3: imul
        // 7c4: iload 20
        // 7c6: iload 19
        // 7c8: ixor
        // 7c9: irem
        // 7ca: ifeq 7cf
        // 7cd: aconst_null
        // 7ce: athrow
        // 7cf: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
        // 7d4: astore 11
        // 7d6: aload 11
        // 7d8: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 7dd: ifeq c24
        // 7e0: aload 11
        // 7e2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 7e7: checkcast java/lang/String
        // 7ea: astore 12
        // 7ec: iload 4
        // 7ee: ifne c71
        // 7f1: aload 6
        // 7f3: aload 12
        // 7f5: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getEntrypoints (Ljava/lang/String;)Ljava/util/List; 2
        // 7fa: iload 20
        // 7fc: ldc_w 164730466
        // 7ff: ixor
        // 800: iload 20
        // 802: ldc_w 164730466
        // 805: ixor
        // 806: iload 20
        // 808: iload 21
        // 80a: ixor
        // 80b: iadd
        // 80c: imul
        // 80d: iload 20
        // 80f: iload 19
        // 811: ixor
        // 812: irem
        // 813: ifeq 818
        // 816: aconst_null
        // 817: athrow
        // 818: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
        // 81d: astore 13
        // 81f: aload 13
        // 821: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 826: ifeq c1f
        // 829: aload 13
        // 82b: iload 2
        // 82c: ifne 7d8
        // 82f: iload 20
        // 831: ldc_w 164731250
        // 834: ixor
        // 835: iload 20
        // 837: ldc_w 164879075
        // 83a: ixor
        // 83b: iadd
        // 83c: ifge 841
        // 83f: aconst_null
        // 840: athrow
        // 841: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 846: checkcast net/fabricmc/loader/impl/metadata/EntrypointMetadata
        // 849: astore 14
        // 84b: iload 4
        // 84d: ifne 7d6
        // 850: aload 14
        // 852: iload 20
        // 854: ldc_w 164730466
        // 857: ixor
        // 858: iload 20
        // 85a: ldc_w 164730466
        // 85d: ixor
        // 85e: iload 20
        // 860: iload 21
        // 862: ixor
        // 863: iadd
        // 864: imul
        // 865: iload 20
        // 867: iload 19
        // 869: ixor
        // 86a: irem
        // 86b: ifeq 870
        // 86e: aconst_null
        // 86f: athrow
        // 870: invokeinterface net/fabricmc/loader/impl/metadata/EntrypointMetadata.getValue ()Ljava/lang/String; 1
        // 875: astore 15
        // 877: aload 15
        // 879: iload 4
        // 87b: iload 2
        // 87c: ifne 8d4
        // 87f: ifne 9cf
        // 882: goto 886
        // 885: athrow
        // 886: ldc_w 1851385264
        // 889: iload 20
        // 88b: ldc_w 1201422846
        // 88e: ixor
        // 88f: iload 20
        // 891: ldc_w 164730557
        // 894: ixor
        // 895: iload 20
        // 897: ldc_w 164730557
        // 89a: ixor
        // 89b: iload 20
        // 89d: iload 21
        // 89f: ixor
        // 8a0: iadd
        // 8a1: imul
        // 8a2: iload 20
        // 8a4: iload 19
        // 8a6: ixor
        // 8a7: irem
        // 8a8: ifeq 8ad
        // 8ab: aconst_null
        // 8ac: athrow
        // 8ad: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 8b0: ldc2_w 2604406015886397592
        // 8b3: iload 20
        // 8b5: ldc_w 164730495
        // 8b8: ixor
        // 8b9: iload 20
        // 8bb: ldc_w 164730495
        // 8be: ixor
        // 8bf: iload 20
        // 8c1: iload 21
        // 8c3: ixor
        // 8c4: iadd
        // 8c5: imul
        // 8c6: iload 20
        // 8c8: iload 19
        // 8ca: ixor
        // 8cb: irem
        // 8cc: ifeq 8d1
        // 8cf: aconst_null
        // 8d0: athrow
        // 8d1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 8d4: ldc_w 1851385271
        // 8d7: iload 20
        // 8d9: ldc_w -412206823
        // 8dc: ixor
        // 8dd: iload 20
        // 8df: ldc_w 164730458
        // 8e2: ixor
        // 8e3: iload 20
        // 8e5: ldc_w 164730458
        // 8e8: ixor
        // 8e9: iload 20
        // 8eb: iload 21
        // 8ed: ixor
        // 8ee: iadd
        // 8ef: imul
        // 8f0: iload 20
        // 8f2: iload 19
        // 8f4: ixor
        // 8f5: irem
        // 8f6: ifeq 8fb
        // 8f9: aconst_null
        // 8fa: athrow
        // 8fb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 8fe: ldc2_w 8720335801601561000
        // 901: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 904: iload 20
        // 906: ldc_w 164755260
        // 909: ixor
        // 90a: iload 20
        // 90c: iload 21
        // 90e: ixor
        // 90f: ior
        // 910: ifne 915
        // 913: aconst_null
        // 914: athrow
        // 915: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 918: iload 20
        // 91a: ldc_w 165138410
        // 91d: ixor
        // 91e: iload 20
        // 920: ldc_w 164705079
        // 923: ixor
        // 924: iadd
        // 925: ifge 92a
        // 928: aconst_null
        // 929: athrow
        // 92a: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
        // 92d: ifeq 9d2
        // 930: goto 952
        // 933: iload 20
        // 935: ldc_w 164730816
        // 938: ixor
        // 939: iload 20
        // 93b: ldc_w 164730816
        // 93e: ixor
        // 93f: iload 20
        // 941: iload 21
        // 943: ixor
        // 944: iadd
        // 945: imul
        // 946: iload 20
        // 948: iload 19
        // 94a: ixor
        // 94b: irem
        // 94c: ifeq 951
        // 94f: aconst_null
        // 950: athrow
        // 951: athrow
        // 952: aload 15
        // 954: bipush 0
        // 955: aload 15
        // 957: ldc_w 1851385270
        // 95a: iload 20
        // 95c: ldc_w -407781697
        // 95f: ixor
        // 960: iload 20
        // 962: ldc_w 164934883
        // 965: ixor
        // 966: iload 20
        // 968: ldc_w 164857106
        // 96b: ixor
        // 96c: iadd
        // 96d: ifge 972
        // 970: aconst_null
        // 971: athrow
        // 972: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 975: ldc2_w 4140366647493173796
        // 978: iload 20
        // 97a: ldc_w 165519027
        // 97d: ixor
        // 97e: iload 20
        // 980: ldc_w 164976311
        // 983: ixor
        // 984: iadd
        // 985: ifge 98a
        // 988: aconst_null
        // 989: athrow
        // 98a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 98d: ldc_w 1851385269
        // 990: iload 20
        // 992: ldc_w 1903486559
        // 995: ixor
        // 996: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 999: ldc2_w 9077385877079574436
        // 99c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 99f: iload 20
        // 9a1: ldc_w 164944183
        // 9a4: ixor
        // 9a5: iload 20
        // 9a7: ldc_w 164726386
        // 9aa: ixor
        // 9ab: iadd
        // 9ac: ifge 9b1
        // 9af: aconst_null
        // 9b0: athrow
        // 9b1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 9b4: invokevirtual java/lang/String.indexOf (Ljava/lang/String;)I
        // 9b7: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 9ba: goto 9cf
        // 9bd: iload 20
        // 9bf: ldc_w 164724925
        // 9c2: ixor
        // 9c3: iload 20
        // 9c5: iload 21
        // 9c7: ixor
        // 9c8: ior
        // 9c9: ifne 9ce
        // 9cc: aconst_null
        // 9cd: athrow
        // 9ce: athrow
        // 9cf: goto 9d4
        // 9d2: aload 15
        // 9d4: astore 16
        // 9d6: aload 10
        // 9d8: aload 16
        // 9da: ldc_w 1851385268
        // 9dd: iload 20
        // 9df: ldc_w 1512055132
        // 9e2: ixor
        // 9e3: iload 20
        // 9e5: ldc_w 164730804
        // 9e8: ixor
        // 9e9: iload 20
        // 9eb: ldc_w 164730804
        // 9ee: ixor
        // 9ef: iload 20
        // 9f1: iload 21
        // 9f3: ixor
        // 9f4: iadd
        // 9f5: imul
        // 9f6: iload 20
        // 9f8: iload 19
        // 9fa: ixor
        // 9fb: irem
        // 9fc: ifeq a01
        // 9ff: aconst_null
        // a00: athrow
        // a01: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a04: ldc2_w 7479363999060851725
        // a07: iload 20
        // a09: ldc_w 164750948
        // a0c: ixor
        // a0d: iload 20
        // a0f: iload 21
        // a11: ixor
        // a12: ior
        // a13: ifne a18
        // a16: aconst_null
        // a17: athrow
        // a18: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // a1b: ldc_w 1851385259
        // a1e: iload 20
        // a20: ldc_w -1687339348
        // a23: ixor
        // a24: iload 20
        // a26: ldc_w 164663546
        // a29: ixor
        // a2a: iload 20
        // a2c: ldc_w 164704658
        // a2f: ixor
        // a30: iadd
        // a31: ifge a36
        // a34: aconst_null
        // a35: athrow
        // a36: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a39: ldc2_w 1308913574731959015
        // a3c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // a3f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaa (IJ)I
        // a42: ldc_w 1851385258
        // a45: iload 20
        // a47: ldc_w 2071792838
        // a4a: ixor
        // a4b: iload 20
        // a4d: ldc_w 164678679
        // a50: ixor
        // a51: iload 20
        // a53: ldc_w 164684298
        // a56: ixor
        // a57: iadd
        // a58: ifge a5d
        // a5b: aconst_null
        // a5c: athrow
        // a5d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a60: ldc2_w 4105156294478630870
        // a63: iload 20
        // a65: ldc_w 165235415
        // a68: ixor
        // a69: iload 20
        // a6b: ldc_w 164732727
        // a6e: ixor
        // a6f: iadd
        // a70: ifge a75
        // a73: aconst_null
        // a74: athrow
        // a75: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // a78: ldc_w 1851385257
        // a7b: iload 20
        // a7d: ldc_w 1006968862
        // a80: ixor
        // a81: iload 20
        // a83: ldc_w 164730380
        // a86: ixor
        // a87: iload 20
        // a89: ldc_w 164730380
        // a8c: ixor
        // a8d: iload 20
        // a8f: iload 21
        // a91: ixor
        // a92: iadd
        // a93: imul
        // a94: iload 20
        // a96: iload 19
        // a98: ixor
        // a99: irem
        // a9a: ifeq a9f
        // a9d: aconst_null
        // a9e: athrow
        // a9f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // aa2: ldc2_w 7551589304781575431
        // aa5: iload 20
        // aa7: ldc_w 164730784
        // aaa: ixor
        // aab: iload 20
        // aad: ldc_w 164730784
        // ab0: ixor
        // ab1: iload 20
        // ab3: iload 21
        // ab5: ixor
        // ab6: iadd
        // ab7: imul
        // ab8: iload 20
        // aba: iload 19
        // abc: ixor
        // abd: irem
        // abe: ifeq ac3
        // ac1: aconst_null
        // ac2: athrow
        // ac3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // ac6: iload 20
        // ac8: ldc_w 164753448
        // acb: ixor
        // acc: iload 20
        // ace: iload 21
        // ad0: ixor
        // ad1: ior
        // ad2: ifne ad7
        // ad5: aconst_null
        // ad6: athrow
        // ad7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaa (IJ)I
        // ada: iload 20
        // adc: ldc_w 164650338
        // adf: ixor
        // ae0: iload 20
        // ae2: ldc_w 165064691
        // ae5: ixor
        // ae6: iadd
        // ae7: ifge aec
        // aea: aconst_null
        // aeb: athrow
        // aec: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
        // aef: ldc_w 1851385256
        // af2: iload 20
        // af4: ldc_w 1941870293
        // af7: ixor
        // af8: iload 20
        // afa: ldc_w 164730563
        // afd: ixor
        // afe: iload 20
        // b00: ldc_w 164730563
        // b03: ixor
        // b04: iload 20
        // b06: iload 21
        // b08: ixor
        // b09: iadd
        // b0a: imul
        // b0b: iload 20
        // b0d: iload 19
        // b0f: ixor
        // b10: irem
        // b11: ifeq b16
        // b14: aconst_null
        // b15: athrow
        // b16: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b19: ldc2_w 5037039113736753097
        // b1c: iload 20
        // b1e: ldc_w 164725300
        // b21: ixor
        // b22: iload 20
        // b24: iload 21
        // b26: ixor
        // b27: ior
        // b28: ifne b2d
        // b2b: aconst_null
        // b2c: athrow
        // b2d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // b30: ldc_w 1851385263
        // b33: iload 20
        // b35: ldc_w 2065669628
        // b38: ixor
        // b39: iload 20
        // b3b: ldc_w 164735936
        // b3e: ixor
        // b3f: iload 20
        // b41: iload 21
        // b43: ixor
        // b44: ior
        // b45: ifne b4a
        // b48: aconst_null
        // b49: athrow
        // b4a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b4d: ldc2_w 143592537371830348
        // b50: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // b53: iload 20
        // b55: ldc_w 164730474
        // b58: ixor
        // b59: iload 20
        // b5b: ldc_w 164730474
        // b5e: ixor
        // b5f: iload 20
        // b61: iload 21
        // b63: ixor
        // b64: iadd
        // b65: imul
        // b66: iload 20
        // b68: iload 19
        // b6a: ixor
        // b6b: irem
        // b6c: ifeq b71
        // b6f: aconst_null
        // b70: athrow
        // b71: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // b74: astore 18
        // b76: astore 17
        // b78: new java/lang/StringBuilder
        // b7b: dup
        // b7c: iload 20
        // b7e: ldc_w 164730442
        // b81: ixor
        // b82: iload 20
        // b84: ldc_w 164730442
        // b87: ixor
        // b88: iload 20
        // b8a: iload 21
        // b8c: ixor
        // b8d: iadd
        // b8e: imul
        // b8f: iload 20
        // b91: iload 19
        // b93: ixor
        // b94: irem
        // b95: ifeq b9a
        // b98: aconst_null
        // b99: athrow
        // b9a: invokespecial java/lang/StringBuilder.<init> ()V
        // b9d: aload 17
        // b9f: iload 20
        // ba1: ldc_w 164744249
        // ba4: ixor
        // ba5: iload 20
        // ba7: iload 21
        // ba9: ixor
        // baa: ior
        // bab: ifne bb0
        // bae: aconst_null
        // baf: athrow
        // bb0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // bb3: aload 18
        // bb5: iload 20
        // bb7: ldc_w 164730559
        // bba: ixor
        // bbb: iload 20
        // bbd: ldc_w 164730559
        // bc0: ixor
        // bc1: iload 20
        // bc3: iload 21
        // bc5: ixor
        // bc6: iadd
        // bc7: imul
        // bc8: iload 20
        // bca: iload 19
        // bcc: ixor
        // bcd: irem
        // bce: ifeq bd3
        // bd1: aconst_null
        // bd2: athrow
        // bd3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // bd6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // bd9: iload 20
        // bdb: ldc_w 164725655
        // bde: ixor
        // bdf: iload 20
        // be1: ldc_w 165592106
        // be4: ixor
        // be5: iadd
        // be6: ifge beb
        // be9: aconst_null
        // bea: athrow
        // beb: invokevirtual java/lang/ClassLoader.getResource (Ljava/lang/String;)Ljava/net/URL;
        // bee: ifnull c09
        // bf1: iload 20
        // bf3: ldc_w 165659938
        // bf6: ixor
        // bf7: iload 20
        // bf9: ldc_w 164972554
        // bfc: ixor
        // bfd: iadd
        // bfe: ifge c03
        // c01: aconst_null
        // c02: athrow
        // c03: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.baa ()Lq527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab;
        // c06: athrow
        // c07: athrow
        // c08: athrow
        // c09: iload 4
        // c0b: ifeq 81f
        // c0e: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00baa.ba I
        // c11: istore 5
        // c13: iload 2
        // c14: ifne 84b
        // c17: iinc 5 1
        // c1a: iload 5
        // c1c: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00baa.ba I
        // c1f: iload 4
        // c21: ifeq 7d6
        // c24: iload 2
        // c25: ifne c71
        // c28: iload 8
        // c2a: ifeq c71
        // c2d: goto c43
        // c30: iload 20
        // c32: ldc_w 164975186
        // c35: ixor
        // c36: iload 20
        // c38: ldc_w 164691346
        // c3b: ixor
        // c3c: iadd
        // c3d: ifge c42
        // c40: aconst_null
        // c41: athrow
        // c42: athrow
        // c43: aload 6
        // c45: aload 7
        // c47: iload 20
        // c49: ldc_w 164731209
        // c4c: ixor
        // c4d: iload 20
        // c4f: iload 21
        // c51: ixor
        // c52: ior
        // c53: ifne c58
        // c56: aconst_null
        // c57: athrow
        // c58: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00ab.aa (Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;)Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;
        // c5b: goto c73
        // c5e: athrow
        // c5f: iload 20
        // c61: ldc_w 164749648
        // c64: ixor
        // c65: iload 20
        // c67: iload 21
        // c69: ixor
        // c6a: ior
        // c6b: ifne c70
        // c6e: aconst_null
        // c6f: athrow
        // c70: athrow
        // c71: aload 6
        // c73: astore 11
        // c75: aload 0
        // c76: aload 6
        // c78: aload 11
        // c7a: iload 20
        // c7c: ldc_w 164754680
        // c7f: ixor
        // c80: iload 20
        // c82: iload 21
        // c84: ixor
        // c85: ior
        // c86: ifne c8b
        // c89: aconst_null
        // c8a: athrow
        // c8b: invokevirtual q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bba (Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;)V
        // c8e: aload 0
        // c8f: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bb Lnet/fabricmc/loader/impl/FabricLoaderImpl;
        // c92: invokevirtual net/fabricmc/loader/impl/FabricLoaderImpl.getModsInternal ()Ljava/util/List;
        // c95: astore 12
        // c97: bipush -1
        // c98: istore 13
        // c9a: bipush 0
        // c9b: istore 14
        // c9d: iload 14
        // c9f: aload 12
        // ca1: iload 20
        // ca3: ldc_w 164746086
        // ca6: ixor
        // ca7: iload 20
        // ca9: iload 21
        // cab: ixor
        // cac: ior
        // cad: ifne cb2
        // cb0: aconst_null
        // cb1: athrow
        // cb2: invokeinterface java/util/List.size ()I 1
        // cb7: if_icmpge cf5
        // cba: iload 4
        // cbc: ifne e0f
        // cbf: aload 12
        // cc1: iload 14
        // cc3: iload 20
        // cc5: ldc_w 164810186
        // cc8: ixor
        // cc9: iload 20
        // ccb: ldc_w 164966579
        // cce: ixor
        // ccf: iadd
        // cd0: ifge cd5
        // cd3: aconst_null
        // cd4: athrow
        // cd5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
        // cda: aload 0
        // cdb: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.b Lnet/fabricmc/loader/impl/ModContainerImpl;
        // cde: if_acmpne ced
        // ce1: goto ce5
        // ce4: athrow
        // ce5: goto ce9
        // ce8: athrow
        // ce9: iload 14
        // ceb: istore 13
        // ced: iinc 14 1
        // cf0: iload 4
        // cf2: ifeq c9d
        // cf5: iload 2
        // cf6: ifne e0f
        // cf9: iload 13
        // cfb: ifge e0f
        // cfe: goto d13
        // d01: iload 20
        // d03: ldc_w 164735975
        // d06: ixor
        // d07: iload 20
        // d09: iload 21
        // d0b: ixor
        // d0c: ior
        // d0d: ifne d12
        // d10: aconst_null
        // d11: athrow
        // d12: athrow
        // d13: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // d16: dup
        // d17: ldc_w 1851385262
        // d1a: iload 20
        // d1c: ldc_w -1348166564
        // d1f: ixor
        // d20: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // d23: ldc2_w 3843367006097633925
        // d26: iload 20
        // d28: ldc_w 164747011
        // d2b: ixor
        // d2c: iload 20
        // d2e: iload 21
        // d30: ixor
        // d31: ior
        // d32: ifne d37
        // d35: aconst_null
        // d36: athrow
        // d37: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // d3a: ldc_w 1851385261
        // d3d: iload 20
        // d3f: ldc_w -1122923326
        // d42: ixor
        // d43: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // d46: ldc2_w 3060765742131081404
        // d49: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // d4c: iload 20
        // d4e: ldc_w 164730640
        // d51: ixor
        // d52: iload 20
        // d54: ldc_w 164730640
        // d57: ixor
        // d58: iload 20
        // d5a: iload 21
        // d5c: ixor
        // d5d: iadd
        // d5e: imul
        // d5f: iload 20
        // d61: iload 19
        // d63: ixor
        // d64: irem
        // d65: ifeq d6a
        // d68: aconst_null
        // d69: athrow
        // d6a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // d6d: ldc_w 1851385260
        // d70: iload 20
        // d72: ldc_w 1759191193
        // d75: ixor
        // d76: iload 20
        // d78: ldc_w 164730792
        // d7b: ixor
        // d7c: iload 20
        // d7e: ldc_w 164730792
        // d81: ixor
        // d82: iload 20
        // d84: iload 21
        // d86: ixor
        // d87: iadd
        // d88: imul
        // d89: iload 20
        // d8b: iload 19
        // d8d: ixor
        // d8e: irem
        // d8f: ifeq d94
        // d92: aconst_null
        // d93: athrow
        // d94: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // d97: ldc2_w 7284233893011140553
        // d9a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // d9d: ldc_w 1851385251
        // da0: iload 20
        // da2: ldc_w -2030612662
        // da5: ixor
        // da6: iload 20
        // da8: ldc_w 164754415
        // dab: ixor
        // dac: iload 20
        // dae: iload 21
        // db0: ixor
        // db1: ior
        // db2: ifne db7
        // db5: aconst_null
        // db6: athrow
        // db7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // dba: ldc2_w 4403856134584174026
        // dbd: iload 20
        // dbf: ldc_w 164737043
        // dc2: ixor
        // dc3: iload 20
        // dc5: iload 21
        // dc7: ixor
        // dc8: ior
        // dc9: ifne dce
        // dcc: aconst_null
        // dcd: athrow
        // dce: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // dd1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // dd4: iload 20
        // dd6: ldc_w 165656803
        // dd9: ixor
        // dda: iload 20
        // ddc: ldc_w 164878067
        // ddf: ixor
        // de0: iadd
        // de1: ifge de6
        // de4: aconst_null
        // de5: athrow
        // de6: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // de9: iload 20
        // deb: ldc_w 164743189
        // dee: ixor
        // def: iload 20
        // df1: iload 21
        // df3: ixor
        // df4: ior
        // df5: ifne dfa
        // df8: aconst_null
        // df9: athrow
        // dfa: athrow
        // dfb: athrow
        // dfc: iload 20
        // dfe: ldc_w 164705079
        // e01: ixor
        // e02: iload 20
        // e04: ldc_w 164923123
        // e07: ixor
        // e08: iadd
        // e09: ifge e0e
        // e0c: aconst_null
        // e0d: athrow
        // e0e: athrow
        // e0f: aload 0
        // e10: iload 8
        // e12: ifeq e52
        // e15: aload 1
        // e16: aload 0
        // e17: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aba Ljava/nio/file/Path;
        // e1a: iload 20
        // e1c: ldc_w 164746995
        // e1f: ixor
        // e20: iload 20
        // e22: ldc_w 165075043
        // e25: ixor
        // e26: iadd
        // e27: ifge e2c
        // e2a: aconst_null
        // e2b: athrow
        // e2c: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
        // e2f: goto e74
        // e32: iload 20
        // e34: ldc_w 164730407
        // e37: ixor
        // e38: iload 20
        // e3a: ldc_w 164730407
        // e3d: ixor
        // e3e: iload 20
        // e40: iload 21
        // e42: ixor
        // e43: iadd
        // e44: imul
        // e45: iload 20
        // e47: iload 19
        // e49: ixor
        // e4a: irem
        // e4b: ifeq e50
        // e4e: aconst_null
        // e4f: athrow
        // e50: athrow
        // e51: athrow
        // e52: aload 1
        // e53: iload 20
        // e55: ldc_w 164730734
        // e58: ixor
        // e59: iload 20
        // e5b: ldc_w 164730734
        // e5e: ixor
        // e5f: iload 20
        // e61: iload 21
        // e63: ixor
        // e64: iadd
        // e65: imul
        // e66: iload 20
        // e68: iload 19
        // e6a: ixor
        // e6b: irem
        // e6c: ifeq e71
        // e6f: aconst_null
        // e70: athrow
        // e71: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
        // e74: aload 11
        // e76: iload 8
        // e78: ifeq e97
        // e7b: aload 7
        // e7d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bab (Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;)Ljava/util/Set;
        // e80: goto eac
        // e83: athrow
        // e84: iload 20
        // e86: ldc_w 164634103
        // e89: ixor
        // e8a: iload 20
        // e8c: ldc_w 165096627
        // e8f: ixor
        // e90: iadd
        // e91: ifge e96
        // e94: aconst_null
        // e95: athrow
        // e96: athrow
        // e97: iload 20
        // e99: ldc_w 165391066
        // e9c: ixor
        // e9d: iload 20
        // e9f: ldc_w 164853210
        // ea2: ixor
        // ea3: iadd
        // ea4: ifge ea9
        // ea7: aconst_null
        // ea8: athrow
        // ea9: invokestatic java/util/Set.of ()Ljava/util/Set;
        // eac: iload 20
        // eae: ldc_w 164730783
        // eb1: ixor
        // eb2: iload 20
        // eb4: ldc_w 164730783
        // eb7: ixor
        // eb8: iload 20
        // eba: iload 21
        // ebc: ixor
        // ebd: iadd
        // ebe: imul
        // ebf: iload 20
        // ec1: iload 19
        // ec3: ixor
        // ec4: irem
        // ec5: ifeq eca
        // ec8: aconst_null
        // ec9: athrow
        // eca: invokevirtual q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.a (Ljava/util/List;Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;Ljava/util/Set;)Lnet/fabricmc/loader/impl/ModContainerImpl;
        // ecd: astore 14
        // ecf: invokestatic net/fabricmc/loader/impl/launch/FabricLauncherBase.getLauncher ()Lnet/fabricmc/loader/impl/launch/FabricLauncher;
        // ed2: aload 1
        // ed3: bipush 0
        // ed4: anewarray 43
        // ed7: invokeinterface net/fabricmc/loader/impl/launch/FabricLauncher.addToClassPath (Ljava/nio/file/Path;[Ljava/lang/String;)V 3
        // edc: aload 12
        // ede: iload 13
        // ee0: aload 14
        // ee2: iload 20
        // ee4: ldc_w 164730231
        // ee7: ixor
        // ee8: iload 20
        // eea: ldc_w 164743155
        // eed: ixor
        // eee: iadd
        // eef: ifge ef4
        // ef2: aconst_null
        // ef3: athrow
        // ef4: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
        // ef9: pop
        // efa: aload 9
        // efc: aload 0
        // efd: aload 14
        // eff: invokedynamic apply (Lq527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab;Lnet/fabricmc/loader/impl/ModContainerImpl;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aab (Lnet/fabricmc/loader/impl/ModContainerImpl;Ljava/lang/String;Lnet/fabricmc/loader/impl/ModContainerImpl;)Lnet/fabricmc/loader/impl/ModContainerImpl;, (Ljava/lang/String;Lnet/fabricmc/loader/impl/ModContainerImpl;)Lnet/fabricmc/loader/impl/ModContainerImpl; ]
        // f04: iload 20
        // f06: ldc_w 165040535
        // f09: ixor
        // f0a: iload 20
        // f0c: ldc_w 165120962
        // f0f: ixor
        // f10: iadd
        // f11: ifge f16
        // f14: aconst_null
        // f15: athrow
        // f16: invokeinterface java/util/Map.replaceAll (Ljava/util/function/BiFunction;)V 2
        // f1b: iload 2
        // f1c: ifeq f2a
        // f1f: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00baa.b I
        // f22: istore 3
        // f23: iinc 3 1
        // f26: iload 3
        // f27: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00baa.b I
        // f2a: iload 20
        // f2c: ldc_w 164730848
        // f2f: ixor
        // f30: iload 20
        // f32: ldc_w 164730848
        // f35: ixor
        // f36: iload 20
        // f38: iload 21
        // f3a: ixor
        // f3b: iadd
        // f3c: imul
        // f3d: iload 20
        // f3f: iload 19
        // f41: ixor
        // f42: irem
        // f43: ifeq f48
        // f46: aconst_null
        // f47: athrow
        // f48: return
    }

    private static int aabb(int var0, int var1) {
        int var2 = bba[var0 ^ 1851385339] ^ var1 ^ var0;
        var2 -= 38866;
        var2 += 61061;
        var2 -= 25685;
        var2 += 41449;
        var2 -= 35249;
        return var2 + 26416;
    }

    private LoaderModMetadata b(Path param1) throws q9c1016a7aaf841d094528452b411cf00bab {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 000: ldc_w 738764347
        // 003: istore 11
        // 005: ldc_w 738764345
        // 008: istore 10
        // 00a: ldc_w 738764344
        // 00d: istore 9
        // 00f: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.a I
        // 012: istore 2
        // 013: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 016: istore 3
        // 017: new java/util/zip/ZipFile
        // 01a: dup
        // 01b: aload 1
        // 01c: iload 10
        // 01e: ldc_w 738764332
        // 021: ixor
        // 022: iload 10
        // 024: ldc_w 738764332
        // 027: ixor
        // 028: iload 10
        // 02a: iload 9
        // 02c: ixor
        // 02d: iadd
        // 02e: imul
        // 02f: iload 10
        // 031: iload 11
        // 033: ixor
        // 034: irem
        // 035: ifeq 03a
        // 038: aconst_null
        // 039: athrow
        // 03a: invokeinterface java/nio/file/Path.toFile ()Ljava/io/File; 1
        // 03f: invokespecial java/util/zip/ZipFile.<init> (Ljava/io/File;)V
        // 042: astore 4
        // 044: aload 4
        // 046: ldc_w 1851385250
        // 049: iload 10
        // 04b: ldc_w -852232481
        // 04e: ixor
        // 04f: iload 10
        // 051: ldc_w 738778960
        // 054: ixor
        // 055: iload 10
        // 057: iload 9
        // 059: ixor
        // 05a: ior
        // 05b: ifne 060
        // 05e: aconst_null
        // 05f: athrow
        // 060: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 063: ldc2_w 3970965990439771255
        // 066: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 069: ldc_w 1851385249
        // 06c: iload 10
        // 06e: ldc_w 347888194
        // 071: ixor
        // 072: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 075: ldc2_w 5336912144760123741
        // 078: iload 10
        // 07a: ldc_w 738766075
        // 07d: ixor
        // 07e: iload 10
        // 080: iload 9
        // 082: ixor
        // 083: ior
        // 084: ifne 089
        // 087: aconst_null
        // 088: athrow
        // 089: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 08c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 08f: iload 10
        // 091: ldc_w 738758701
        // 094: ixor
        // 095: iload 10
        // 097: iload 9
        // 099: ixor
        // 09a: ior
        // 09b: ifne 0a0
        // 09e: aconst_null
        // 09f: athrow
        // 0a0: invokevirtual java/util/zip/ZipFile.getEntry (Ljava/lang/String;)Ljava/util/zip/ZipEntry;
        // 0a3: astore 5
        // 0a5: aload 5
        // 0a7: iload 3
        // 0a8: ifne 0b4
        // 0ab: ifnull 0be
        // 0ae: goto 0b2
        // 0b1: athrow
        // 0b2: aload 5
        // 0b4: invokevirtual java/util/zip/ZipEntry.getSize ()J
        // 0b7: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ba J
        // 0ba: lcmp
        // 0bb: ifle 1c5
        // 0be: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 0c1: dup
        // 0c2: ldc_w 1851385248
        // 0c5: iload 10
        // 0c7: ldc_w 210317266
        // 0ca: ixor
        // 0cb: iload 10
        // 0cd: ldc_w 738771517
        // 0d0: ixor
        // 0d1: iload 10
        // 0d3: iload 9
        // 0d5: ixor
        // 0d6: ior
        // 0d7: ifne 0dc
        // 0da: aconst_null
        // 0db: athrow
        // 0dc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0df: ldc2_w 5447799042040743564
        // 0e2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0e5: ldc_w 1851385255
        // 0e8: iload 10
        // 0ea: ldc_w -1283363019
        // 0ed: ixor
        // 0ee: iload 10
        // 0f0: ldc_w 738754831
        // 0f3: ixor
        // 0f4: iload 10
        // 0f6: iload 9
        // 0f8: ixor
        // 0f9: ior
        // 0fa: ifne 0ff
        // 0fd: aconst_null
        // 0fe: athrow
        // 0ff: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 102: ldc2_w 8938675819870428349
        // 105: iload 10
        // 107: ldc_w 738760168
        // 10a: ixor
        // 10b: iload 10
        // 10d: iload 9
        // 10f: ixor
        // 110: ior
        // 111: ifne 116
        // 114: aconst_null
        // 115: athrow
        // 116: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 119: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 11c: ldc_w 1851385254
        // 11f: iload 10
        // 121: ldc_w -1637990516
        // 124: ixor
        // 125: iload 10
        // 127: ldc_w 738766187
        // 12a: ixor
        // 12b: iload 10
        // 12d: iload 9
        // 12f: ixor
        // 130: ior
        // 131: ifne 136
        // 134: aconst_null
        // 135: athrow
        // 136: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 139: ldc2_w 1182580171912763703
        // 13c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 13f: ldc_w 1851385253
        // 142: iload 10
        // 144: ldc_w -393116005
        // 147: ixor
        // 148: iload 10
        // 14a: ldc_w 738764554
        // 14d: ixor
        // 14e: iload 10
        // 150: ldc_w 738764554
        // 153: ixor
        // 154: iload 10
        // 156: iload 9
        // 158: ixor
        // 159: iadd
        // 15a: imul
        // 15b: iload 10
        // 15d: iload 11
        // 15f: ixor
        // 160: irem
        // 161: ifeq 166
        // 164: aconst_null
        // 165: athrow
        // 166: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 169: ldc2_w 3776657562020925012
        // 16c: iload 10
        // 16e: ldc_w 738764643
        // 171: ixor
        // 172: iload 10
        // 174: ldc_w 738764643
        // 177: ixor
        // 178: iload 10
        // 17a: iload 9
        // 17c: ixor
        // 17d: iadd
        // 17e: imul
        // 17f: iload 10
        // 181: iload 11
        // 183: ixor
        // 184: irem
        // 185: ifeq 18a
        // 188: aconst_null
        // 189: athrow
        // 18a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 18d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 190: iload 10
        // 192: ldc_w 738766016
        // 195: ixor
        // 196: iload 10
        // 198: ldc_w 738882456
        // 19b: ixor
        // 19c: iadd
        // 19d: ifge 1a2
        // 1a0: aconst_null
        // 1a1: athrow
        // 1a2: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;)V
        // 1a5: athrow
        // 1a6: iload 10
        // 1a8: ldc_w 738764781
        // 1ab: ixor
        // 1ac: iload 10
        // 1ae: ldc_w 738764781
        // 1b1: ixor
        // 1b2: iload 10
        // 1b4: iload 9
        // 1b6: ixor
        // 1b7: iadd
        // 1b8: imul
        // 1b9: iload 10
        // 1bb: iload 11
        // 1bd: ixor
        // 1be: irem
        // 1bf: ifeq 1c4
        // 1c2: aconst_null
        // 1c3: athrow
        // 1c4: athrow
        // 1c5: aload 4
        // 1c7: aload 5
        // 1c9: iload 10
        // 1cb: ldc_w 739141929
        // 1ce: ixor
        // 1cf: iload 10
        // 1d1: ldc_w 738854648
        // 1d4: ixor
        // 1d5: iadd
        // 1d6: ifge 1db
        // 1d9: aconst_null
        // 1da: athrow
        // 1db: invokevirtual java/util/zip/ZipFile.getInputStream (Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;
        // 1de: astore 6
        // 1e0: aload 6
        // 1e2: aload 1
        // 1e3: iload 10
        // 1e5: ldc_w 738780192
        // 1e8: ixor
        // 1e9: iload 10
        // 1eb: iload 9
        // 1ed: ixor
        // 1ee: ior
        // 1ef: ifne 1f4
        // 1f2: aconst_null
        // 1f3: athrow
        // 1f4: invokeinterface java/nio/file/Path.toString ()Ljava/lang/String; 1
        // 1f9: iload 10
        // 1fb: ldc_w 738764586
        // 1fe: ixor
        // 1ff: iload 10
        // 201: ldc_w 738764586
        // 204: ixor
        // 205: iload 10
        // 207: iload 9
        // 209: ixor
        // 20a: iadd
        // 20b: imul
        // 20c: iload 10
        // 20e: iload 11
        // 210: ixor
        // 211: irem
        // 212: ifeq 217
        // 215: aconst_null
        // 216: athrow
        // 217: invokestatic java/util/List.of ()Ljava/util/List;
        // 21a: new net/fabricmc/loader/impl/metadata/VersionOverrides
        // 21d: dup
        // 21e: iload 10
        // 220: ldc_w 738766850
        // 223: ixor
        // 224: iload 10
        // 226: iload 9
        // 228: ixor
        // 229: ior
        // 22a: ifne 22f
        // 22d: aconst_null
        // 22e: athrow
        // 22f: invokespecial net/fabricmc/loader/impl/metadata/VersionOverrides.<init> ()V
        // 232: new net/fabricmc/loader/impl/metadata/DependencyOverrides
        // 235: dup
        // 236: aload 0
        // 237: getfield q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bb Lnet/fabricmc/loader/impl/FabricLoaderImpl;
        // 23a: invokevirtual net/fabricmc/loader/impl/FabricLoaderImpl.getConfigDir ()Ljava/nio/file/Path;
        // 23d: invokespecial net/fabricmc/loader/impl/metadata/DependencyOverrides.<init> (Ljava/nio/file/Path;)V
        // 240: bipush 0
        // 241: iload 10
        // 243: ldc_w 738769229
        // 246: ixor
        // 247: iload 10
        // 249: iload 9
        // 24b: ixor
        // 24c: ior
        // 24d: ifne 252
        // 250: aconst_null
        // 251: athrow
        // 252: invokestatic net/fabricmc/loader/impl/metadata/ModMetadataParser.parseMetadata (Ljava/io/InputStream;Ljava/lang/String;Ljava/util/List;Lnet/fabricmc/loader/impl/metadata/VersionOverrides;Lnet/fabricmc/loader/impl/metadata/DependencyOverrides;Z)Lnet/fabricmc/loader/impl/metadata/LoaderModMetadata;
        // 255: astore 7
        // 257: iload 3
        // 258: ifne 2b7
        // 25b: aload 6
        // 25d: iload 2
        // 25e: ifne 27b
        // 261: ifnull 2b2
        // 264: goto 279
        // 267: iload 10
        // 269: ldc_w 738778326
        // 26c: ixor
        // 26d: iload 10
        // 26f: iload 9
        // 271: ixor
        // 272: ior
        // 273: ifne 278
        // 276: aconst_null
        // 277: athrow
        // 278: athrow
        // 279: aload 6
        // 27b: iload 10
        // 27d: ldc_w 738764447
        // 280: ixor
        // 281: iload 10
        // 283: ldc_w 738764447
        // 286: ixor
        // 287: iload 10
        // 289: iload 9
        // 28b: ixor
        // 28c: iadd
        // 28d: imul
        // 28e: iload 10
        // 290: iload 11
        // 292: ixor
        // 293: irem
        // 294: ifeq 299
        // 297: aconst_null
        // 298: athrow
        // 299: invokevirtual java/io/InputStream.close ()V
        // 29c: goto 2b2
        // 29f: iload 10
        // 2a1: ldc_w 738741312
        // 2a4: ixor
        // 2a5: iload 10
        // 2a7: ldc_w 738834041
        // 2aa: ixor
        // 2ab: iadd
        // 2ac: ifge 2b1
        // 2af: aconst_null
        // 2b0: athrow
        // 2b1: athrow
        // 2b2: aload 4
        // 2b4: invokevirtual java/util/zip/ZipFile.close ()V
        // 2b7: aload 7
        // 2b9: iload 10
        // 2bb: ldc_w 738766763
        // 2be: ixor
        // 2bf: iload 10
        // 2c1: iload 9
        // 2c3: ixor
        // 2c4: ior
        // 2c5: ifne 2ca
        // 2c8: aconst_null
        // 2c9: athrow
        // 2ca: areturn
        // 2cb: astore 7
        // 2cd: iload 3
        // 2ce: ifne 302
        // 2d1: aload 6
        // 2d3: ifnull 30e
        // 2d6: goto 2ec
        // 2d9: iload 10
        // 2db: ldc_w 738815400
        // 2de: ixor
        // 2df: iload 10
        // 2e1: ldc_w 738963773
        // 2e4: ixor
        // 2e5: iadd
        // 2e6: ifge 2eb
        // 2e9: aconst_null
        // 2ea: athrow
        // 2eb: athrow
        // 2ec: aload 6
        // 2ee: iload 10
        // 2f0: ldc_w 738783383
        // 2f3: ixor
        // 2f4: iload 10
        // 2f6: iload 9
        // 2f8: ixor
        // 2f9: ior
        // 2fa: ifne 2ff
        // 2fd: aconst_null
        // 2fe: athrow
        // 2ff: invokevirtual java/io/InputStream.close ()V
        // 302: goto 30e
        // 305: astore 8
        // 307: aload 7
        // 309: aload 8
        // 30b: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
        // 30e: aload 7
        // 310: iload 10
        // 312: ldc_w 738764711
        // 315: ixor
        // 316: iload 10
        // 318: ldc_w 738764711
        // 31b: ixor
        // 31c: iload 10
        // 31e: iload 9
        // 320: ixor
        // 321: iadd
        // 322: imul
        // 323: iload 10
        // 325: iload 11
        // 327: ixor
        // 328: irem
        // 329: ifeq 32e
        // 32c: aconst_null
        // 32d: athrow
        // 32e: athrow
        // 32f: astore 5
        // 331: aload 4
        // 333: invokevirtual java/util/zip/ZipFile.close ()V
        // 336: goto 354
        // 339: astore 6
        // 33b: aload 5
        // 33d: aload 6
        // 33f: iload 10
        // 341: ldc_w 738895896
        // 344: ixor
        // 345: iload 10
        // 347: ldc_w 738400848
        // 34a: ixor
        // 34b: iadd
        // 34c: ifge 351
        // 34f: aconst_null
        // 350: athrow
        // 351: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
        // 354: aload 5
        // 356: iload 10
        // 358: ldc_w 738938397
        // 35b: ixor
        // 35c: iload 10
        // 35e: ldc_w 738312472
        // 361: ixor
        // 362: iadd
        // 363: ifge 368
        // 366: aconst_null
        // 367: athrow
        // 368: athrow
        // 369: astore 4
        // 36b: new q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab
        // 36e: dup
        // 36f: ldc_w 1851385252
        // 372: iload 10
        // 374: ldc_w -1158004979
        // 377: ixor
        // 378: iload 10
        // 37a: ldc_w 738776259
        // 37d: ixor
        // 37e: iload 10
        // 380: iload 9
        // 382: ixor
        // 383: ior
        // 384: ifne 389
        // 387: aconst_null
        // 388: athrow
        // 389: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 38c: ldc2_w 9078325121685589967
        // 38f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 392: ldc_w 1851385243
        // 395: iload 10
        // 397: ldc_w -826511707
        // 39a: ixor
        // 39b: iload 10
        // 39d: ldc_w 738341048
        // 3a0: ixor
        // 3a1: iload 10
        // 3a3: ldc_w 738764280
        // 3a6: ixor
        // 3a7: iadd
        // 3a8: ifge 3ad
        // 3ab: aconst_null
        // 3ac: athrow
        // 3ad: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3b0: ldc2_w 755814855405110232
        // 3b3: iload 10
        // 3b5: ldc_w 739186461
        // 3b8: ixor
        // 3b9: iload 10
        // 3bb: ldc_w 738403296
        // 3be: ixor
        // 3bf: iadd
        // 3c0: ifge 3c5
        // 3c3: aconst_null
        // 3c4: athrow
        // 3c5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3c8: iload 10
        // 3ca: ldc_w 739028541
        // 3cd: ixor
        // 3ce: iload 10
        // 3d0: ldc_w 738985928
        // 3d3: ixor
        // 3d4: iadd
        // 3d5: ifge 3da
        // 3d8: aconst_null
        // 3d9: athrow
        // 3da: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 3dd: ldc_w 1851385242
        // 3e0: iload 10
        // 3e2: ldc_w -1702089329
        // 3e5: ixor
        // 3e6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3e9: ldc2_w 8152632702307178599
        // 3ec: iload 10
        // 3ee: ldc_w 738764402
        // 3f1: ixor
        // 3f2: iload 10
        // 3f4: ldc_w 738764402
        // 3f7: ixor
        // 3f8: iload 10
        // 3fa: iload 9
        // 3fc: ixor
        // 3fd: iadd
        // 3fe: imul
        // 3ff: iload 10
        // 401: iload 11
        // 403: ixor
        // 404: irem
        // 405: ifeq 40a
        // 408: aconst_null
        // 409: athrow
        // 40a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 40d: ldc_w 1851385241
        // 410: iload 10
        // 412: ldc_w -363844026
        // 415: ixor
        // 416: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 419: ldc2_w 1908878869951827038
        // 41c: iload 10
        // 41e: ldc_w 738769028
        // 421: ixor
        // 422: iload 10
        // 424: iload 9
        // 426: ixor
        // 427: ior
        // 428: ifne 42d
        // 42b: aconst_null
        // 42c: athrow
        // 42d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 430: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 433: aload 4
        // 435: iload 10
        // 437: ldc_w 738764442
        // 43a: ixor
        // 43b: iload 10
        // 43d: ldc_w 738764442
        // 440: ixor
        // 441: iload 10
        // 443: iload 9
        // 445: ixor
        // 446: iadd
        // 447: imul
        // 448: iload 10
        // 44a: iload 11
        // 44c: ixor
        // 44d: irem
        // 44e: ifeq 453
        // 451: aconst_null
        // 452: athrow
        // 453: invokespecial q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
        // 456: athrow
    }

    private static boolean aaab(String param0, LoaderModMetadata param1) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 000: ldc_w -1784992472
        // 003: istore 5
        // 005: ldc_w -1784992470
        // 008: istore 4
        // 00a: ldc_w -1784992469
        // 00d: istore 3
        // 00e: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.b I
        // 011: istore 2
        // 012: ldc_w 1851385240
        // 015: iload 4
        // 017: ldc_w 2117169455
        // 01a: ixor
        // 01b: iload 4
        // 01d: ldc_w -1784990040
        // 020: ixor
        // 021: iload 4
        // 023: iload 3
        // 024: ixor
        // 025: ior
        // 026: ifne 02b
        // 029: aconst_null
        // 02a: athrow
        // 02b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 02e: ldc2_w 1831142596790150824
        // 031: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 034: ldc_w 1851385247
        // 037: iload 4
        // 039: ldc_w 1788983514
        // 03c: ixor
        // 03d: iload 4
        // 03f: ldc_w -1784992350
        // 042: ixor
        // 043: iload 4
        // 045: ldc_w -1784992350
        // 048: ixor
        // 049: iload 4
        // 04b: iload 3
        // 04c: ixor
        // 04d: iadd
        // 04e: imul
        // 04f: iload 4
        // 051: iload 5
        // 053: ixor
        // 054: irem
        // 055: ifeq 05a
        // 058: aconst_null
        // 059: athrow
        // 05a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 05d: ldc2_w 1492990260132825588
        // 060: iload 4
        // 062: ldc_w -1785572166
        // 065: ixor
        // 066: iload 4
        // 068: ldc_w -1784984861
        // 06b: ixor
        // 06c: iadd
        // 06d: ifge 072
        // 070: aconst_null
        // 071: athrow
        // 072: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 075: iload 4
        // 077: ldc_w -1784992624
        // 07a: ixor
        // 07b: iload 4
        // 07d: ldc_w -1784992624
        // 080: ixor
        // 081: iload 4
        // 083: iload 3
        // 084: ixor
        // 085: iadd
        // 086: imul
        // 087: iload 4
        // 089: iload 5
        // 08b: ixor
        // 08c: irem
        // 08d: ifeq 092
        // 090: aconst_null
        // 091: athrow
        // 092: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 095: ldc_w 1851385246
        // 098: iload 4
        // 09a: ldc_w -841261590
        // 09d: ixor
        // 09e: iload 4
        // 0a0: ldc_w -1784985252
        // 0a3: ixor
        // 0a4: iload 4
        // 0a6: iload 3
        // 0a7: ixor
        // 0a8: ior
        // 0a9: ifne 0ae
        // 0ac: aconst_null
        // 0ad: athrow
        // 0ae: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0b1: ldc2_w 264929008395591243
        // 0b4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0b7: ldc_w 1851385245
        // 0ba: iload 4
        // 0bc: ldc_w 1261579447
        // 0bf: ixor
        // 0c0: iload 4
        // 0c2: ldc_w -1785237190
        // 0c5: ixor
        // 0c6: iload 4
        // 0c8: ldc_w -1785498054
        // 0cb: ixor
        // 0cc: iadd
        // 0cd: ifge 0d2
        // 0d0: aconst_null
        // 0d1: athrow
        // 0d2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0d5: ldc2_w 899690541097531826
        // 0d8: iload 4
        // 0da: ldc_w -1784994801
        // 0dd: ixor
        // 0de: iload 4
        // 0e0: iload 3
        // 0e1: ixor
        // 0e2: ior
        // 0e3: ifne 0e8
        // 0e6: aconst_null
        // 0e7: athrow
        // 0e8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0eb: iload 4
        // 0ed: ldc_w -1784943186
        // 0f0: ixor
        // 0f1: iload 4
        // 0f3: ldc_w -1785027026
        // 0f6: ixor
        // 0f7: iadd
        // 0f8: ifge 0fd
        // 0fb: aconst_null
        // 0fc: athrow
        // 0fd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 100: ldc_w 1851385244
        // 103: iload 4
        // 105: ldc_w -1658034093
        // 108: ixor
        // 109: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 10c: ldc2_w 3671840416350893864
        // 10f: iload 4
        // 111: ldc_w -1785042646
        // 114: ixor
        // 115: iload 4
        // 117: ldc_w -1784955733
        // 11a: ixor
        // 11b: iadd
        // 11c: ifge 121
        // 11f: aconst_null
        // 120: athrow
        // 121: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 124: ldc_w 1851385235
        // 127: iload 4
        // 129: ldc_w -54619758
        // 12c: ixor
        // 12d: iload 4
        // 12f: ldc_w -1784875773
        // 132: ixor
        // 133: iload 4
        // 135: ldc_w -1784992837
        // 138: ixor
        // 139: iadd
        // 13a: ifge 13f
        // 13d: aconst_null
        // 13e: athrow
        // 13f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 142: ldc2_w 383193135301213682
        // 145: iload 4
        // 147: ldc_w -1784973048
        // 14a: ixor
        // 14b: iload 4
        // 14d: iload 3
        // 14e: ixor
        // 14f: ior
        // 150: ifne 155
        // 153: aconst_null
        // 154: athrow
        // 155: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 158: iload 4
        // 15a: ldc_w -1784992745
        // 15d: ixor
        // 15e: iload 4
        // 160: ldc_w -1784992745
        // 163: ixor
        // 164: iload 4
        // 166: iload 3
        // 167: ixor
        // 168: iadd
        // 169: imul
        // 16a: iload 4
        // 16c: iload 5
        // 16e: ixor
        // 16f: irem
        // 170: ifeq 175
        // 173: aconst_null
        // 174: athrow
        // 175: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 178: ldc_w 1851385234
        // 17b: iload 4
        // 17d: ldc_w -965835530
        // 180: ixor
        // 181: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 184: ldc2_w 5481593805433705586
        // 187: iload 4
        // 189: ldc_w -1784992766
        // 18c: ixor
        // 18d: iload 4
        // 18f: ldc_w -1784992766
        // 192: ixor
        // 193: iload 4
        // 195: iload 3
        // 196: ixor
        // 197: iadd
        // 198: imul
        // 199: iload 4
        // 19b: iload 5
        // 19d: ixor
        // 19e: irem
        // 19f: ifeq 1a4
        // 1a2: aconst_null
        // 1a3: athrow
        // 1a4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1a7: ldc_w 1851385233
        // 1aa: iload 4
        // 1ac: ldc_w 536056612
        // 1af: ixor
        // 1b0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1b3: ldc2_w 2493403241366682680
        // 1b6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1b9: iload 4
        // 1bb: ldc_w -1784981969
        // 1be: ixor
        // 1bf: iload 4
        // 1c1: iload 3
        // 1c2: ixor
        // 1c3: ior
        // 1c4: ifne 1c9
        // 1c7: aconst_null
        // 1c8: athrow
        // 1c9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 1cc: ldc_w 1851385232
        // 1cf: iload 4
        // 1d1: ldc_w 928041246
        // 1d4: ixor
        // 1d5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1d8: ldc2_w 1979301983967313326
        // 1db: iload 4
        // 1dd: ldc_w -1785035053
        // 1e0: ixor
        // 1e1: iload 4
        // 1e3: ldc_w -1784993677
        // 1e6: ixor
        // 1e7: iadd
        // 1e8: ifge 1ed
        // 1eb: aconst_null
        // 1ec: athrow
        // 1ed: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1f0: ldc_w 1851385239
        // 1f3: iload 4
        // 1f5: ldc_w 2094918669
        // 1f8: ixor
        // 1f9: iload 4
        // 1fb: ldc_w -1785002030
        // 1fe: ixor
        // 1ff: iload 4
        // 201: iload 3
        // 202: ixor
        // 203: ior
        // 204: ifne 209
        // 207: aconst_null
        // 208: athrow
        // 209: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 20c: ldc2_w 6911653745783327570
        // 20f: iload 4
        // 211: ldc_w -1785162642
        // 214: ixor
        // 215: iload 4
        // 217: ldc_w -1785176973
        // 21a: ixor
        // 21b: iadd
        // 21c: ifge 221
        // 21f: aconst_null
        // 220: athrow
        // 221: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 224: iload 4
        // 226: ldc_w -1784974790
        // 229: ixor
        // 22a: iload 4
        // 22c: ldc_w -1785000341
        // 22f: ixor
        // 230: iadd
        // 231: ifge 236
        // 234: aconst_null
        // 235: athrow
        // 236: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 239: ldc_w 1851385238
        // 23c: iload 4
        // 23e: ldc_w 714581778
        // 241: ixor
        // 242: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 245: ldc2_w 4344436734186951150
        // 248: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 24b: ldc_w 1851385237
        // 24e: iload 4
        // 250: ldc_w -309655105
        // 253: ixor
        // 254: iload 4
        // 256: ldc_w -1784985230
        // 259: ixor
        // 25a: iload 4
        // 25c: iload 3
        // 25d: ixor
        // 25e: ior
        // 25f: ifne 264
        // 262: aconst_null
        // 263: athrow
        // 264: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 267: ldc2_w 2906909329026603517
        // 26a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 26d: iload 4
        // 26f: ldc_w -1784992606
        // 272: ixor
        // 273: iload 4
        // 275: ldc_w -1784992606
        // 278: ixor
        // 279: iload 4
        // 27b: iload 3
        // 27c: ixor
        // 27d: iadd
        // 27e: imul
        // 27f: iload 4
        // 281: iload 5
        // 283: ixor
        // 284: irem
        // 285: ifeq 28a
        // 288: aconst_null
        // 289: athrow
        // 28a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 28d: invokestatic java/util/Set.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Set;
        // 290: aload 0
        // 291: iload 4
        // 293: ldc_w -1784992473
        // 296: ixor
        // 297: iload 4
        // 299: ldc_w -1784992473
        // 29c: ixor
        // 29d: iload 4
        // 29f: iload 3
        // 2a0: ixor
        // 2a1: iadd
        // 2a2: imul
        // 2a3: iload 4
        // 2a5: iload 5
        // 2a7: ixor
        // 2a8: irem
        // 2a9: ifeq 2ae
        // 2ac: aconst_null
        // 2ad: athrow
        // 2ae: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
        // 2b3: iload 2
        // 2b4: ifne 380
        // 2b7: ifne 37f
        // 2ba: goto 2d0
        // 2bd: iload 4
        // 2bf: ldc_w -1785242597
        // 2c2: ixor
        // 2c3: iload 4
        // 2c5: ldc_w -1784957029
        // 2c8: ixor
        // 2c9: iadd
        // 2ca: ifge 2cf
        // 2cd: aconst_null
        // 2ce: athrow
        // 2cf: athrow
        // 2d0: aload 0
        // 2d1: ldc_w 1851385236
        // 2d4: iload 4
        // 2d6: ldc_w 708641957
        // 2d9: ixor
        // 2da: iload 4
        // 2dc: ldc_w -1785580230
        // 2df: ixor
        // 2e0: iload 4
        // 2e2: ldc_w -1785523349
        // 2e5: ixor
        // 2e6: iadd
        // 2e7: ifge 2ec
        // 2ea: aconst_null
        // 2eb: athrow
        // 2ec: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2ef: ldc2_w 8628015168677388945
        // 2f2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2f5: ldc_w 1851385227
        // 2f8: iload 4
        // 2fa: ldc_w -1687119602
        // 2fd: ixor
        // 2fe: iload 4
        // 300: ldc_w -1784992303
        // 303: ixor
        // 304: iload 4
        // 306: ldc_w -1784992303
        // 309: ixor
        // 30a: iload 4
        // 30c: iload 3
        // 30d: ixor
        // 30e: iadd
        // 30f: imul
        // 310: iload 4
        // 312: iload 5
        // 314: ixor
        // 315: irem
        // 316: ifeq 31b
        // 319: aconst_null
        // 31a: athrow
        // 31b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 31e: ldc2_w 2851245588893844869
        // 321: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 324: iload 4
        // 326: ldc_w -1785706517
        // 329: ixor
        // 32a: iload 4
        // 32c: ldc_w -1784996822
        // 32f: ixor
        // 330: iadd
        // 331: ifge 336
        // 334: aconst_null
        // 335: athrow
        // 336: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaba (II)Ljava/lang/String;
        // 339: iload 4
        // 33b: ldc_w -1785703069
        // 33e: ixor
        // 33f: iload 4
        // 341: ldc_w -1784948957
        // 344: ixor
        // 345: iadd
        // 346: ifge 34b
        // 349: aconst_null
        // 34a: athrow
        // 34b: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
        // 34e: iload 2
        // 34f: ifne 3b9
        // 352: goto 366
        // 355: iload 4
        // 357: ldc_w -1785002906
        // 35a: ixor
        // 35b: iload 4
        // 35d: iload 3
        // 35e: ixor
        // 35f: ior
        // 360: ifne 365
        // 363: aconst_null
        // 364: athrow
        // 365: athrow
        // 366: ifeq 381
        // 369: goto 37f
        // 36c: iload 4
        // 36e: ldc_w -1784956237
        // 371: ixor
        // 372: iload 4
        // 374: ldc_w -1785330069
        // 377: ixor
        // 378: iadd
        // 379: ifge 37e
        // 37c: aconst_null
        // 37d: athrow
        // 37e: athrow
        // 37f: bipush 1
        // 380: ireturn
        // 381: aload 1
        // 382: iload 4
        // 384: ldc_w -1785478365
        // 387: ixor
        // 388: iload 4
        // 38a: ldc_w -1784863922
        // 38d: ixor
        // 38e: iadd
        // 38f: ifge 394
        // 392: aconst_null
        // 393: athrow
        // 394: invokeinterface net/fabricmc/loader/impl/metadata/LoaderModMetadata.getDependencies ()Ljava/util/Collection; 1
        // 399: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
        // 39e: aload 0
        // 39f: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aa (Ljava/lang/String;Lnet/fabricmc/loader/api/metadata/ModDependency;)Z, (Lnet/fabricmc/loader/api/metadata/ModDependency;)Z ]
        // 3a4: iload 4
        // 3a6: ldc_w -1784982257
        // 3a9: ixor
        // 3aa: iload 4
        // 3ac: iload 3
        // 3ad: ixor
        // 3ae: ior
        // 3af: ifne 3b4
        // 3b2: aconst_null
        // 3b3: athrow
        // 3b4: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
        // 3b9: ireturn
    }

    static {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 000: ldc_w 233480761
        // 003: istore 50
        // 005: bipush 0
        // 006: istore 43
        // 008: bipush 10
        // 00a: anewarray 43
        // 00d: astore 42
        // 00f: ldc_w "ӓ鍓铦蔳铯靓\udce5霓哠阓峥鸳泛鴳\uece6黓铣钳\uecda溳⳧蹳곙道볤昳든捓᳠間瓤榳峦鏳㓦枓볧郳铥撓\uecef鈓糦ᔳ铣腓퓙晳\ue4ef滳ꓛ溳볧颓䳦鐓铚肓㓤雓ᓥ鶳⳥梳೦槓\ue4da靓ೠ鲓ᓦ麳퓦朳\udce5樳㓠腓峧뼓Ӡ橳峥鯳ೠ藓\uf4d8顳쳤鶳瓤槓泤晓곧骳ﳘ邳賠曓峧蔳\uf4da敳ೠ靳䓙涳볦樓铚轓ꓠ霓铤溳㓤釓ᓚ餓\ue4e3毓ӡ臓쳣酳糤鰳ꓦ胓᳡苓擤錳峚薳哙뽳賛钓ⓙ骳蓣鸳ꓤ靓瓛芳糠醓蓥樓蓥杳哦臓ⓦ뾓ꓤ溓\udce5駳᳛鍳쓘顓糤揳㓠鵓\udce4镓쳦饳瓦黳ᓦ鈳哧鞳铦輓\ue4d8郓ೠ沓곙雳糡邳賚頳퓦酓볠鲳㳚沓ꓤ轳ﳣ骳볧靳ⓙ鏓擥뽓ೠ鮳㳚뼳鳚梓峙飳\u0cd9输\udce3遳ᓤ滳瓛轳鳯頳퓣陓\uece6杓峚镓ӛ빳峙楳糚髳泠欓ﳚ鐳쳙楓듥洳㳧杓泛道볚杳\uf4e3槳᳚椳蓦枳\uecef欓볥曳퓥臓㳦朳곧溓ᓛ迓\uf4d9鉳䳥曳賤銓糤鴳곙输\ue4e3藓ⳤ錳᳚沓\udcd9溳蓯鰳ﳣ蔳峦鲓賤渳峧薳糧逳ᓛ蹳Ӧ棓賤鴓\uf4da錓鳤滳䓦沓瓦黳泠臓鳣擳쓘栓\uf4e3淓ꓠ鞓䓙输蓣桓泦雓泡舳\ue4e6鞳\udce3腓듚韓ӧ锓ӛ汓쳚魳䳚殓泡暓䳤闓ᓤ氳瓡験ೠ氳㓦蔳鳚淓ᓧ攓곥鈳\uece6鶓\uecef験ⓦ输鳣鞳\u0cdb顓ᓥ靓곦뼳\ue4d9聓ﳤ鮳泦鶳㳦锳鳣雓ᓦ雳\u0cdb镓ⓦ験᳧聓䳥逓峛鯓㳥打\ue4da颳쳘鮓Ӛ陓\uecd8麓\uece5汓Ӛ蹳峙栳ӡ沓蓙鰓㓙뼳곛萓ⓦ閳\uecef鋳ೠ颳泤霓⳧栳᳧胳賧泳쳣闓ﳥ淓⳦薓峙杓\udcd8氓쓯郓ⓧ汳쳚枳ӧ鄳ꓚ膳볙杓퓦昳곥踓곤辳볙間鳯醓ⳙ鴳쓣邓賧樓퓯欳ﳘ鰳㓛뽳쓯雓Ӧ駳哧饓泚揓쓘曓㓤鎳㓥鵳瓛搳\uecef驓ᓧ駳쳦頳峧鸳쓤靳铣膓賙槓哚鱓\uece6攓\u0cda遳铯棳೧杓\uf4ef肓೦踓㓤梳䓛鰓ﳘ鸳볠泳鳣鵓쳚腳糤頳ⓧ杓들朓쓘鬳볦輓퓯颳\uf4ef鉳쳣駳鳥藳㓦溳ꓦ뽳㓥黓賧殓⳥鳳ꓠ蔳䓠敓\ue4e4掓곧栳㓥藓蓤脓볦験\uece6뼓㓤镓곤鄓곥戓ᓤ榓\uf4e3捳\uecd9鮳峙檳哦樳賠霓쳤陓\uece4溓峚鈳瓡銓哙鴳峦뾓泦桳ೠ闓铚滓ⓛ易賙鮳㳧錳\uf4e4黳㓠駳\udcd8扳쳘鋳\uece3飓\uf4da泓ꓦ氓泛淓㓦棳쳤鍓鳯頓哤靳ⓙ鋳\udce3迓곛攓ꓛ蹓哦鋓㳥빓\udce5胓ӡ歳ꓛ殓㳚迓\udce3晓ⓦ芳賦鉓ೠ飳ꓛ涓\uf4e3뼳鳙胓蓚锳\ue4e5鈓㓤鎳ꓙ鞓㓤薓ӥ鯳\u0ce4擳퓘뽓糦馳擧輳듧暓쳤挓\udce5輓賚椳\ue4e3鰓\udce5涳鳙験糦鯓ⓛ榓볠阓\uf4da暳\udce4鏳峚藓㳦杳䓧梓᳠欳듦肓\ue4ef椓쓯邓䓚镓᳤驳䳦膳瓠敓铚脓蓙梓鳘験볛雓䓥間泠郓擡锓峠脳泡聓고閳糠摓瓤靳쳯镳蓦歓ⳤ顓䓥餓鳤淓ﳚ櫓ﳯ鵳곧雓곙浳곧薓擥敓ⓥ鶳䳡滳\u0cdb滓쳘耓賦鰓곦槳䓠鬓ⓠ颓ꓤ霓哦膳擧騳퓤雓ⳙ至\ue4e3挳곦阓哚飓\udcd8蔳⳥뾓᳦檓糥藓峥敓ⓙ逓\uf4e6捳ᓚ铓哧釓곛聳\udcd8道\uf4e4鈳峧醓哥餓\udcef鬳㳧빓ᓤ鱳듚铓糧뿓\ue4ef鏓볛汓\ue4e5渳ﳦ杓蓚邳ⳙ飳곦鯓哙棓ⳙ颓䳚阓ꓧ醳ӡ氓\uecef錓䓥泳ⓧ聓\udcd8萓᳥蹓듦栳鳯臓䓥橳䓧錳峛锳볥毓哛駳賦闳ೠ椳᳤뼓ﳯ音ﳣ鉳Ӡ枳泥颓\ue4e4뾳\ue4ef溳擧染\uecda颓\uf4e4萓䓤浓Ӧ椳ᓥ櫳ﳣ殓賠至鳣锓듧骳ꓠ橓ⓛ揓䳧涓㳧뽓賤鯓瓚打ﳯ颳泥鮓铤陓Ӡ鯓ӡ鸳ᓠ镳哤뾓峚빓铙鍓ⳛ挳\ue4d9餳䓤栳ꓧ敓ೠ棓㓛霳瓤빓듦鋓ⓥ撓䳥鏓곚顳ꓠ靓Ӥ뿳\ue4d9泳䓥肓峥邳\udce5釓㓙枓铙涓᳛間\ue4d8葳\ue4da浓㓦霓Ӥ釓곛榓\udce4摓ﳤ鯓擧魳ᓠ渳䳧遳糠鉳ⳛ蹳瓛鲳㳤脳㓤髳쓤擓\ue4e6萓\udce5麳쓚槓賧染擡闳ﳦ挓ꓛ杳᳧逳铘擳䳛舳ⓥ搳铦鈳\ue4e4杳Ⳡ銓᳠藓\uecda镓᳡黳\uf4e4邳\ue4d9腳瓧顳Ⳛ飳峧顓᳡逓퓥洳᳡锓곛芓곤打泥蔳쳘藓ⓧ欓㳧陓蓯逓䓧歓듦뾓\uf4e5膳\uece6毓퓣骳蓯鈓곚駳峙肓哠霳ꓧ銓㓙뽳㓧枳瓚麓擠雳듥顳鳙桳蓘鬳\u0ce4敳铥뿓泛鎓擡鉓ﳤ敓ⳛ빓鳦欳ᓦ椳㳥邓䓙檓쓯樓ﳥ梳峦铓泚橳峧道\uf4e5骓\ue4e3揳㳠柳\uf4ef鮓峙輳瓥霓᳤椓\uf4e6晓㳚暳铣摓㓙醓ꓠ闓퓚聳Ӛ栳⳧鮓峙氳퓚黓\uecd8曳\u0ce4黓퓤戓\uf4e5打㳚膳㓥뿓\ue4e4藳㳙釳擦錓\ue4e3隓䳛轳\u001b\uf744酇\ue124鄾\uf344\ud93c\uf304儿\uf204夾\ue224넸아碌捻ळ\uf644儸\uf5a4夳쮄ꤲ\uf564儿쎄社ﴤ୰\ude6d୯뷍獩깭୯뵍卭듭㍮띭\uf362ꃍ筢뤍썬넭᭣뜍鍫롍᭢蛍筨\udf2dꭡ蟭፨뇍썢ꔭ荫莍ͭ뺍䍣認⭯蟭⍯ꁭ季ꗭ᭣눍\ue361녍⭮购ꭣ趍⭣뉭魠릍⭢ꔭ퍮믍ﭬ뉭譭렍譣ꋭ덮蓭\ueb6c豍썠蓍孮맭덨뺍⍮諭፬ꊍ뭡訍⭡菍㭣벍᭭묭鍢蟍\uab6f뷭獮莭荡蔍卢\udf6d歩띍\uf377꽍䍭붭፭融卨ꁭ\ue362뤭䭣ꂍ荮먍鍬농뭬볍ꍣ趍㍢ꅍ쭮뀍譡賭뭡똍ꍢ貍퍠赍䭮랍쭢謍魭语䭨맍썬読卢\ude4d\ueb62ꔭ䭮둭\uf36b뷭ﭠ谭獬꼍\udb61떍䭨뤭歬ꖭꭡ뗍\ue36d谍퍢譍㍨豭퍷融쭡뷍歭맭ꍬ뜭ﭮ렍孯\udf0d正됭䭬ꊍ换뙍덯뚭㭬覍⭡렍䭭듍\ueb62떍\udb6bꂭ卣뜭뭣词⭬뵭ﭭ뭭\ueb77萭歩蝍䭯艭㍯ꗍ㍡렍뭮뢍\ue361눭㍬뻍덬뗍鍮냍⭯语\uab6f褍捬觍୯蚍筭멭뭢뭭ୢ댍鍷菭譡뭍\ueb61謭鍷趭㭡踭獮菭魷蘭\uf36e넍卬貭\ueb62豍荠몍歭蜭据衭뭭觭筣몍譮뀭\udb60꾍덢뺭㭨끍ͬ\udf6d퍫꽭㍭뇭뭢ꐍ獯蝍䭢뤭䍢끭䍨蝍፮莍ꭢ貍卣ꄭ᭯ꁍﭡꖍ⍭蚭\udb6c멍ୢꋍ卣\udfed卨融ꍬ葍捯\udfcdͯ莭쭷댭\ue36b믍鍡蟍魫됍쭷꼍捯냭歯뺍\uf362놭䍣륍୨\udfcd᭮袭ꍢ낍᭮뛭퍷꿭덯ꇍ䍬뱭።謍䭨뷍䍢\udf2d䍮ꂭ㭯ꖍ୮ꈭ୬贍孢荭筢ꖍ獮믭᭯詭\ueb6e멍쭠ꆭ鍠듭鍢뫭ﭢ냭ﭢ舍孢螭\ueb60蛭⍭譭뭡땭뭣読荷뛍譣뢭᭣먭鍫덭ͯ训譯믍孭뢍썡뚭ﭠ몭덢ꊭ捨둭换蛭捯菍\uf36d茭뭣谍ꍢ됍歩\udf6d덯蓭\ueb6c먍魭륍䭣赭荠虍捯虍譮닍뭭밍쭮볭썫ꃭ\ueb61볭덬訍㍨뙍荢ꃍ᭯늍᭬蟭㭡뷍쭭꿍᭨襭୬꽍卣蛭쭠蛍\uf36e蓭뭮蒭፨냍᭢蚍魠設獢譭止ꀭ୭\ude4d፭裭쭠럍鍠덍㍣멭퍠꼍譢ꔭ⭬ꀍ⍯\udfcd\uf36b蛍换莍୬蜭捩莭፭謭뭯艍ꭨꇭ\uab6f댭쭮艭뭢뫭ꭢ\udf6d捯觍⍬ꃭ\uf36e롭鍮꿍፮덍፬꿭ꍮ맍\ue36b襭䭣諭\ueb6b릍ꍣ菭\udb6d衭䭣띍퍡譍퍡豭鍢뜭쭬衭㍯艍卬먍፨봭獣릍筬눭㭮릭ꭡ贍\uf361딭쭷荭ͮ艍᭢낭\ue36eꄍ獬둭\ue36b뷍䍭볭㭭踭ୣꊍꍡ먍᭬롭ͩ뙭獩裭㍡莭ﭠ벭퍡躭ﭬ넍͢띭ͣ褭\ueb6d蛍孡谭\ue36e돍\ue362葍\ue36e\udf6d\ue377谍止띍荡붭ୡꁍ止낭歬\ude0dͣ莭\uf360뭭ꭨ볭덡謭\ueb6e蓍獣ꆍ퍭詍⭨謍썡蠭ꭢ茍쭷褍\udb60봭\udb62菍捨蚍퍷믍⍮ꆭ⍭렍ꍣ艍魡뱍獨ꊭ歨ꊍ卣볍歯ꗭ⭯롍ꭣ詭\ue36c뢭歩譭卣ꀭ⍬谭쭡뀍뭨觭⍡뻍⭣렭正ꖍ鍠뷍歨뜭獣볭正趍⍢ꐍ\udb6c똍歨設ꭣ譭⍮ꁍ덨詭ͮ蛍\ue36eꂭ獩똍䭬낍㍬ꐍୢ\ude4d止ꖍ䍬ꇭ鍭ꅭ퍬购\udb61럍᭩ꇍ\uf360넭덡믭\ueb6d茭⭮뉭䍯萭썮ꁍ\ue377롭፡\ude4dꍡ뫭\uf36e뒭孬賭\ue361螭\uf36e렭卯蜍뭭ꁭ歩봍\udb6c먭ͨ땭፣覍孬ꔭ\ue377衭덢语\ue361蘭鍫밭᭭깭魠꿭\ue36cꁍ⭢语።뗍ୡ训ꍯ렭獢뙍ꭡ詭덣깍筢莭歭菍䍣蕍⭮꽭뭢봍\udb77躍덬댭୯멭䭭\ude0d鍠묍᭢讍魠ꁭ⍡끭䭯밭፮뮭\udb61릭ꍨ뻭魡끭孬뻍歬蘭筩萭ꭡ륭譭뎍鍫뎭퍡묍獬购㍮蝍ͨꄍ\ue36e\udf6d쭮뜭\uf377ꆭ䍮ꆍ卭봍䍢ꅍ譭띭\ueb6b묍\uf377릍魢믭덡덍\udb77蜍卬赭筯ꊭ鍫蛭荢\udfcd卭뒭歩뇍ͣ먭鍢벍썭訍譣밭ꍡ覍\ueb6b뇭⍣냭쭫믍\ueb6b늭ꭣ\udf0d䍢낍譣뻭뭡軭歩뱭ﭬ蜍퍷裍荮蚍䭢밍譣뫍쭡냭鍭\ude6d㍨蚭譬觍퍠袭덨뵍퍫蘍\uf377릭\ueb62謭\udb77몭筯뙍\uab6cꋍ᭣뻍譮벍쭢衍荬댭\udb6e딍据릭뭭꼍捩蓍ﭡ눭뭣벭⍣뇍덯녍孨舍捩ꊍ⭣ꋭ᭮뺍⭣茍ﭠ볍㭭뱭㭣뤭䍡衍孭꿍ꭣ뮭鍫\ude4d⍡농덡릍ﭫ\udf8d쭭ꇍ⍬낍捩눍⍬荭魫諭䍭꽭譮虭뭭뒍\ue36bꁍ쭮\udf8d獨语鍢땭쭡룍⭮뙍\ue377랭魷\udfcd\uf36b\udfad뭭똍荢밍㭣깭\ue360荍ͯ뇍\uf361ꈭ䭮넍쭡뵭\uf360낍\udb6d蠍ꭢ譭ﭭ륭䭨ꐍͨ茭썭譭፯냭᭩뵍᭯놭፯袍筯륭獨諍㍣裍譯뮭\ue360躍쭠몭\ue36e购፯ꋍ፬뮭뭨끍쭫뉍㭯詭卣ꃍ䭨똭譮讍䭭茍䍭虍季蜍\ue36d蕍ꍢ깭筭ꖍ쭠뚭퍬먭䭨賍止뭍荢뉍㭯벭卭躭뭡ꄍ쭬葍ୣ멍歮ꈭ뭬꿭ꍢ뷭孯\udfcd譬댭썢虭\udb6c늭\ue36dꂍ筢蕭\udb60趍\ueb6b菭䭯녍뭢軍ﭷ뒍쭡낍ͮ軍\uf36b뢍썫豭筣뮍\ue36b눍ୣ닭퍫豭捨듍퍮覭捯딍᭢꼭\ue36d녭᭨ꑭ\uab6f衭⍣놭\ue362譍덭謍孭躍ﭢ뷭᭯蘍㭨깭鍮맍⭬뵍쭫ꖭ\uf360낍獨蘍썡끍͢謭㭯詍\ue36b菭ͨ莭⭬룭ͭ뱍捣뀭㭣ꖭ鍫돭ͣ\udf8d⭬躍荡랭㍬붍鍡뜍⭡볭魭떍㭡読㍬蝍\uf36c\udf0dꍣ豍\ueb77褭䭣ꇭ\uf36dꗭ쭢꾍㍡뙭퍢蒍獣뀭썷뙭孯ꈭୡ뀭䭮葍卢밭썮蝭ꍣ諭᭭ꊭ뭡莭\ue36b돍歬蕭鍷뗭뭢꼭獨軭ͮ됭荢늍歩댭䭩ꄍ譮맭୯ꖭ譡褭뭬ꆭ썡릭\uab6e밭덮뎍뭮롭䍨볭孢訍썢돍筭꿭䭩詭\ueb6b꾍쭫\ude0d筮\udfadୡ蜍䭢训卣ꐍ\ue362跍⭣몭荢赍᭨裭ﭬ蛍鍡蠭᭯艍⍭붭\udb6b벭\ue361끍\uf360艭筣ꄭ퍡荭뭭虭\ue362\ude6d᭬词䭣軍荬딍\uab6f띍᭮끍ﭫꊍ㭯\ude6d쭬\udf8d孬댭歨띍ꍨ菭譣\udf6d⭢蟭筩訍卬语獢蓍卭넍⍨뇭止띭뭮蚍\ue36c딭덯꿭鍡볭譯莍筮蟍歬둭⍬ꇭ歨랭썠讍ꍣ諍䭭蓭䭩붍ꍭ躍\udb62뚍魮똍퍮릭季뜍⍢뱍筢ꂭ덣뚍歨趭ͩ뫭\ueb62ꀍ䍨땭썠虍덮뚍鍫虍獭譭季莭፬覍㍮蝭ꍮ넭뭣밭㍬\udfad卯茭据냭鍷둭덨뤭୯뜍ꍣ\udf4d⍬맍㍣꿍\ue362觍譬謭썢뉭쭭艍㭬蜍ꍭ蓭㍣뫭獣ꈭꍨ뫭筯蒍ꍯ蚍ୣꀭ荮\udf6d䍢농\ueb6c蠭ꭨꀭ፡ꄍ⍮딍譬訍ͭ蚍ͨ跍孨멍捭ꐍ譯蟭᭭뚍퍬룭\ue361봍卣訍⍬벭썫닍獨茍筭贍୨닍፮닭୭茍\udb62軍ꍯ觍፯茍ꍬ벍㍡赭卣袭୭닭୨녭뭢냍鍫먭썭벭덬茍筭룭쭢蠍ꍡ譭퍬ꗍ\uf362ꃭ\udb6c덍⍨뇍䍡믍덨ꅭ썮谭୮谍\udb60돭뭡\ude4d쭮谍\udb6d먍⍨렭鍫봭筨ꅍ㭯ꔭꭡꐍ㭡蘍\ue377蠍ꍬ꾍덢艭\udb61놭孮蘍㭡蓭썷뷭\uab6d覭荬覍덣艭\ueb61늍쭬뷭孡뮍\ueb6d똍荬ꑭ捨뵍鍭륭䍯\udf8d썡볍\ue377롍뭯茍ୡ봭卯赍ﭢ뛭䍮봭\udb77늍\ue36e깍\uf360뮭᭨꾍獭ꁭ㍯螭ꭨ녭ꍣ賭䍬뗍᭣륍卡녭ꍬ룍䍭ꇍꍢ词筭词卭ꂍ䭨ꀍ䭣끍덬뜭譣虍筢뱍鍢뒭獯뚍⭨ꊭﭠ먍卢뻭\ueb77묭獨밍䍭蚭፬趍㍮뢭ͮ녍ﭫ躍䍣貍㍯艍捬뵍뭮ꄍ⭬듭捣롭⍢낍鍷蜍뭣\udf2d鍡\udf6d\uf377둍䍬꼍獮녭\uab6e荭ꭣꂭ\udb60뤍獯蚍筨ꅍ୨냭䍨뭭㭨蕍ͬ띭据蟭\ueb6c낍썬뙭ͬ럭鍷ꁭ筬붍换먍뭯둍⍯萭荭롭።녭ͬ認፡롍⍡覍⭯賭ͩ댭뭬뚍筯貍᭯設ͯ语荠됍⍮댭퍠\ude0d\udb77褭ﭮ豍㍢觭\ueb6c랭썫ꋭ䭬蘍孡봍ﭷ蟭ﭮꂍꭡ뷍㍡荭퍮뎭\uab6c蘍䭨묍魷艭筢蕭퍫ꔭ㭬蚍쭭裍덣ꋍ\ueb62ꇍ\uab6e믍⍨ꋭ㍭롍쭷뇍⍨똭\uab6d뺍㍬똍\uab6e蘍䭭붭፯賍퍠뵍፣릍ୣꄭ⍣땍譯롭\ue377먍䭬褍ୡ蒍\ue362뒭⍣뇭䭨둍፬軭⍯语፮ꂭ筮莭捩덭\uf36c믍据謭፬뙭魬뚭᭣봭\ue360茍ﭫ깭\udb61똭䍮賭\uf377蓍譣끍᭨꽭䭢낭筬됭獭꿭卬띭ୣ蚭ﭮ뛭ﭬ딍㭬뫍\ue36d貍뭮詍쭷벭\udb77ꅍ㍯萭䭮讍卨觭歩뷍୯듭\ueb77댍荮릭͢넭䭮댭獩눭썭觍퍮諭䭬딭譢衭荮趭卢ꂍ筨蝭ﭫ륍譬눭䭢돭卨赍卯뒭썡\udf8d㍮ꐍ䭯設\udb61衭⍢购\ue361ꅍ獨読䭩蚭፣뜍鍫뛍䍢衭ꭨꗭ\uf361豭⭢닭쭫긍㍣먍⭯긍\udb6eꁭ\udb60묭\ue36cꖍ筮끍筬뙍ꭢꈭꍮ裍⍣듭獣넍ୣ觭\udb60軍፨衭쭢뢭뭬뫭쭢賭䭢꿭㭭뤭\udb62词孮뉭퍮ꂍ쭫뮍\ue377릍୮蓭⭮ꔭ⍨붭譢뜭퍠봍᭣듍⭮닭뭯艭᭨谭ꍣ蒭ͯꔭ魭ꗍ獨롭歬딍뭨躭ͬꊭ뭢趍썠듭㍬끍፡멭퍡裍筨넍ꍢ莍ꍬ뺍\udb60茭譯蕭筢衭正豭筣ꁍ荭뭍㭡뗍孬뷭鍡躭퍮딍덬ꆍ\ue36e蠍换몭᭩設\udb6d蕭荠뎍덯밍\udb60뜭᭢\ude0dﭬꃭ䭯\udf0d魫낭筮賭捩読ﭭ蠍䍭謭筮豭ﭢ蘍ﭫ닍䭨跭筯밍鍡衍ꍯ봭譮襍㍢ꁍ䭯衍䍣눍᭬赭ͭ\udf6d㭡\ude4d筭뜍ꭣ躭፮语魡몍譯뙍⍭됭썡뷭쭫ꐍ뭡뮭⭢뵭㭬뫍뭢ꆭꍢ딍卬릍\ueb6c녭鍷讍ͨ茍쭷萭ͭ몭።艭덯萭퍭蟍荫讍\udb6eꀭ⍨농㍢됍\uf36e\ude0d䭬\udf4dୡ菍㭣\udf0d፣꼍\uf377\udf0d譭ꗍͩ뚍ͭ蛍썷끭㍮닭덬褭뭡衭덨뀭\uf36d띭쭡軍筮묭뭮\udfcd䍢댭獬럭㭮뙍ꍬꋭ\ue36bꊭ魬認歨몭ꍨ舍卡땍孬묍鍮넍㭨衭\uab6d蟍쭢ꀭ筬뙍獣\udf4d\ue36c딍孨ꀭ獢멭୬덭\ueb6d늍㭯融㭡貍⍣词㍯ꊍ譯赍፭蠭\ueb62벭譣뎭ͣ늍獨뚭鍭믭歮놭獨믭\udb6d멍筩躍⍣믍\ue36e\udf2d换\ude4d换葍⍡ꂭ荠랭魠ꊍ퍷뵭፬넭㍡뮍譡ꑭ፮묍\udb6d艍ͣꈭ卮녭卡訍덣葍\udb6e詭ꍨꈭ孯\udf8d筮뜍\ueb60묭筮褭荭融㭬賍᭮蜭譡뒍㍬赭䍮뵭㍨넍뭢벍鍡뛭鍢ꊍ\ue36c뚍⭨둭獢눍鍢뮭ꭢ됍譯豍獢렍荠돭鍠꾍쭷蚭䭢謍㍯뚍獨눍獣냭።땍ﭭ詍荢뻍歬뺍⭣뻍㍣릭捭붍ꍬ꿍㭡뉍⍭詍\ueb77蚭䭢끭卣蔍獭莭孯꽍⍯맍덢裭孭训魷넍덯땍쭡띭᭩뚍፬덍ꍬ荭獭놭\uf36c둍㭯뮭⍬늭퍬虍荭ꅭ⍬뫭\uf377觭⭮ꄍ䭬菭荫덭歭냍孡뱍\ue377讍ꍮ뢍孨賍譨뭭㍭\udf2d㭡봭䍬묍\ue362ꈭ孡낍ꭨꗭ筩蓍뭮뤍鍬ꑭﭠ\udf8d譡螭⭢貭ꭣ롭\udb77詭ꍣ땍᭮詍卨ꁍ\ue36b뵭쭮\udfedͬ뛭ꍣ뭍ꍢ듭歬롭᭩ꄭ鍢뒍獢꿍荡軍\udb6bꂍͬ諍换蘭䍡렍荮蝍獮\udf0d덯菭⭨뭭㭬닭㍨\ude6d\udb6b軍᭩趍ͨ謍魮둭᭮茍䍯訍쭢몭换菭ꭢꇍ孯뒭㭣끍卭ꖍ譬됭捨똍獮뮭獩蘭ﭫꖍ\ue36b貭鍭댭⍯뎍譯谭୮ꑭ\uf36c꼍퍭냭\uab6eꅭ፯뫭ﭮ몭ꭡ닭⭨貭捣ꁍ୯読獭룭퍮뭭፬놭卮뛍歭맍㍬랍㭡ꐍ正ꄭ\uf377몭ꍨ녭።襭썬軍鍮莍歬ꊭ荮蔍썫뢍䍬뢍㍯覍ꍮꃍ㭭묭썢褭譬륭筣跍\ue361뎭䍢럭譯裭㭯蕍鍮뺭ﭫ뢍ꍢ蒭筢뱍ﭢ\udfcd뭢蛍鍫蓍ୡ떍䭬뺭止뵍㍡덍᭭봍ͮ멭᭭萭ﭠ뫍䍢貭鍭농獩\ude0d\uab6c렍\udb6d袍据蒭孡렍፣\ude6d筩軍ꍬ똍\uf36e賭፣ꗍ덡농썫蕭荭\udf4d፮ꀍ魮뤍୬붭譯ꄭ뭣\ude0dͩ蜍獬\udf8d㭬蠭荷돭\ueb6b딭ꍬ谍䍢뺍\uab6e댍换벭歨떍᭬融୨融\ue36e襭뭨뱍\ueb77뫍筭裍䍯듍ﭢ녍\ueb62뀍᭩녭⍡訍᭢莍\uf36c\ude6d魷뵍⍬螭\ueb6b룍⭡荍筩諭捬觍\udb77趭쭫뵍\ueb6d趭歨襭\ueb77蚍筢荍\uf360꼍썭\n戔㔙敔\ue523閴津邔ԥ辔씣\u0010\uf72b㫾쐫諳죫\ue2feﻫዳ\uf78b髼젫\u1afcוֹ竸ﺋ㫽\n뗉䉬떉퉠艩驠葉\uf260草뉡@Ὸ\ufffe\uefdf\ueff1錄Ὸ\uf5ff߲\uf69f鿽\uefff埸\uf41f㿼쐿쟲著柹\uf43f柽챿柿짿埸ﺿ뿳ﵟ⿳\ue19fῼṘ埽\ue59f忱웟忿쥿忿\ue53f㿼ﶟ埾憎뿼ﶟ\u17fd\uf8df쿽\uf71fퟲ쟟䟲쵿韻\u1f58ῳ\uf51f柹\uefbf忽첿柾\ufaff韰\nꪤᤫꫤ褫ꬄ섪턤⤫긤椴\u0010\ue93f迻ᖘ万\u1bf8阃㿸嘇\uea7f\uee06\ue93f⸇\ueb5f\uf606ᚸ뿻\n裺캡袺\udea2豚ᚣ詺뺣譺ﺢ"
        // 012: bipush 0
        // 013: istore 44
        // 015: dup
        // 016: invokevirtual java/lang/String.length ()I
        // 019: istore 41
        // 01b: sipush 8442
        // 01e: istore 45
        // 020: astore 40
        // 022: aload 40
        // 024: iload 44
        // 026: bipush 0
        // 027: istore 48
        // 029: invokevirtual java/lang/String.charAt (I)C
        // 02c: istore 46
        // 02e: aload 40
        // 030: iload 44
        // 032: bipush 1
        // 033: iadd
        // 034: dup
        // 035: iload 46
        // 037: iadd
        // 038: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 03b: invokevirtual java/lang/String.toCharArray ()[C
        // 03e: astore 47
        // 040: aload 47
        // 042: iload 48
        // 044: caload
        // 045: istore 49
        // 047: iload 48
        // 049: bipush 2
        // 04a: irem
        // 04b: ifne 068
        // 04e: aload 47
        // 050: iload 48
        // 052: iload 49
        // 054: bipush 5
        // 055: iushr
        // 056: iload 49
        // 058: bipush 11
        // 05a: ishl
        // 05b: ior
        // 05c: ldc_w 65535
        // 05f: iand
        // 060: iload 45
        // 062: ixor
        // 063: i2c
        // 064: castore
        // 065: goto 07f
        // 068: aload 47
        // 06a: iload 48
        // 06c: iload 49
        // 06e: bipush 5
        // 06f: ishl
        // 070: iload 49
        // 072: bipush 11
        // 074: iushr
        // 075: ior
        // 076: ldc_w 65535
        // 079: iand
        // 07a: iload 45
        // 07c: ixor
        // 07d: i2c
        // 07e: castore
        // 07f: iinc 48 1
        // 082: iload 48
        // 084: aload 47
        // 086: arraylength
        // 087: if_icmplt 040
        // 08a: aload 42
        // 08c: iload 43
        // 08e: new java/lang/String
        // 091: dup
        // 092: aload 47
        // 094: invokespecial java/lang/String.<init> ([C)V
        // 097: aastore
        // 098: iinc 43 1
        // 09b: iload 44
        // 09d: iload 46
        // 09f: iadd
        // 0a0: bipush 1
        // 0a1: iadd
        // 0a2: istore 44
        // 0a4: iload 44
        // 0a6: iload 41
        // 0a8: if_icmplt 022
        // 0ab: aload 42
        // 0ad: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bbb [Ljava/lang/String;
        // 0b0: aload 42
        // 0b2: arraylength
        // 0b3: anewarray 4
        // 0b6: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa [Ljava/lang/Object;
        // 0b9: bipush 0
        // 0ba: bipush 0
        // 0bb: ldc_w "\u0081lCÓ&ºøÎ}\u0097°\u0089Î[Ä\u0017TY\u009f\t\u008b¦¼L3b\u0097¥[À£µ\u0013Þ¡\u009eÃTëh³â\u008a/ü&\u0085XKÝXeåïañùò¬mDCno¼Óï\u0098\u001d8¸°\u009d%-É\u0084~±1Ë§\u008cn»Ù94\u0083ö}³Ã¸!\u008b·øl\u0086ë«_ÛK¬\u001c4 Ó\u000f\n©$\u0091\u007fÿ\u0007 \u0089)ûwÅ¡îLcJr¢£äÒq\t\u0090\u00adÉq|\u0084\u0012\u001cÉÊ¤\u0019û\u008fÍK:Èâö\u0081Á¿¦Ü¤\u0003\u0006\u00104\u0019\b\u0098M\u0003\"{l\u008aFk\u008bL«vl\u0014\u0018²Ú\f´\u0090îH¥\u0010\u0082hV}·\u008a\u0083ú\u0006ß1jL\u0099º«,¬Åe\u0005×Mý#\u000e*§ÏN(ÌyGò\u008b\n*\u0011?¹\u0004>\u0095|^l×±\u00adr=\u009ew\u0099\u0081kFÁl'¢|:}\u0018Â¾Ýùm\u0085\u0091\b#):ë\u0005\u0085¢Éb²\u0006¢üYó¬ô\u0013ÎZíµ\u0098hOwN%Î²K6JN\u00ad\u0087Üî_þþ\u0011\u007f¦\u0085\u0087º\u009a±¬îB\u0094\u0092\\ó¢\u008d³;óÊËQk\u0085p¢3\u008dÑÓXYjõ(Kßë\n\u009e\u00154Äp9u\u001a\u001e$ÄNÇ«L\u001eß\u009ebÏ\u009fi\u009c¶MIpÀ;\u0086Â{ií;\u001f\u001d«f I\u009b#49Gmf\u0014µ\u0097£\u0000%r\u0006X \"2!¶\u0089Ô÷¨¿<\u0096:\bêS\u0015ôÛuwK\u0016]Ô\u0011\u000f\u0016Y'\u0099¿ìÚ|\u0087\u000fÌê@¹¦\u009cñô_Ü=\u0091¦Ï\r)\u0004\u0003\u0011 Îi\u009a'ú¨\u009b¡«²¡\u000fÝñ\u0089K\u009fz\u009a»b \u0014\u009bHm\u00978Õ{þD¾t\u0016Ù\f\u008eKOÂ{\u001f\u0087(x?ÉaÎ*µ\u0017\u0083 B\u001d^Yc\u000bËlGÐ\u0005«^kLÏàe\u000b?\u0018\u0086\u0017\u0004/tMP\u0093Ë#\u0086Wc~]V8Ý\u0091:º!¼\u0000\u0006èæk¦hSâT\u008dð\u0083}¼é`ý.½ÌØi§ä°\u009d\u009e·t 8«\u0014´ì ¿E#ôWÓU'}Ñþñf\u0090nÌ©n\u009b@\bËÃ®Úw®@Û\u0092\u0013\u00968f\u008e\u0092j, \u001eQ§õ\u0017 G²t\b\u0081ê¯\u0092~ÆzÈ³\u001aÔ\u00018¹õ|\u008eÃêv\u0082»!¸?ùO5*\u001eóç\u009b¶\u0099\u008c¤ábþ\u001bSö&\u009eÁKt\u0088\rUåR6+Õ)T\u009at\u0085\u0088#°U7ÿ§\u001f¥O\u001d\u0014-ßµ#\u0098¨|Ìùßx\u000b\u001a.e:û?\tRý`)\u008a=h\u00835+\u009c+OÇ$m\u0090\u001a?\u0089ó\u001aGÌµ\u0005Á\u0013S.¬È\u0093\u007f9Ô\u0002þ\u0001g\u000f\u0087ê\u0092dx6oæ¿5\u009d[±/\u0091\u008e³@»\u0004\u0097¹»P\u0088ß=aÏQÔ\fÍ\u0092\u0083\t²²Äª°Ôçjí¨\u008e\u0080E\u009cE\u009bG»?ÐUÂ}\nj£o\u0092ß}ál//æ\u009fê¹¯6\n\u0099C¿ÈÆ\u001e\u0005¬\u0094ÍÛU#\u00ad\u009aPW±\u000f[û\u0006´ `Ø]\u0013\u0012\u001døA÷N<\u0099¦Ç~\u001ad\"å\u0081\u009aú4éÕc\u0017)ü\u009dî_oWø\u0088\u008a\u0001GÎÅ Cn4LôU\u0080\u0097\u0018\u000b´sy«n~!hðF³4>¡9ÊU\u0097\u009at³@\u001f\u0001d8\u0090øáks8\u000eC?}ÃÑk{ãËj\u0011ùÝ\u0093ì\u009fD½\u0004/\u0094mB\u0004Æ²,Åxy0\u0017\u009c%6Z\u0001º\u009bd«ß\u000b\u0082ú/r\u0099c\u0010øÈä#`ÄØ\t\u001eÝ\u001e\u008a8\u0094½ìùæÓbæ©´j\u001f°~\u0086\u008cfßÀ\u0015ÍqÓ\u000e\u0082Øb?ñH\u0007ì\u008fjÇ\u0091\u008d\u0099cAP\u0019\u0013\u00966¨;\u0094g»5É¥?ëO¸Ãt=\u008b\u0001ôÊÌ\u000bí-D|Cî¿´3@¹²SïÕø\u0005lm\u001d\u0012 \u0013|âKf`^\u00905\u0089I\u0011\u009d`\u0018È-õ#e\u0019ýÑ*Ï~vËÿ°ÖO\u009bÙ6\u0089Úµ\u0016\u0086>Îý*\u0098;\u009d\u0000ß:\u0016>\u0017'\u0007ñ@jR\u0003§Jt$êâ¤®ðºz¿\u0000k¨ãUfÈ*ãgô\u0013\u001eM\u0018|\u0013©9¹PSI\u0007÷C+°\n1`²¥×\u0086 i3\u0012ÇmÝ:f\u0080r\u0094\u009eðjËjèÏæ¥@¥\u007f\b#÷ë\u001ey\u001a\u009d%pN\u0016F,\u009a8\u009f:§nàlÖèUS#Åb§²«$\u0016lçv¸EF\u008dÚwÀcñ=ï¾\u008b» \u0012Ït»YTí'Ì¦y<\u0003]>4\u008b#¶u,ø¼l\u008c\u001a\u0093a¹a@Z±\u00987\"»L\u0091M{\u0005\u0085\u001fÙ¸@\u001e\u007f\u0005\u0019ñzõlX@´Ê}\u001fÅV\u0007\u001b:¦øýóv ¥\u0090\u0001.\u000b\u0080\u0012B@Î\u0018Ö¥!\u0092uiP/\u0013Þ!â_ò\u0018\u0019\b¼Û\u0097ÉÍ\u0019¾\u008dzÍ\fØ\u007f\u0085\u000b¼.Ö#dâ1J\u0095E\u0084Ã_¡¬.\u0087?±\u0017Húã\u0016º±â \u001e[9Äk6A5RÂ{×¬rÒþS<}Ñç\u0095\u0097 ºéÖy\f\u0087\u001d,\rG\u00041\u00058¨²Ö5û-§l\u0007ò`Lö\u00ad\u0084Wÿã\u0081à]\u007fËwóáVH\u0000\f\u008dLñI\u00187\u0082\u0005\"Iá|\u0086\u0097\u000eþí\u008b1. Ý\u0094\u0083·\u001d\u0089y²\u001d\u0091\u0091,zÒO\u0017\u000fÃ¯\u0086qI\u0019KÀ\u0016õ\u0086cK({\f\u008c\u0092õ§\u009dÆ\u001bvb\u001c¡¨\u009füÿ¢«\u009f\u0017\u0015òùÈÏj\u00980\u0092g¤o°²Ë\u0089\u001b%$iy¯\u009e.N\u008að\u000bo\u008f0#}\n|ñ§\\\u0092K\u0083df°;x5fAÆ\u0080¾\u001b~#&î\u0086\u0085m`8$íâÈÉ$³j\u0081ö×z¬tÁAYvZat_v\u0017\u009d\u0081¼Æuë®ÚìÕàìÈ§\u0016Ô\"\u00adí|$¢\u001bÇXðtÅ\u0089PMh\tsú·[\u0087Ä6\u0006æ\u001e}\u00162\u0012<\u0081lï1\u0090\u0099&ã`AÓ\u0089\nd\r¤\u0018Pßì\u0010Y\u0001ÛY\u0086\u0011.×´\u008d\u008cÅ\u0003l\u0002Ç¯\u0019º\u0089\u00157³\u0012Ã¿1©\u0005üÕì¸û[´§\u009a\"Q\u0092}\u0091äÄ \u008f{àæ\u0098t¦\u0099\týµ\u0086\u001c%º¬>\u009b\u0085²³\u0096¤\u008a[©½¤¤à\u0015Ày28\u0006îÚÀ\u0097¾ëó ¦? 8'20?÷D«\u001eGæ\toé+Q×eQ\u0002û\u009eÌê·xü~QzO¸Æ\u0014\u009e*üè\rßaÁý&\u0014í\u0095=04\bò"
        // 0be: ldc_w "ISO-8859-1"
        // 0c1: sipush 471
        // 0c4: newarray 10
        // 0c6: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bba [I
        // 0c9: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
        // 0cc: dup_x1
        // 0cd: swap
        // 0ce: dup_x1
        // 0cf: baload
        // 0d0: sipush 255
        // 0d3: iand
        // 0d4: bipush 24
        // 0d6: ishl
        // 0d7: dup_x2
        // 0d8: pop
        // 0d9: dup2
        // 0da: bipush 1
        // 0db: iadd
        // 0dc: baload
        // 0dd: sipush 255
        // 0e0: iand
        // 0e1: bipush 16
        // 0e3: ishl
        // 0e4: dup_x2
        // 0e5: pop
        // 0e6: dup2
        // 0e7: bipush 2
        // 0e8: iadd
        // 0e9: baload
        // 0ea: sipush 255
        // 0ed: iand
        // 0ee: bipush 8
        // 0f0: ishl
        // 0f1: dup_x2
        // 0f2: pop
        // 0f3: dup2
        // 0f4: bipush 3
        // 0f5: iadd
        // 0f6: baload
        // 0f7: sipush 255
        // 0fa: iand
        // 0fb: dup_x2
        // 0fc: pop
        // 0fd: dup2_x2
        // 0fe: pop2
        // 0ff: ior
        // 100: dup_x2
        // 101: pop
        // 102: dup2_x2
        // 103: pop2
        // 104: ior
        // 105: dup_x2
        // 106: pop
        // 107: dup2_x2
        // 108: pop2
        // 109: ior
        // 10a: dup2_x2
        // 10b: pop2
        // 10c: dup_x2
        // 10d: pop
        // 10e: dup_x1
        // 10f: swap
        // 110: ldc_w 1857663586
        // 113: ixor
        // 114: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bba [I
        // 117: dup_x2
        // 118: pop
        // 119: iastore
        // 11a: bipush 1
        // 11b: iadd
        // 11c: dup_x2
        // 11d: pop
        // 11e: swap
        // 11f: bipush 4
        // 120: iadd
        // 121: swap
        // 122: dup2
        // 123: arraylength
        // 124: if_icmplt 0cc
        // 127: pop2
        // 128: pop
        // 129: ldc_w 1851384974
        // 12c: iload 50
        // 12e: ldc_w -1107044591
        // 131: ixor
        // 132: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 135: anewarray 43
        // 138: astore 16
        // 13a: bipush 0
        // 13b: istore 20
        // 13d: ldc_w 52319
        // 140: iload 50
        // 142: ldc_w -902905165
        // 145: ixor
        // 146: ldc 35023
        // 148: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 14b: dup
        // 14c: astore 19
        // 14e: invokevirtual java/lang/String.length ()I
        // 151: istore 21
        // 153: ldc_w 1851384973
        // 156: iload 50
        // 158: ldc_w -1526032109
        // 15b: ixor
        // 15c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 15f: istore 18
        // 161: bipush -1
        // 162: istore 17
        // 164: iinc 17 1
        // 167: aload 19
        // 169: iload 17
        // 16b: dup
        // 16c: iload 18
        // 16e: iadd
        // 16f: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 172: bipush -1
        // 173: goto 1f9
        // 176: aload 16
        // 178: swap
        // 179: iload 20
        // 17b: iinc 20 1
        // 17e: swap
        // 17f: aastore
        // 180: iload 17
        // 182: iload 18
        // 184: iadd
        // 185: dup
        // 186: istore 17
        // 188: iload 21
        // 18a: if_icmpge 199
        // 18d: aload 19
        // 18f: iload 17
        // 191: invokevirtual java/lang/String.charAt (I)C
        // 194: istore 18
        // 196: goto 164
        // 199: ldc_w 65009
        // 19c: iload 50
        // 19e: ldc_w 245426139
        // 1a1: ixor
        // 1a2: ldc_w 35022
        // 1a5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 1a8: dup
        // 1a9: astore 19
        // 1ab: invokevirtual java/lang/String.length ()I
        // 1ae: istore 21
        // 1b0: ldc_w 1851384972
        // 1b3: iload 50
        // 1b5: ldc_w 313001304
        // 1b8: ixor
        // 1b9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1bc: istore 18
        // 1be: bipush -1
        // 1bf: istore 17
        // 1c1: iinc 17 1
        // 1c4: aload 19
        // 1c6: iload 17
        // 1c8: dup
        // 1c9: iload 18
        // 1cb: iadd
        // 1cc: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 1cf: bipush 0
        // 1d0: goto 1f9
        // 1d3: aload 16
        // 1d5: swap
        // 1d6: iload 20
        // 1d8: iinc 20 1
        // 1db: swap
        // 1dc: aastore
        // 1dd: iload 17
        // 1df: iload 18
        // 1e1: iadd
        // 1e2: dup
        // 1e3: istore 17
        // 1e5: iload 21
        // 1e7: if_icmpge 1f6
        // 1ea: aload 19
        // 1ec: iload 17
        // 1ee: invokevirtual java/lang/String.charAt (I)C
        // 1f1: istore 18
        // 1f3: goto 1c1
        // 1f6: goto 2d8
        // 1f9: swap
        // 1fa: invokevirtual java/lang/String.toCharArray ()[C
        // 1fd: dup
        // 1fe: arraylength
        // 1ff: swap
        // 200: bipush 0
        // 201: istore 22
        // 203: swap
        // 204: dup_x1
        // 205: bipush 1
        // 206: if_icmpgt 2af
        // 209: dup
        // 20a: iload 22
        // 20c: dup2
        // 20d: caload
        // 20e: iload 22
        // 210: ldc_w 1851384963
        // 213: iload 50
        // 215: ldc_w -2063164465
        // 218: ixor
        // 219: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 21c: irem
        // 21d: tableswitch 118 0 5 39 43 58 73 88 103
        // 244: bipush 2
        // 245: goto 29f
        // 248: ldc_w 1851384962
        // 24b: iload 50
        // 24d: ldc_w -1158318370
        // 250: ixor
        // 251: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 254: goto 29f
        // 257: ldc_w 1851384961
        // 25a: iload 50
        // 25c: ldc_w -1107020957
        // 25f: ixor
        // 260: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 263: goto 29f
        // 266: ldc_w 1851384960
        // 269: iload 50
        // 26b: ldc_w -982024271
        // 26e: ixor
        // 26f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 272: goto 29f
        // 275: ldc_w 1851384967
        // 278: iload 50
        // 27a: ldc_w -1156315433
        // 27d: ixor
        // 27e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 281: goto 29f
        // 284: ldc_w 1851384966
        // 287: iload 50
        // 289: ldc_w 1710982312
        // 28c: ixor
        // 28d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 290: goto 29f
        // 293: ldc_w 1851384965
        // 296: iload 50
        // 298: ldc_w 2042909812
        // 29b: ixor
        // 29c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 29f: ixor
        // 2a0: i2c
        // 2a1: castore
        // 2a2: iinc 22 1
        // 2a5: swap
        // 2a6: dup_x1
        // 2a7: ifne 2af
        // 2aa: dup2
        // 2ab: swap
        // 2ac: goto 20c
        // 2af: swap
        // 2b0: dup_x1
        // 2b1: iload 22
        // 2b3: if_icmpgt 209
        // 2b6: new java/lang/String
        // 2b9: dup_x1
        // 2ba: swap
        // 2bb: invokespecial java/lang/String.<init> ([C)V
        // 2be: invokevirtual java/lang/String.intern ()Ljava/lang/String;
        // 2c1: swap
        // 2c2: pop
        // 2c3: swap
        // 2c4: tableswitch -334 0 0 -241
        // 2d8: ldc2_w 9223040263449150829
        // 2db: lstore 8
        // 2dd: ldc_w 1851384964
        // 2e0: iload 50
        // 2e2: ldc_w 794949826
        // 2e5: ixor
        // 2e6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2e9: newarray 11
        // 2eb: astore 14
        // 2ed: bipush 0
        // 2ee: istore 11
        // 2f0: sipush 18154
        // 2f3: iload 50
        // 2f5: ldc_w -282017232
        // 2f8: ixor
        // 2f9: ldc_w 35021
        // 2fc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 2ff: dup
        // 300: astore 12
        // 302: invokevirtual java/lang/String.length ()I
        // 305: istore 13
        // 307: bipush 0
        // 308: istore 10
        // 30a: aload 12
        // 30c: iload 10
        // 30e: iinc 10 8
        // 311: iload 10
        // 313: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 316: sipush 19487
        // 319: iload 50
        // 31b: ldc_w 855290906
        // 31e: ixor
        // 31f: ldc_w 35020
        // 322: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 325: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
        // 328: astore 15
        // 32a: aload 14
        // 32c: iload 11
        // 32e: iinc 11 1
        // 331: aload 15
        // 333: bipush 0
        // 334: baload
        // 335: i2l
        // 336: ldc2_w 255
        // 339: land
        // 33a: ldc_w 1851384955
        // 33d: iload 50
        // 33f: ldc_w -277085216
        // 342: ixor
        // 343: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 346: lshl
        // 347: aload 15
        // 349: bipush 1
        // 34a: baload
        // 34b: i2l
        // 34c: ldc2_w 255
        // 34f: land
        // 350: ldc_w 1851384954
        // 353: iload 50
        // 355: ldc_w -278598809
        // 358: ixor
        // 359: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 35c: lshl
        // 35d: lor
        // 35e: aload 15
        // 360: bipush 2
        // 361: baload
        // 362: i2l
        // 363: ldc2_w 255
        // 366: land
        // 367: ldc_w 1851384953
        // 36a: iload 50
        // 36c: ldc_w -2010696361
        // 36f: ixor
        // 370: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 373: lshl
        // 374: lor
        // 375: aload 15
        // 377: bipush 3
        // 378: baload
        // 379: i2l
        // 37a: ldc2_w 255
        // 37d: land
        // 37e: ldc_w 1851384952
        // 381: iload 50
        // 383: ldc_w -46737921
        // 386: ixor
        // 387: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 38a: lshl
        // 38b: lor
        // 38c: aload 15
        // 38e: bipush 4
        // 38f: baload
        // 390: i2l
        // 391: ldc2_w 255
        // 394: land
        // 395: ldc_w 1851384959
        // 398: iload 50
        // 39a: ldc_w -2084805827
        // 39d: ixor
        // 39e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3a1: lshl
        // 3a2: lor
        // 3a3: aload 15
        // 3a5: bipush 5
        // 3a6: baload
        // 3a7: i2l
        // 3a8: ldc2_w 255
        // 3ab: land
        // 3ac: ldc_w 1851384958
        // 3af: iload 50
        // 3b1: ldc_w 853774313
        // 3b4: ixor
        // 3b5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3b8: lshl
        // 3b9: lor
        // 3ba: aload 15
        // 3bc: ldc_w 1851384957
        // 3bf: iload 50
        // 3c1: ldc_w -1849798115
        // 3c4: ixor
        // 3c5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3c8: baload
        // 3c9: i2l
        // 3ca: ldc2_w 255
        // 3cd: land
        // 3ce: ldc_w 1851384956
        // 3d1: iload 50
        // 3d3: ldc_w -25565040
        // 3d6: ixor
        // 3d7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3da: lshl
        // 3db: lor
        // 3dc: aload 15
        // 3de: ldc_w 1851384947
        // 3e1: iload 50
        // 3e3: ldc_w 1432927346
        // 3e6: ixor
        // 3e7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3ea: baload
        // 3eb: i2l
        // 3ec: ldc2_w 255
        // 3ef: land
        // 3f0: lor
        // 3f1: bipush -1
        // 3f2: goto 524
        // 3f5: lastore
        // 3f6: iload 10
        // 3f8: iload 13
        // 3fa: if_icmplt 30a
        // 3fd: ldc_w 50854
        // 400: iload 50
        // 402: ldc_w -1119764705
        // 405: ixor
        // 406: ldc_w 35019
        // 409: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 40c: dup
        // 40d: astore 12
        // 40f: invokevirtual java/lang/String.length ()I
        // 412: istore 13
        // 414: bipush 0
        // 415: istore 10
        // 417: aload 12
        // 419: iload 10
        // 41b: iinc 10 8
        // 41e: iload 10
        // 420: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 423: ldc_w 57497
        // 426: iload 50
        // 428: ldc_w -1458641204
        // 42b: ixor
        // 42c: ldc_w 35018
        // 42f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 432: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
        // 435: astore 15
        // 437: aload 14
        // 439: iload 11
        // 43b: iinc 11 1
        // 43e: aload 15
        // 440: bipush 0
        // 441: baload
        // 442: i2l
        // 443: ldc2_w 255
        // 446: land
        // 447: ldc_w 1851384946
        // 44a: iload 50
        // 44c: ldc_w -2070452486
        // 44f: ixor
        // 450: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 453: lshl
        // 454: aload 15
        // 456: bipush 1
        // 457: baload
        // 458: i2l
        // 459: ldc2_w 255
        // 45c: land
        // 45d: ldc_w 1851384945
        // 460: iload 50
        // 462: ldc_w 1516930751
        // 465: ixor
        // 466: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 469: lshl
        // 46a: lor
        // 46b: aload 15
        // 46d: bipush 2
        // 46e: baload
        // 46f: i2l
        // 470: ldc2_w 255
        // 473: land
        // 474: ldc_w 1851384944
        // 477: iload 50
        // 479: ldc_w 1348396382
        // 47c: ixor
        // 47d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 480: lshl
        // 481: lor
        // 482: aload 15
        // 484: bipush 3
        // 485: baload
        // 486: i2l
        // 487: ldc2_w 255
        // 48a: land
        // 48b: ldc_w 1851384951
        // 48e: iload 50
        // 490: ldc_w -418937922
        // 493: ixor
        // 494: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 497: lshl
        // 498: lor
        // 499: aload 15
        // 49b: bipush 4
        // 49c: baload
        // 49d: i2l
        // 49e: ldc2_w 255
        // 4a1: land
        // 4a2: ldc_w 1851384950
        // 4a5: iload 50
        // 4a7: ldc_w 1033888335
        // 4aa: ixor
        // 4ab: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4ae: lshl
        // 4af: lor
        // 4b0: aload 15
        // 4b2: bipush 5
        // 4b3: baload
        // 4b4: i2l
        // 4b5: ldc2_w 255
        // 4b8: land
        // 4b9: ldc_w 1851384949
        // 4bc: iload 50
        // 4be: ldc_w 1620237835
        // 4c1: ixor
        // 4c2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4c5: lshl
        // 4c6: lor
        // 4c7: aload 15
        // 4c9: ldc_w 1851384948
        // 4cc: iload 50
        // 4ce: ldc_w 1111994854
        // 4d1: ixor
        // 4d2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4d5: baload
        // 4d6: i2l
        // 4d7: ldc2_w 255
        // 4da: land
        // 4db: ldc_w 1851384939
        // 4de: iload 50
        // 4e0: ldc_w -372220389
        // 4e3: ixor
        // 4e4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4e7: lshl
        // 4e8: lor
        // 4e9: aload 15
        // 4eb: ldc_w 1851384938
        // 4ee: iload 50
        // 4f0: ldc_w -1956977570
        // 4f3: ixor
        // 4f4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 4f7: baload
        // 4f8: i2l
        // 4f9: ldc2_w 255
        // 4fc: land
        // 4fd: lor
        // 4fe: bipush 0
        // 4ff: goto 524
        // 502: lastore
        // 503: iload 10
        // 505: iload 13
        // 507: if_icmplt 417
        // 50a: aload 14
        // 50c: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aa [J
        // 50f: ldc_w 1851384937
        // 512: iload 50
        // 514: ldc_w -1132491885
        // 517: ixor
        // 518: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 51b: anewarray 211
        // 51e: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aab [Ljava/lang/Integer;
        // 521: goto 53c
        // 524: dup_x2
        // 525: pop
        // 526: lload 8
        // 528: lxor
        // 529: dup2_x1
        // 52a: pop2
        // 52b: tableswitch -310 0 0 -41
        // 53c: ldc2_w 718810432233903423
        // 53f: lstore 0
        // 540: ldc_w 1851384936
        // 543: iload 50
        // 545: ldc_w -1652929964
        // 548: ixor
        // 549: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 54c: newarray 11
        // 54e: astore 6
        // 550: bipush 0
        // 551: istore 3
        // 552: ldc_w 47717
        // 555: iload 50
        // 557: ldc_w 1629268661
        // 55a: ixor
        // 55b: ldc_w 35017
        // 55e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 561: dup
        // 562: astore 4
        // 564: invokevirtual java/lang/String.length ()I
        // 567: istore 5
        // 569: bipush 0
        // 56a: istore 2
        // 56b: aload 4
        // 56d: iload 2
        // 56e: iinc 2 8
        // 571: iload 2
        // 572: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 575: ldc_w 45258
        // 578: iload 50
        // 57a: ldc_w 1074170776
        // 57d: ixor
        // 57e: ldc_w 35016
        // 581: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 584: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
        // 587: astore 7
        // 589: aload 6
        // 58b: iload 3
        // 58c: iinc 3 1
        // 58f: aload 7
        // 591: bipush 0
        // 592: baload
        // 593: i2l
        // 594: ldc2_w 255
        // 597: land
        // 598: ldc_w 1851384943
        // 59b: iload 50
        // 59d: ldc_w -1879112009
        // 5a0: ixor
        // 5a1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5a4: lshl
        // 5a5: aload 7
        // 5a7: bipush 1
        // 5a8: baload
        // 5a9: i2l
        // 5aa: ldc2_w 255
        // 5ad: land
        // 5ae: ldc_w 1851384942
        // 5b1: iload 50
        // 5b3: ldc_w 1437198356
        // 5b6: ixor
        // 5b7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5ba: lshl
        // 5bb: lor
        // 5bc: aload 7
        // 5be: bipush 2
        // 5bf: baload
        // 5c0: i2l
        // 5c1: ldc2_w 255
        // 5c4: land
        // 5c5: ldc_w 1851384941
        // 5c8: iload 50
        // 5ca: ldc_w 1905335524
        // 5cd: ixor
        // 5ce: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5d1: lshl
        // 5d2: lor
        // 5d3: aload 7
        // 5d5: bipush 3
        // 5d6: baload
        // 5d7: i2l
        // 5d8: ldc2_w 255
        // 5db: land
        // 5dc: ldc_w 1851384940
        // 5df: iload 50
        // 5e1: ldc_w -913486069
        // 5e4: ixor
        // 5e5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5e8: lshl
        // 5e9: lor
        // 5ea: aload 7
        // 5ec: bipush 4
        // 5ed: baload
        // 5ee: i2l
        // 5ef: ldc2_w 255
        // 5f2: land
        // 5f3: ldc_w 1851384931
        // 5f6: iload 50
        // 5f8: ldc_w -1288439084
        // 5fb: ixor
        // 5fc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 5ff: lshl
        // 600: lor
        // 601: aload 7
        // 603: bipush 5
        // 604: baload
        // 605: i2l
        // 606: ldc2_w 255
        // 609: land
        // 60a: ldc_w 1851384930
        // 60d: iload 50
        // 60f: ldc_w -376743595
        // 612: ixor
        // 613: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 616: lshl
        // 617: lor
        // 618: aload 7
        // 61a: ldc_w 1851384929
        // 61d: iload 50
        // 61f: ldc_w 477363991
        // 622: ixor
        // 623: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 626: baload
        // 627: i2l
        // 628: ldc2_w 255
        // 62b: land
        // 62c: ldc_w 1851384928
        // 62f: iload 50
        // 631: ldc_w -1832034668
        // 634: ixor
        // 635: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 638: lshl
        // 639: lor
        // 63a: aload 7
        // 63c: ldc_w 1851384935
        // 63f: iload 50
        // 641: ldc_w 272479065
        // 644: ixor
        // 645: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 648: baload
        // 649: i2l
        // 64a: ldc2_w 255
        // 64d: land
        // 64e: lor
        // 64f: bipush -1
        // 650: goto 77c
        // 653: lastore
        // 654: iload 2
        // 655: iload 5
        // 657: if_icmplt 56b
        // 65a: ldc_w 55171
        // 65d: iload 50
        // 65f: ldc_w 224190144
        // 662: ixor
        // 663: ldc_w 35015
        // 666: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 669: dup
        // 66a: astore 4
        // 66c: invokevirtual java/lang/String.length ()I
        // 66f: istore 5
        // 671: bipush 0
        // 672: istore 2
        // 673: aload 4
        // 675: iload 2
        // 676: iinc 2 8
        // 679: iload 2
        // 67a: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 67d: ldc_w 48766
        // 680: iload 50
        // 682: ldc_w 2141502794
        // 685: ixor
        // 686: ldc_w 35014
        // 689: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abaa (CIC)Ljava/lang/String;
        // 68c: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
        // 68f: astore 7
        // 691: aload 6
        // 693: iload 3
        // 694: iinc 3 1
        // 697: aload 7
        // 699: bipush 0
        // 69a: baload
        // 69b: i2l
        // 69c: ldc2_w 255
        // 69f: land
        // 6a0: ldc_w 1851384934
        // 6a3: iload 50
        // 6a5: ldc_w 1101003705
        // 6a8: ixor
        // 6a9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 6ac: lshl
        // 6ad: aload 7
        // 6af: bipush 1
        // 6b0: baload
        // 6b1: i2l
        // 6b2: ldc2_w 255
        // 6b5: land
        // 6b6: ldc_w 1851384933
        // 6b9: iload 50
        // 6bb: ldc_w 630183456
        // 6be: ixor
        // 6bf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 6c2: lshl
        // 6c3: lor
        // 6c4: aload 7
        // 6c6: bipush 2
        // 6c7: baload
        // 6c8: i2l
        // 6c9: ldc2_w 255
        // 6cc: land
        // 6cd: ldc_w 1851384932
        // 6d0: iload 50
        // 6d2: ldc_w 867443499
        // 6d5: ixor
        // 6d6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 6d9: lshl
        // 6da: lor
        // 6db: aload 7
        // 6dd: bipush 3
        // 6de: baload
        // 6df: i2l
        // 6e0: ldc2_w 255
        // 6e3: land
        // 6e4: ldc_w 1851384923
        // 6e7: iload 50
        // 6e9: ldc_w -1466692091
        // 6ec: ixor
        // 6ed: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 6f0: lshl
        // 6f1: lor
        // 6f2: aload 7
        // 6f4: bipush 4
        // 6f5: baload
        // 6f6: i2l
        // 6f7: ldc2_w 255
        // 6fa: land
        // 6fb: ldc_w 1851384922
        // 6fe: iload 50
        // 700: ldc_w -2065504302
        // 703: ixor
        // 704: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 707: lshl
        // 708: lor
        // 709: aload 7
        // 70b: bipush 5
        // 70c: baload
        // 70d: i2l
        // 70e: ldc2_w 255
        // 711: land
        // 712: ldc_w 1851384921
        // 715: iload 50
        // 717: ldc_w 1311969187
        // 71a: ixor
        // 71b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 71e: lshl
        // 71f: lor
        // 720: aload 7
        // 722: ldc_w 1851384920
        // 725: iload 50
        // 727: ldc_w 1546622614
        // 72a: ixor
        // 72b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 72e: baload
        // 72f: i2l
        // 730: ldc2_w 255
        // 733: land
        // 734: ldc_w 1851384927
        // 737: iload 50
        // 739: ldc_w 303674081
        // 73c: ixor
        // 73d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 740: lshl
        // 741: lor
        // 742: aload 7
        // 744: ldc_w 1851384926
        // 747: iload 50
        // 749: ldc_w -467576599
        // 74c: ixor
        // 74d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 750: baload
        // 751: i2l
        // 752: ldc2_w 255
        // 755: land
        // 756: lor
        // 757: bipush 0
        // 758: goto 77c
        // 75b: lastore
        // 75c: iload 2
        // 75d: iload 5
        // 75f: if_icmplt 673
        // 762: aload 6
        // 764: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.a [J
        // 767: ldc_w 1851384925
        // 76a: iload 50
        // 76c: ldc_w 529096416
        // 76f: ixor
        // 770: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 773: anewarray 70
        // 776: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab [Ljava/lang/Long;
        // 779: goto 794
        // 77c: dup_x2
        // 77d: pop
        // 77e: lload 0
        // 77f: lxor
        // 780: dup2_x1
        // 781: pop2
        // 782: tableswitch -303 0 0 -39
        // 794: ldc_w 1851384924
        // 797: iload 50
        // 799: ldc_w -382599077
        // 79c: ixor
        // 79d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 7a0: ldc2_w 593086031347283621
        // 7a3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 7a6: anewarray 43
        // 7a9: astore 38
        // 7ab: ldc_w 1851384915
        // 7ae: iload 50
        // 7b0: ldc_w 2043638183
        // 7b3: ixor
        // 7b4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 7b7: bipush 0
        // 7b8: istore 36
        // 7ba: ldc2_w 2410131653072361390
        // 7bd: aload 16
        // 7bf: bipush 3
        // 7c0: aaload
        // 7c1: dup
        // 7c2: astore 35
        // 7c4: invokevirtual java/lang/String.length ()I
        // 7c7: istore 37
        // 7c9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 7cc: istore 34
        // 7ce: bipush -1
        // 7cf: istore 33
        // 7d1: iinc 33 1
        // 7d4: aload 35
        // 7d6: iload 33
        // 7d8: dup
        // 7d9: iload 34
        // 7db: iadd
        // 7dc: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 7df: bipush -1
        // 7e0: goto 87e
        // 7e3: aload 38
        // 7e5: swap
        // 7e6: iload 36
        // 7e8: iinc 36 1
        // 7eb: swap
        // 7ec: aastore
        // 7ed: iload 33
        // 7ef: iload 34
        // 7f1: iadd
        // 7f2: dup
        // 7f3: istore 33
        // 7f5: iload 37
        // 7f7: if_icmpge 806
        // 7fa: aload 35
        // 7fc: iload 33
        // 7fe: invokevirtual java/lang/String.charAt (I)C
        // 801: istore 34
        // 803: goto 7d1
        // 806: aload 16
        // 808: bipush 2
        // 809: aaload
        // 80a: dup
        // 80b: astore 35
        // 80d: invokevirtual java/lang/String.length ()I
        // 810: istore 37
        // 812: ldc_w 1851384914
        // 815: iload 50
        // 817: ldc_w -1080214733
        // 81a: ixor
        // 81b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 81e: ldc2_w 4942278111465820305
        // 821: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 824: istore 34
        // 826: bipush -1
        // 827: istore 33
        // 829: iinc 33 1
        // 82c: aload 35
        // 82e: iload 33
        // 830: dup
        // 831: iload 34
        // 833: iadd
        // 834: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 837: bipush 0
        // 838: goto 87e
        // 83b: aload 38
        // 83d: swap
        // 83e: iload 36
        // 840: iinc 36 1
        // 843: swap
        // 844: aastore
        // 845: iload 33
        // 847: iload 34
        // 849: iadd
        // 84a: dup
        // 84b: istore 33
        // 84d: iload 37
        // 84f: if_icmpge 85e
        // 852: aload 35
        // 854: iload 33
        // 856: invokevirtual java/lang/String.charAt (I)C
        // 859: istore 34
        // 85b: goto 829
        // 85e: aload 38
        // 860: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.baa [Ljava/lang/String;
        // 863: ldc_w 1851384913
        // 866: iload 50
        // 868: ldc_w 138543905
        // 86b: ixor
        // 86c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 86f: ldc2_w 593086031347283621
        // 872: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 875: anewarray 43
        // 878: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaa [Ljava/lang/String;
        // 87b: goto 98c
        // 87e: swap
        // 87f: invokevirtual java/lang/String.toCharArray ()[C
        // 882: dup
        // 883: arraylength
        // 884: swap
        // 885: bipush 0
        // 886: istore 39
        // 888: swap
        // 889: dup_x1
        // 88a: bipush 1
        // 88b: if_icmpgt 964
        // 88e: dup
        // 88f: iload 39
        // 891: goto 895
        // 894: athrow
        // 895: dup2
        // 896: caload
        // 897: iload 39
        // 899: ldc_w 1851384912
        // 89c: iload 50
        // 89e: ldc_w 918761839
        // 8a1: ixor
        // 8a2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 8a5: ldc2_w 3019051631607176264
        // 8a8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 8ab: irem
        // 8ac: tableswitch 166 0 5 40 61 82 103 124 145
        // 8d4: ldc_w 1851384919
        // 8d7: iload 50
        // 8d9: ldc_w -326614472
        // 8dc: ixor
        // 8dd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 8e0: ldc2_w 2375254538935761317
        // 8e3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 8e6: goto 953
        // 8e9: ldc_w 1851384918
        // 8ec: iload 50
        // 8ee: ldc_w -523654670
        // 8f1: ixor
        // 8f2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 8f5: ldc2_w 3110691853011723887
        // 8f8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 8fb: goto 953
        // 8fe: ldc_w 1851384917
        // 901: iload 50
        // 903: ldc_w 499425102
        // 906: ixor
        // 907: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 90a: ldc2_w 7885963798188426417
        // 90d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 910: goto 953
        // 913: ldc_w 1851384916
        // 916: iload 50
        // 918: ldc_w -736736037
        // 91b: ixor
        // 91c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 91f: ldc2_w 2443376045232366264
        // 922: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 925: goto 953
        // 928: ldc_w 1851384907
        // 92b: iload 50
        // 92d: ldc_w 561786214
        // 930: ixor
        // 931: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 934: ldc2_w 6682080101074021476
        // 937: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 93a: goto 953
        // 93d: ldc_w 1851384906
        // 940: iload 50
        // 942: ldc_w -11466637
        // 945: ixor
        // 946: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 949: ldc2_w 292773009331436815
        // 94c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 94f: goto 953
        // 952: bipush 4
        // 953: ixor
        // 954: i2c
        // 955: castore
        // 956: iinc 39 1
        // 959: swap
        // 95a: dup_x1
        // 95b: ifne 964
        // 95e: dup2
        // 95f: swap
        // 960: goto 895
        // 963: athrow
        // 964: swap
        // 965: dup_x1
        // 966: iload 39
        // 968: if_icmpgt 88e
        // 96b: new java/lang/String
        // 96e: dup_x1
        // 96f: swap
        // 970: invokespecial java/lang/String.<init> ([C)V
        // 973: invokevirtual java/lang/String.intern ()Ljava/lang/String;
        // 976: swap
        // 977: pop
        // 978: swap
        // 979: tableswitch -406 0 0 -318
        // 98c: ldc_w 1851384905
        // 98f: iload 50
        // 991: ldc_w 756642111
        // 994: ixor
        // 995: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 998: ldc2_w 3879322789739769903
        // 99b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // 99e: lstore 25
        // 9a0: bipush 4
        // 9a1: newarray 11
        // 9a3: astore 31
        // 9a5: bipush 0
        // 9a6: istore 28
        // 9a8: aload 16
        // 9aa: bipush 1
        // 9ab: aaload
        // 9ac: dup
        // 9ad: astore 29
        // 9af: invokevirtual java/lang/String.length ()I
        // 9b2: istore 30
        // 9b4: bipush 0
        // 9b5: istore 27
        // 9b7: aload 29
        // 9b9: iload 27
        // 9bb: iinc 27 8
        // 9be: iload 27
        // 9c0: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // 9c3: aload 16
        // 9c5: bipush 0
        // 9c6: aaload
        // 9c7: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
        // 9ca: astore 32
        // 9cc: aload 31
        // 9ce: iload 28
        // 9d0: iinc 28 1
        // 9d3: aload 32
        // 9d5: bipush 0
        // 9d6: baload
        // 9d7: i2l
        // 9d8: ldc_w 1851384904
        // 9db: iload 50
        // 9dd: ldc_w -215058825
        // 9e0: ixor
        // 9e1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 9e4: ldc2_w 7533047722832493232
        // 9e7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // 9ea: land
        // 9eb: ldc_w 1851384911
        // 9ee: iload 50
        // 9f0: ldc_w -472127228
        // 9f3: ixor
        // 9f4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 9f7: ldc2_w 2661321188333606169
        // 9fa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 9fd: lshl
        // 9fe: aload 32
        // a00: bipush 1
        // a01: baload
        // a02: i2l
        // a03: ldc_w 1851384910
        // a06: iload 50
        // a08: ldc_w 2138691421
        // a0b: ixor
        // a0c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a0f: ldc2_w 6113651995068133131
        // a12: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // a15: land
        // a16: ldc_w 1851384909
        // a19: iload 50
        // a1b: ldc_w -1627936890
        // a1e: ixor
        // a1f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a22: ldc2_w 7657502749804293771
        // a25: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // a28: lshl
        // a29: lor
        // a2a: aload 32
        // a2c: bipush 2
        // a2d: baload
        // a2e: i2l
        // a2f: ldc_w 1851384908
        // a32: iload 50
        // a34: ldc_w -347104439
        // a37: ixor
        // a38: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a3b: ldc2_w 6113651995068133131
        // a3e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // a41: land
        // a42: ldc_w 1851384899
        // a45: iload 50
        // a47: ldc_w -985255126
        // a4a: ixor
        // a4b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a4e: ldc2_w 3011298392920305294
        // a51: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // a54: lshl
        // a55: lor
        // a56: aload 32
        // a58: bipush 3
        // a59: baload
        // a5a: i2l
        // a5b: ldc_w 1851384898
        // a5e: iload 50
        // a60: ldc_w 1304738647
        // a63: ixor
        // a64: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a67: ldc2_w 6113651995068133131
        // a6a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // a6d: land
        // a6e: ldc_w 1851384897
        // a71: iload 50
        // a73: ldc_w 237042832
        // a76: ixor
        // a77: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a7a: ldc2_w 292773009331436815
        // a7d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // a80: lshl
        // a81: lor
        // a82: aload 32
        // a84: bipush 4
        // a85: baload
        // a86: i2l
        // a87: ldc_w 1851384896
        // a8a: iload 50
        // a8c: ldc_w 162440951
        // a8f: ixor
        // a90: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // a93: ldc2_w 6113651995068133131
        // a96: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // a99: land
        // a9a: ldc_w 1851384903
        // a9d: iload 50
        // a9f: ldc_w 1758933947
        // aa2: ixor
        // aa3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // aa6: ldc2_w 4907841636427591473
        // aa9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // aac: lshl
        // aad: lor
        // aae: aload 32
        // ab0: bipush 5
        // ab1: baload
        // ab2: i2l
        // ab3: ldc_w 1851384902
        // ab6: iload 50
        // ab8: ldc_w -1889208686
        // abb: ixor
        // abc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // abf: ldc2_w 6113651995068133131
        // ac2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // ac5: land
        // ac6: ldc_w 1851384901
        // ac9: iload 50
        // acb: ldc_w 1383754977
        // ace: ixor
        // acf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // ad2: ldc2_w 3428335526392511738
        // ad5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // ad8: lshl
        // ad9: lor
        // ada: aload 32
        // adc: ldc_w 1851384900
        // adf: iload 50
        // ae1: ldc_w 342697449
        // ae4: ixor
        // ae5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // ae8: ldc2_w 9021127389970005768
        // aeb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // aee: baload
        // aef: i2l
        // af0: ldc_w 1851384891
        // af3: iload 50
        // af5: ldc_w 1811738526
        // af8: ixor
        // af9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // afc: ldc2_w 6113651995068133131
        // aff: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // b02: land
        // b03: ldc_w 1851384890
        // b06: iload 50
        // b08: ldc_w 1961456814
        // b0b: ixor
        // b0c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b0f: ldc2_w 8857851059727597083
        // b12: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // b15: lshl
        // b16: lor
        // b17: aload 32
        // b19: ldc_w 1851384889
        // b1c: iload 50
        // b1e: ldc_w 1590406245
        // b21: ixor
        // b22: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b25: ldc2_w 3019051631607176264
        // b28: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // b2b: baload
        // b2c: i2l
        // b2d: ldc_w 1851384888
        // b30: iload 50
        // b32: ldc_w 1078363276
        // b35: ixor
        // b36: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b39: ldc2_w 6113651995068133131
        // b3c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // b3f: land
        // b40: lor
        // b41: bipush -1
        // b42: goto d01
        // b45: lastore
        // b46: iload 27
        // b48: iload 30
        // b4a: if_icmplt 9b7
        // b4d: aload 16
        // b4f: bipush 5
        // b50: aaload
        // b51: dup
        // b52: astore 29
        // b54: invokevirtual java/lang/String.length ()I
        // b57: istore 30
        // b59: bipush 0
        // b5a: istore 27
        // b5c: aload 29
        // b5e: iload 27
        // b60: iinc 27 8
        // b63: iload 27
        // b65: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
        // b68: aload 16
        // b6a: bipush 4
        // b6b: aaload
        // b6c: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
        // b6f: astore 32
        // b71: aload 31
        // b73: iload 28
        // b75: iinc 28 1
        // b78: aload 32
        // b7a: bipush 0
        // b7b: baload
        // b7c: i2l
        // b7d: ldc_w 1851384895
        // b80: iload 50
        // b82: ldc_w 2024717202
        // b85: ixor
        // b86: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b89: ldc2_w 6113651995068133131
        // b8c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // b8f: land
        // b90: ldc_w 1851384894
        // b93: iload 50
        // b95: ldc_w 1448206036
        // b98: ixor
        // b99: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // b9c: ldc2_w 2661321188333606169
        // b9f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // ba2: lshl
        // ba3: aload 32
        // ba5: bipush 1
        // ba6: baload
        // ba7: i2l
        // ba8: ldc_w 1851384893
        // bab: iload 50
        // bad: ldc_w 848044053
        // bb0: ixor
        // bb1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // bb4: ldc2_w 6113651995068133131
        // bb7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // bba: land
        // bbb: ldc_w 1851384892
        // bbe: iload 50
        // bc0: ldc_w -199509352
        // bc3: ixor
        // bc4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // bc7: ldc2_w 7657502749804293771
        // bca: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // bcd: lshl
        // bce: lor
        // bcf: aload 32
        // bd1: bipush 2
        // bd2: baload
        // bd3: i2l
        // bd4: ldc_w 1851384883
        // bd7: iload 50
        // bd9: ldc_w 1699477968
        // bdc: ixor
        // bdd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // be0: ldc2_w 6113651995068133131
        // be3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // be6: land
        // be7: ldc_w 1851384882
        // bea: iload 50
        // bec: ldc_w -766304712
        // bef: ixor
        // bf0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // bf3: ldc2_w 3011298392920305294
        // bf6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // bf9: lshl
        // bfa: lor
        // bfb: aload 32
        // bfd: bipush 3
        // bfe: baload
        // bff: i2l
        // c00: ldc_w 1851384881
        // c03: iload 50
        // c05: ldc_w -892198895
        // c08: ixor
        // c09: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // c0c: ldc2_w 6113651995068133131
        // c0f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // c12: land
        // c13: ldc_w 1851384880
        // c16: iload 50
        // c18: ldc_w -855485198
        // c1b: ixor
        // c1c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // c1f: ldc2_w 292773009331436815
        // c22: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // c25: lshl
        // c26: lor
        // c27: aload 32
        // c29: bipush 4
        // c2a: baload
        // c2b: i2l
        // c2c: ldc_w 1851384887
        // c2f: iload 50
        // c31: ldc_w -323816402
        // c34: ixor
        // c35: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // c38: ldc2_w 6113651995068133131
        // c3b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // c3e: land
        // c3f: ldc_w 1851384886
        // c42: iload 50
        // c44: ldc_w -1659090679
        // c47: ixor
        // c48: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // c4b: ldc2_w 4907841636427591473
        // c4e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // c51: lshl
        // c52: lor
        // c53: aload 32
        // c55: bipush 5
        // c56: baload
        // c57: i2l
        // c58: ldc_w 1851384885
        // c5b: iload 50
        // c5d: ldc_w 630211367
        // c60: ixor
        // c61: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // c64: ldc2_w 6113651995068133131
        // c67: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // c6a: land
        // c6b: ldc_w 1851384884
        // c6e: iload 50
        // c70: ldc_w 158063514
        // c73: ixor
        // c74: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // c77: ldc2_w 3428335526392511738
        // c7a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // c7d: lshl
        // c7e: lor
        // c7f: aload 32
        // c81: ldc_w 1851384875
        // c84: iload 50
        // c86: ldc_w 1166912862
        // c89: ixor
        // c8a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // c8d: ldc2_w 9021127389970005768
        // c90: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // c93: baload
        // c94: i2l
        // c95: ldc_w 1851384874
        // c98: iload 50
        // c9a: ldc_w -1550885502
        // c9d: ixor
        // c9e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // ca1: ldc2_w 6113651995068133131
        // ca4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // ca7: land
        // ca8: ldc_w 1851384873
        // cab: iload 50
        // cad: ldc_w 887213869
        // cb0: ixor
        // cb1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // cb4: ldc2_w 8857851059727597083
        // cb7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // cba: lshl
        // cbb: lor
        // cbc: aload 32
        // cbe: ldc_w 1851384872
        // cc1: iload 50
        // cc3: ldc_w 236796462
        // cc6: ixor
        // cc7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // cca: ldc2_w 3019051631607176264
        // ccd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // cd0: baload
        // cd1: i2l
        // cd2: ldc_w 1851384879
        // cd5: iload 50
        // cd7: ldc_w -1825247463
        // cda: ixor
        // cdb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // cde: ldc2_w 6113651995068133131
        // ce1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // ce4: land
        // ce5: lor
        // ce6: bipush 0
        // ce7: goto d01
        // cea: lastore
        // ceb: iload 27
        // ced: iload 30
        // cef: if_icmplt b5c
        // cf2: aload 31
        // cf4: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.bab [J
        // cf7: bipush 4
        // cf8: anewarray 211
        // cfb: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.abb [Ljava/lang/Integer;
        // cfe: goto d1c
        // d01: dup_x2
        // d02: pop
        // d03: lload 25
        // d05: lxor
        // d06: dup2_x1
        // d07: pop2
        // d08: tableswitch -451 0 0 -30
        // d1c: ldc_w 1851384878
        // d1f: iload 50
        // d21: ldc_w -434573108
        // d24: ixor
        // d25: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // d28: ldc2_w 5536512157333795926
        // d2b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // d2e: lstore 23
        // d30: ldc_w 1851384877
        // d33: iload 50
        // d35: ldc_w -1027513163
        // d38: ixor
        // d39: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // d3c: ldc2_w 2198423933454728936
        // d3f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ab (IJ)J
        // d42: bipush -1
        // d43: goto d4c
        // d46: putstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.ba J
        // d49: goto d57
        // d4c: dup_x2
        // d4d: pop
        // d4e: lload 23
        // d50: lxor
        // d51: dup2_x1
        // d52: pop2
        // d53: pop
        // d54: goto d46
        // d57: return
    }

    private static String aaba(int param0, int param1) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
        //
        // Bytecode:
        // 0000: ldc_w -514734886
        // 0003: istore 12
        // 0005: ldc_w -514734885
        // 0008: istore 11
        // 000a: ldc_w -514734887
        // 000d: istore 10
        // 000f: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bab.a I
        // 0012: istore 2
        // 0013: iload 0
        // 0014: ldc_w 1851385226
        // 0017: iload 11
        // 0019: ldc_w 601868277
        // 001c: ixor
        // 001d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0020: ldc2_w 8695203922438589346
        // 0023: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0026: ixor
        // 0027: ldc_w 1851385225
        // 002a: iload 11
        // 002c: ldc_w 325517617
        // 002f: ixor
        // 0030: iload 11
        // 0032: ldc_w -514734747
        // 0035: ixor
        // 0036: iload 11
        // 0038: ldc_w -514734747
        // 003b: ixor
        // 003c: iload 11
        // 003e: iload 12
        // 0040: ixor
        // 0041: iadd
        // 0042: imul
        // 0043: iload 11
        // 0045: iload 10
        // 0047: ixor
        // 0048: irem
        // 0049: ifeq 004e
        // 004c: aconst_null
        // 004d: athrow
        // 004e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0051: ldc2_w 2000093704840998714
        // 0054: iload 11
        // 0056: ldc_w -514176897
        // 0059: ixor
        // 005a: iload 11
        // 005c: ldc_w -514383653
        // 005f: ixor
        // 0060: iadd
        // 0061: ifge 0066
        // 0064: aconst_null
        // 0065: athrow
        // 0066: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0069: iand
        // 006a: istore 3
        // 006b: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaa [Ljava/lang/String;
        // 006e: iload 3
        // 006f: iload 2
        // 0070: ifne 363c
        // 0073: aaload
        // 0074: ifnonnull 3638
        // 0077: goto 007b
        // 007a: athrow
        // 007b: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.baa [Ljava/lang/String;
        // 007e: iload 3
        // 007f: aaload
        // 0080: iload 11
        // 0082: ldc_w -514817382
        // 0085: ixor
        // 0086: iload 11
        // 0088: ldc_w -514711318
        // 008b: ixor
        // 008c: iadd
        // 008d: ifge 0092
        // 0090: aconst_null
        // 0091: athrow
        // 0092: invokevirtual java/lang/String.toCharArray ()[C
        // 0095: astore 4
        // 0097: aload 4
        // 0099: bipush 0
        // 009a: caload
        // 009b: iload 2
        // 009c: ifne 0516
        // 009f: ldc_w 1851385224
        // 00a2: iload 11
        // 00a4: ldc_w 258921022
        // 00a7: ixor
        // 00a8: iload 11
        // 00aa: ldc_w -514734949
        // 00ad: ixor
        // 00ae: iload 11
        // 00b0: ldc_w -514734949
        // 00b3: ixor
        // 00b4: iload 11
        // 00b6: iload 12
        // 00b8: ixor
        // 00b9: iadd
        // 00ba: imul
        // 00bb: iload 11
        // 00bd: iload 10
        // 00bf: ixor
        // 00c0: irem
        // 00c1: ifeq 00c6
        // 00c4: aconst_null
        // 00c5: athrow
        // 00c6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 00c9: ldc2_w 5169201050513402191
        // 00cc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 00cf: iand
        // 00d0: tableswitch 13145 0 254 1037 1097 1118 1169 1225 1276 1297 1348 1417 1498 1536 1605 1656 1677 1728 1796 1817 1856 1912 1963 2032 2101 2158 2196 2252 2273 2311 2367 2388 2456 2507 2546 2585 2642 2663 2684 2741 2780 2818 2869 2907 2928 3009 3047 3051 3089 3140 3161 3218 3257 3325 3364 3402 3471 3522 3590 3641 3697 3765 3816 3885 3941 3979 4048 4086 4142 4163 4184 4235 4274 4295 4333 4337 4375 4413 4452 4491 4542 4593 4632 4683 4739 4777 4815 4836 4905 4973 5041 5062 5130 5168 5189 5210 5248 5269 5324 5393 5414 5483 5534 5572 5641 5679 5748 5804 5859 5928 5949 5970 6009 6066 6105 6143 6182 6251 6307 6328 6366 6405 6461 6499 6550 6619 6675 6726 6747 6786 6790 6811 6862 6901 6957 6995 7016 7071 7110 7179 7234 7303 7341 7397 7465 7504 7560 7629 7667 7748 7816 7884 7922 7978 8059 8116 8167 8222 8273 8330 8387 8442 8498 8555 8636 8675 8696 8753 8804 8872 8940 8978 8982 9033 9089 9170 9221 9290 9371 9392 9458 9527 9583 9664 9702 9741 9779 9817 9868 9889 9940 9961 9982 10003 10072 10111 10179 10200 10257 10325 10382 10420 10489 10544 10599 10654 10692 10760 10828 10885 10906 10962 11001 11022 11061 11100 11139 11190 11211 11232 11301 11340 11378 11429 11480 11531 11570 11638 11642 11711 11750 11801 11882 11951 12006 12010 12067 12136 12175 12232 12271 12309 12377 12445 12501 12539 12595 12634 12685 12736 12774 12829 12867 12905 12944 12999 13037 13106
        // 04dc: athrow
        // 04dd: ldc_w 1851385231
        // 04e0: iload 11
        // 04e2: ldc_w -2073451348
        // 04e5: ixor
        // 04e6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 04e9: ldc2_w 3249180651558262411
        // 04ec: iload 11
        // 04ee: ldc_w -514722741
        // 04f1: ixor
        // 04f2: iload 11
        // 04f4: iload 12
        // 04f6: ixor
        // 04f7: ior
        // 04f8: ifne 04fd
        // 04fb: aconst_null
        // 04fc: athrow
        // 04fd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0500: goto 0516
        // 0503: iload 11
        // 0505: ldc_w -514628582
        // 0508: ixor
        // 0509: iload 11
        // 050b: ldc_w -514730430
        // 050e: ixor
        // 050f: iadd
        // 0510: ifge 0515
        // 0513: aconst_null
        // 0514: athrow
        // 0515: athrow
        // 0516: goto 344c
        // 0519: ldc_w 1851385230
        // 051c: iload 11
        // 051e: ldc_w -2047893828
        // 0521: ixor
        // 0522: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0525: ldc2_w 5792493911071457104
        // 0528: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 052b: goto 344c
        // 052e: ldc_w 1851385229
        // 0531: iload 11
        // 0533: ldc_w -1086211272
        // 0536: ixor
        // 0537: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 053a: ldc2_w 7381659845659266935
        // 053d: iload 11
        // 053f: ldc_w -514735103
        // 0542: ixor
        // 0543: iload 11
        // 0545: ldc_w -514735103
        // 0548: ixor
        // 0549: iload 11
        // 054b: iload 12
        // 054d: ixor
        // 054e: iadd
        // 054f: imul
        // 0550: iload 11
        // 0552: iload 10
        // 0554: ixor
        // 0555: irem
        // 0556: ifeq 055b
        // 0559: aconst_null
        // 055a: athrow
        // 055b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 055e: goto 344c
        // 0561: ldc_w 1851385228
        // 0564: iload 11
        // 0566: ldc_w -1761223348
        // 0569: ixor
        // 056a: iload 11
        // 056c: ldc_w -514723646
        // 056f: ixor
        // 0570: iload 11
        // 0572: iload 12
        // 0574: ixor
        // 0575: ior
        // 0576: ifne 057b
        // 0579: aconst_null
        // 057a: athrow
        // 057b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 057e: ldc2_w 3370906285059779461
        // 0581: iload 11
        // 0583: ldc_w -514507454
        // 0586: ixor
        // 0587: iload 11
        // 0589: ldc_w -514695553
        // 058c: ixor
        // 058d: iadd
        // 058e: ifge 0593
        // 0591: aconst_null
        // 0592: athrow
        // 0593: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0596: goto 344c
        // 0599: ldc_w 1851385219
        // 059c: iload 11
        // 059e: ldc_w -2064298468
        // 05a1: ixor
        // 05a2: iload 11
        // 05a4: ldc_w -514734658
        // 05a7: ixor
        // 05a8: iload 11
        // 05aa: ldc_w -514734658
        // 05ad: ixor
        // 05ae: iload 11
        // 05b0: iload 12
        // 05b2: ixor
        // 05b3: iadd
        // 05b4: imul
        // 05b5: iload 11
        // 05b7: iload 10
        // 05b9: ixor
        // 05ba: irem
        // 05bb: ifeq 05c0
        // 05be: aconst_null
        // 05bf: athrow
        // 05c0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 05c3: ldc2_w 1135018590967257316
        // 05c6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 05c9: goto 344c
        // 05cc: ldc_w 1851385218
        // 05cf: iload 11
        // 05d1: ldc_w 181762560
        // 05d4: ixor
        // 05d5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 05d8: ldc2_w 4031498947474520651
        // 05db: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 05de: goto 344c
        // 05e1: ldc_w 1851385217
        // 05e4: iload 11
        // 05e6: ldc_w -1988694748
        // 05e9: ixor
        // 05ea: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 05ed: ldc2_w 8268183025680249891
        // 05f0: iload 11
        // 05f2: ldc_w -514734794
        // 05f5: ixor
        // 05f6: iload 11
        // 05f8: ldc_w -514734794
        // 05fb: ixor
        // 05fc: iload 11
        // 05fe: iload 12
        // 0600: ixor
        // 0601: iadd
        // 0602: imul
        // 0603: iload 11
        // 0605: iload 10
        // 0607: ixor
        // 0608: irem
        // 0609: ifeq 060e
        // 060c: aconst_null
        // 060d: athrow
        // 060e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0611: goto 344c
        // 0614: ldc_w 1851385216
        // 0617: iload 11
        // 0619: ldc_w -536167046
        // 061c: ixor
        // 061d: iload 11
        // 061f: ldc_w -514722502
        // 0622: ixor
        // 0623: iload 11
        // 0625: ldc_w -514342837
        // 0628: ixor
        // 0629: iadd
        // 062a: ifge 062f
        // 062d: aconst_null
        // 062e: athrow
        // 062f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0632: ldc2_w 4037324966332852436
        // 0635: iload 11
        // 0637: ldc_w -514734928
        // 063a: ixor
        // 063b: iload 11
        // 063d: ldc_w -514734928
        // 0640: ixor
        // 0641: iload 11
        // 0643: iload 12
        // 0645: ixor
        // 0646: iadd
        // 0647: imul
        // 0648: iload 11
        // 064a: iload 10
        // 064c: ixor
        // 064d: irem
        // 064e: ifeq 0653
        // 0651: aconst_null
        // 0652: athrow
        // 0653: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0656: goto 344c
        // 0659: ldc_w 1851385223
        // 065c: iload 11
        // 065e: ldc_w 144122822
        // 0661: ixor
        // 0662: iload 11
        // 0664: ldc_w -514734596
        // 0667: ixor
        // 0668: iload 11
        // 066a: ldc_w -514734596
        // 066d: ixor
        // 066e: iload 11
        // 0670: iload 12
        // 0672: ixor
        // 0673: iadd
        // 0674: imul
        // 0675: iload 11
        // 0677: iload 10
        // 0679: ixor
        // 067a: irem
        // 067b: ifeq 0680
        // 067e: aconst_null
        // 067f: athrow
        // 0680: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0683: ldc2_w 6685309041422452445
        // 0686: iload 11
        // 0688: ldc_w -514734848
        // 068b: ixor
        // 068c: iload 11
        // 068e: ldc_w -514734848
        // 0691: ixor
        // 0692: iload 11
        // 0694: iload 12
        // 0696: ixor
        // 0697: iadd
        // 0698: imul
        // 0699: iload 11
        // 069b: iload 10
        // 069d: ixor
        // 069e: irem
        // 069f: ifeq 06a4
        // 06a2: aconst_null
        // 06a3: athrow
        // 06a4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 06a7: goto 344c
        // 06aa: ldc_w 1851385222
        // 06ad: iload 11
        // 06af: ldc_w -1426170519
        // 06b2: ixor
        // 06b3: iload 11
        // 06b5: ldc_w -514747549
        // 06b8: ixor
        // 06b9: iload 11
        // 06bb: iload 12
        // 06bd: ixor
        // 06be: ior
        // 06bf: ifne 06c4
        // 06c2: aconst_null
        // 06c3: athrow
        // 06c4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 06c7: ldc2_w 3131796156168803472
        // 06ca: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 06cd: goto 344c
        // 06d0: ldc_w 1851385221
        // 06d3: iload 11
        // 06d5: ldc_w 29974604
        // 06d8: ixor
        // 06d9: iload 11
        // 06db: ldc_w -514734600
        // 06de: ixor
        // 06df: iload 11
        // 06e1: ldc_w -514734600
        // 06e4: ixor
        // 06e5: iload 11
        // 06e7: iload 12
        // 06e9: ixor
        // 06ea: iadd
        // 06eb: imul
        // 06ec: iload 11
        // 06ee: iload 10
        // 06f0: ixor
        // 06f1: irem
        // 06f2: ifeq 06f7
        // 06f5: aconst_null
        // 06f6: athrow
        // 06f7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 06fa: ldc2_w 7677321846131893264
        // 06fd: iload 11
        // 06ff: ldc_w -514700398
        // 0702: ixor
        // 0703: iload 11
        // 0705: ldc_w -514540214
        // 0708: ixor
        // 0709: iadd
        // 070a: ifge 070f
        // 070d: aconst_null
        // 070e: athrow
        // 070f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0712: goto 344c
        // 0715: ldc_w 1851385220
        // 0718: iload 11
        // 071a: ldc_w 562509527
        // 071d: ixor
        // 071e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0721: ldc2_w 4651986270589541735
        // 0724: iload 11
        // 0726: ldc_w -514734944
        // 0729: ixor
        // 072a: iload 11
        // 072c: ldc_w -514734944
        // 072f: ixor
        // 0730: iload 11
        // 0732: iload 12
        // 0734: ixor
        // 0735: iadd
        // 0736: imul
        // 0737: iload 11
        // 0739: iload 10
        // 073b: ixor
        // 073c: irem
        // 073d: ifeq 0742
        // 0740: aconst_null
        // 0741: athrow
        // 0742: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0745: goto 344c
        // 0748: ldc_w 1851385211
        // 074b: iload 11
        // 074d: ldc_w 888895856
        // 0750: ixor
        // 0751: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0754: ldc2_w 5697986772809385631
        // 0757: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 075a: goto 344c
        // 075d: ldc_w 1851385210
        // 0760: iload 11
        // 0762: ldc_w -1106504918
        // 0765: ixor
        // 0766: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0769: ldc2_w 6426404563479127605
        // 076c: iload 11
        // 076e: ldc_w -514734782
        // 0771: ixor
        // 0772: iload 11
        // 0774: ldc_w -514734782
        // 0777: ixor
        // 0778: iload 11
        // 077a: iload 12
        // 077c: ixor
        // 077d: iadd
        // 077e: imul
        // 077f: iload 11
        // 0781: iload 10
        // 0783: ixor
        // 0784: irem
        // 0785: ifeq 078a
        // 0788: aconst_null
        // 0789: athrow
        // 078a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 078d: goto 344c
        // 0790: ldc_w 1851385209
        // 0793: iload 11
        // 0795: ldc_w 1194148599
        // 0798: ixor
        // 0799: iload 11
        // 079b: ldc_w -514725177
        // 079e: ixor
        // 079f: iload 11
        // 07a1: iload 12
        // 07a3: ixor
        // 07a4: ior
        // 07a5: ifne 07aa
        // 07a8: aconst_null
        // 07a9: athrow
        // 07aa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 07ad: ldc2_w 3314963426984699320
        // 07b0: iload 11
        // 07b2: ldc_w -514734768
        // 07b5: ixor
        // 07b6: iload 11
        // 07b8: ldc_w -514734768
        // 07bb: ixor
        // 07bc: iload 11
        // 07be: iload 12
        // 07c0: ixor
        // 07c1: iadd
        // 07c2: imul
        // 07c3: iload 11
        // 07c5: iload 10
        // 07c7: ixor
        // 07c8: irem
        // 07c9: ifeq 07ce
        // 07cc: aconst_null
        // 07cd: athrow
        // 07ce: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 07d1: goto 344c
        // 07d4: ldc_w 1851385208
        // 07d7: iload 11
        // 07d9: ldc_w 1913229523
        // 07dc: ixor
        // 07dd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 07e0: ldc2_w 4389709357241969694
        // 07e3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 07e6: goto 344c
        // 07e9: ldc_w 1851385215
        // 07ec: iload 11
        // 07ee: ldc_w -1257232170
        // 07f1: ixor
        // 07f2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 07f5: ldc2_w 5239752644604504755
        // 07f8: iload 11
        // 07fa: ldc_w -514321313
        // 07fd: ixor
        // 07fe: iload 11
        // 0800: ldc_w -514839201
        // 0803: ixor
        // 0804: iadd
        // 0805: ifge 080a
        // 0808: aconst_null
        // 0809: athrow
        // 080a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 080d: goto 344c
        // 0810: ldc_w 1851385214
        // 0813: iload 11
        // 0815: ldc_w -777118877
        // 0818: ixor
        // 0819: iload 11
        // 081b: ldc_w -514728906
        // 081e: ixor
        // 081f: iload 11
        // 0821: iload 12
        // 0823: ixor
        // 0824: ior
        // 0825: ifne 082a
        // 0828: aconst_null
        // 0829: athrow
        // 082a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 082d: ldc2_w 4189609615012804470
        // 0830: iload 11
        // 0832: ldc_w -514554590
        // 0835: ixor
        // 0836: iload 11
        // 0838: ldc_w -514533038
        // 083b: ixor
        // 083c: iadd
        // 083d: ifge 0842
        // 0840: aconst_null
        // 0841: athrow
        // 0842: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0845: goto 344c
        // 0848: ldc_w 1851385213
        // 084b: iload 11
        // 084d: ldc_w 559318377
        // 0850: ixor
        // 0851: iload 11
        // 0853: ldc_w -514734971
        // 0856: ixor
        // 0857: iload 11
        // 0859: ldc_w -514734971
        // 085c: ixor
        // 085d: iload 11
        // 085f: iload 12
        // 0861: ixor
        // 0862: iadd
        // 0863: imul
        // 0864: iload 11
        // 0866: iload 10
        // 0868: ixor
        // 0869: irem
        // 086a: ifeq 086f
        // 086d: aconst_null
        // 086e: athrow
        // 086f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0872: ldc2_w 4931101791235763109
        // 0875: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0878: goto 344c
        // 087b: ldc_w 1851385212
        // 087e: iload 11
        // 0880: ldc_w 442583523
        // 0883: ixor
        // 0884: iload 11
        // 0886: ldc_w -514734786
        // 0889: ixor
        // 088a: iload 11
        // 088c: ldc_w -514734786
        // 088f: ixor
        // 0890: iload 11
        // 0892: iload 12
        // 0894: ixor
        // 0895: iadd
        // 0896: imul
        // 0897: iload 11
        // 0899: iload 10
        // 089b: ixor
        // 089c: irem
        // 089d: ifeq 08a2
        // 08a0: aconst_null
        // 08a1: athrow
        // 08a2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 08a5: ldc2_w 4437025347729311969
        // 08a8: iload 11
        // 08aa: ldc_w -514771222
        // 08ad: ixor
        // 08ae: iload 11
        // 08b0: ldc_w -514573454
        // 08b3: ixor
        // 08b4: iadd
        // 08b5: ifge 08ba
        // 08b8: aconst_null
        // 08b9: athrow
        // 08ba: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 08bd: goto 344c
        // 08c0: ldc_w 1851385203
        // 08c3: iload 11
        // 08c5: ldc_w 1323152787
        // 08c8: ixor
        // 08c9: iload 11
        // 08cb: ldc_w -513999598
        // 08ce: ixor
        // 08cf: iload 11
        // 08d1: ldc_w -514746917
        // 08d4: ixor
        // 08d5: iadd
        // 08d6: ifge 08db
        // 08d9: aconst_null
        // 08da: athrow
        // 08db: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 08de: ldc2_w 3860748995487675965
        // 08e1: iload 11
        // 08e3: ldc_w -514734894
        // 08e6: ixor
        // 08e7: iload 11
        // 08e9: ldc_w -514734894
        // 08ec: ixor
        // 08ed: iload 11
        // 08ef: iload 12
        // 08f1: ixor
        // 08f2: iadd
        // 08f3: imul
        // 08f4: iload 11
        // 08f6: iload 10
        // 08f8: ixor
        // 08f9: irem
        // 08fa: ifeq 08ff
        // 08fd: aconst_null
        // 08fe: athrow
        // 08ff: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0902: goto 344c
        // 0905: ldc_w 1851385202
        // 0908: iload 11
        // 090a: ldc_w -1743181142
        // 090d: ixor
        // 090e: iload 11
        // 0910: ldc_w -514613173
        // 0913: ixor
        // 0914: iload 11
        // 0916: ldc_w -514755798
        // 0919: ixor
        // 091a: iadd
        // 091b: ifge 0920
        // 091e: aconst_null
        // 091f: athrow
        // 0920: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0923: ldc2_w 1184831820962505648
        // 0926: iload 11
        // 0928: ldc_w -514809222
        // 092b: ixor
        // 092c: iload 11
        // 092e: ldc_w -514286022
        // 0931: ixor
        // 0932: iadd
        // 0933: ifge 0938
        // 0936: aconst_null
        // 0937: athrow
        // 0938: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 093b: goto 344c
        // 093e: ldc_w 1851385201
        // 0941: iload 11
        // 0943: ldc_w 1125650284
        // 0946: ixor
        // 0947: iload 11
        // 0949: ldc_w -514719907
        // 094c: ixor
        // 094d: iload 11
        // 094f: iload 12
        // 0951: ixor
        // 0952: ior
        // 0953: ifne 0958
        // 0956: aconst_null
        // 0957: athrow
        // 0958: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 095b: ldc2_w 8019840638424579771
        // 095e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0961: goto 344c
        // 0964: ldc_w 1851385200
        // 0967: iload 11
        // 0969: ldc_w -1888177153
        // 096c: ixor
        // 096d: iload 11
        // 096f: ldc_w -514734590
        // 0972: ixor
        // 0973: iload 11
        // 0975: ldc_w -514674229
        // 0978: ixor
        // 0979: iadd
        // 097a: ifge 097f
        // 097d: aconst_null
        // 097e: athrow
        // 097f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0982: ldc2_w 5803040559707808633
        // 0985: iload 11
        // 0987: ldc_w -514729650
        // 098a: ixor
        // 098b: iload 11
        // 098d: iload 12
        // 098f: ixor
        // 0990: ior
        // 0991: ifne 0996
        // 0994: aconst_null
        // 0995: athrow
        // 0996: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0999: goto 344c
        // 099c: ldc_w 1851385207
        // 099f: iload 11
        // 09a1: ldc_w -1571919277
        // 09a4: ixor
        // 09a5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 09a8: ldc2_w 3814258021204826119
        // 09ab: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 09ae: goto 344c
        // 09b1: ldc_w 1851385206
        // 09b4: iload 11
        // 09b6: ldc_w -131749828
        // 09b9: ixor
        // 09ba: iload 11
        // 09bc: ldc_w -514750535
        // 09bf: ixor
        // 09c0: iload 11
        // 09c2: iload 12
        // 09c4: ixor
        // 09c5: ior
        // 09c6: ifne 09cb
        // 09c9: aconst_null
        // 09ca: athrow
        // 09cb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 09ce: ldc2_w 636863147746355163
        // 09d1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 09d4: goto 344c
        // 09d7: ldc_w 1851385205
        // 09da: iload 11
        // 09dc: ldc_w 1303125064
        // 09df: ixor
        // 09e0: iload 11
        // 09e2: ldc_w -514713462
        // 09e5: ixor
        // 09e6: iload 11
        // 09e8: ldc_w -514674229
        // 09eb: ixor
        // 09ec: iadd
        // 09ed: ifge 09f2
        // 09f0: aconst_null
        // 09f1: athrow
        // 09f2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 09f5: ldc2_w 2639409026999297028
        // 09f8: iload 11
        // 09fa: ldc_w -514726465
        // 09fd: ixor
        // 09fe: iload 11
        // 0a00: iload 12
        // 0a02: ixor
        // 0a03: ior
        // 0a04: ifne 0a09
        // 0a07: aconst_null
        // 0a08: athrow
        // 0a09: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0a0c: goto 344c
        // 0a0f: ldc_w 1851385204
        // 0a12: iload 11
        // 0a14: ldc_w 288550785
        // 0a17: ixor
        // 0a18: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0a1b: ldc2_w 7772128789113805762
        // 0a1e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0a21: goto 344c
        // 0a24: ldc_w 1851385195
        // 0a27: iload 11
        // 0a29: ldc_w -147941608
        // 0a2c: ixor
        // 0a2d: iload 11
        // 0a2f: ldc_w -514734942
        // 0a32: ixor
        // 0a33: iload 11
        // 0a35: ldc_w -514734942
        // 0a38: ixor
        // 0a39: iload 11
        // 0a3b: iload 12
        // 0a3d: ixor
        // 0a3e: iadd
        // 0a3f: imul
        // 0a40: iload 11
        // 0a42: iload 10
        // 0a44: ixor
        // 0a45: irem
        // 0a46: ifeq 0a4b
        // 0a49: aconst_null
        // 0a4a: athrow
        // 0a4b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0a4e: ldc2_w 3998682927607382825
        // 0a51: iload 11
        // 0a53: ldc_w -514745392
        // 0a56: ixor
        // 0a57: iload 11
        // 0a59: iload 12
        // 0a5b: ixor
        // 0a5c: ior
        // 0a5d: ifne 0a62
        // 0a60: aconst_null
        // 0a61: athrow
        // 0a62: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0a65: goto 344c
        // 0a68: ldc_w 1851385194
        // 0a6b: iload 11
        // 0a6d: ldc_w -1551726650
        // 0a70: ixor
        // 0a71: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0a74: ldc2_w 5183015743734175566
        // 0a77: iload 11
        // 0a79: ldc_w -514734783
        // 0a7c: ixor
        // 0a7d: iload 11
        // 0a7f: ldc_w -514734783
        // 0a82: ixor
        // 0a83: iload 11
        // 0a85: iload 12
        // 0a87: ixor
        // 0a88: iadd
        // 0a89: imul
        // 0a8a: iload 11
        // 0a8c: iload 10
        // 0a8e: ixor
        // 0a8f: irem
        // 0a90: ifeq 0a95
        // 0a93: aconst_null
        // 0a94: athrow
        // 0a95: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0a98: goto 344c
        // 0a9b: ldc_w 1851385193
        // 0a9e: iload 11
        // 0aa0: ldc_w 1179985817
        // 0aa3: ixor
        // 0aa4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0aa7: ldc2_w 5057899485927546484
        // 0aaa: iload 11
        // 0aac: ldc_w -513832805
        // 0aaf: ixor
        // 0ab0: iload 11
        // 0ab2: ldc_w -514820321
        // 0ab5: ixor
        // 0ab6: iadd
        // 0ab7: ifge 0abc
        // 0aba: aconst_null
        // 0abb: athrow
        // 0abc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0abf: goto 344c
        // 0ac2: ldc_w 1851385192
        // 0ac5: iload 11
        // 0ac7: ldc_w 2131158279
        // 0aca: ixor
        // 0acb: iload 11
        // 0acd: ldc_w -514154277
        // 0ad0: ixor
        // 0ad1: iload 11
        // 0ad3: ldc_w -514617902
        // 0ad6: ixor
        // 0ad7: iadd
        // 0ad8: ifge 0add
        // 0adb: aconst_null
        // 0adc: athrow
        // 0add: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0ae0: ldc2_w 2455511703801175506
        // 0ae3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0ae6: goto 344c
        // 0ae9: ldc_w 1851385199
        // 0aec: iload 11
        // 0aee: ldc_w 652573109
        // 0af1: ixor
        // 0af2: iload 11
        // 0af4: ldc_w -514048686
        // 0af7: ixor
        // 0af8: iload 11
        // 0afa: ldc_w -513880294
        // 0afd: ixor
        // 0afe: iadd
        // 0aff: ifge 0b04
        // 0b02: aconst_null
        // 0b03: athrow
        // 0b04: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0b07: ldc2_w 3674129538713622698
        // 0b0a: iload 11
        // 0b0c: ldc_w -514278558
        // 0b0f: ixor
        // 0b10: iload 11
        // 0b12: ldc_w -514817829
        // 0b15: ixor
        // 0b16: iadd
        // 0b17: ifge 0b1c
        // 0b1a: aconst_null
        // 0b1b: athrow
        // 0b1c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0b1f: goto 344c
        // 0b22: ldc_w 1851385198
        // 0b25: iload 11
        // 0b27: ldc_w -227633892
        // 0b2a: ixor
        // 0b2b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0b2e: ldc2_w 5224266227877168114
        // 0b31: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0b34: goto 344c
        // 0b37: ldc_w 1851385197
        // 0b3a: iload 11
        // 0b3c: ldc_w 1035623245
        // 0b3f: ixor
        // 0b40: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0b43: ldc2_w 4148521313188214891
        // 0b46: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0b49: goto 344c
        // 0b4c: ldc_w 1851385196
        // 0b4f: iload 11
        // 0b51: ldc_w 1265195082
        // 0b54: ixor
        // 0b55: iload 11
        // 0b57: ldc_w -513961518
        // 0b5a: ixor
        // 0b5b: iload 11
        // 0b5d: ldc_w -514405334
        // 0b60: ixor
        // 0b61: iadd
        // 0b62: ifge 0b67
        // 0b65: aconst_null
        // 0b66: athrow
        // 0b67: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0b6a: ldc2_w 3763466514159583339
        // 0b6d: iload 11
        // 0b6f: ldc_w -514825718
        // 0b72: ixor
        // 0b73: iload 11
        // 0b75: ldc_w -514528406
        // 0b78: ixor
        // 0b79: iadd
        // 0b7a: ifge 0b7f
        // 0b7d: aconst_null
        // 0b7e: athrow
        // 0b7f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0b82: goto 344c
        // 0b85: ldc_w 1851385187
        // 0b88: iload 11
        // 0b8a: ldc_w -524339371
        // 0b8d: ixor
        // 0b8e: iload 11
        // 0b90: ldc_w -514667041
        // 0b93: ixor
        // 0b94: iload 11
        // 0b96: ldc_w -514696534
        // 0b99: ixor
        // 0b9a: iadd
        // 0b9b: ifge 0ba0
        // 0b9e: aconst_null
        // 0b9f: athrow
        // 0ba0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0ba3: ldc2_w 5254804110999477135
        // 0ba6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0ba9: goto 344c
        // 0bac: ldc_w 1851385186
        // 0baf: iload 11
        // 0bb1: ldc_w 1887601830
        // 0bb4: ixor
        // 0bb5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0bb8: ldc2_w 2499196155914176179
        // 0bbb: iload 11
        // 0bbd: ldc_w -514742427
        // 0bc0: ixor
        // 0bc1: iload 11
        // 0bc3: iload 12
        // 0bc5: ixor
        // 0bc6: ior
        // 0bc7: ifne 0bcc
        // 0bca: aconst_null
        // 0bcb: athrow
        // 0bcc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0bcf: goto 344c
        // 0bd2: ldc_w 1851385185
        // 0bd5: iload 11
        // 0bd7: ldc_w -2062654602
        // 0bda: ixor
        // 0bdb: iload 11
        // 0bdd: ldc_w -514734703
        // 0be0: ixor
        // 0be1: iload 11
        // 0be3: ldc_w -514734703
        // 0be6: ixor
        // 0be7: iload 11
        // 0be9: iload 12
        // 0beb: ixor
        // 0bec: iadd
        // 0bed: imul
        // 0bee: iload 11
        // 0bf0: iload 10
        // 0bf2: ixor
        // 0bf3: irem
        // 0bf4: ifeq 0bf9
        // 0bf7: aconst_null
        // 0bf8: athrow
        // 0bf9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0bfc: ldc2_w 7108044873946923603
        // 0bff: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0c02: goto 344c
        // 0c05: ldc_w 1851385184
        // 0c08: iload 11
        // 0c0a: ldc_w 572476984
        // 0c0d: ixor
        // 0c0e: iload 11
        // 0c10: ldc_w -514742682
        // 0c13: ixor
        // 0c14: iload 11
        // 0c16: iload 12
        // 0c18: ixor
        // 0c19: ior
        // 0c1a: ifne 0c1f
        // 0c1d: aconst_null
        // 0c1e: athrow
        // 0c1f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0c22: ldc2_w 7258116174590644553
        // 0c25: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0c28: goto 344c
        // 0c2b: ldc_w 1851385191
        // 0c2e: iload 11
        // 0c30: ldc_w -1341202885
        // 0c33: ixor
        // 0c34: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0c37: ldc2_w 3651040400926203922
        // 0c3a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0c3d: goto 344c
        // 0c40: ldc_w 1851385190
        // 0c43: iload 11
        // 0c45: ldc_w 232275250
        // 0c48: ixor
        // 0c49: iload 11
        // 0c4b: ldc_w -514734974
        // 0c4e: ixor
        // 0c4f: iload 11
        // 0c51: ldc_w -514734974
        // 0c54: ixor
        // 0c55: iload 11
        // 0c57: iload 12
        // 0c59: ixor
        // 0c5a: iadd
        // 0c5b: imul
        // 0c5c: iload 11
        // 0c5e: iload 10
        // 0c60: ixor
        // 0c61: irem
        // 0c62: ifeq 0c67
        // 0c65: aconst_null
        // 0c66: athrow
        // 0c67: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0c6a: ldc2_w 4174512861559742552
        // 0c6d: iload 11
        // 0c6f: ldc_w -514734678
        // 0c72: ixor
        // 0c73: iload 11
        // 0c75: ldc_w -514734678
        // 0c78: ixor
        // 0c79: iload 11
        // 0c7b: iload 12
        // 0c7d: ixor
        // 0c7e: iadd
        // 0c7f: imul
        // 0c80: iload 11
        // 0c82: iload 10
        // 0c84: ixor
        // 0c85: irem
        // 0c86: ifeq 0c8b
        // 0c89: aconst_null
        // 0c8a: athrow
        // 0c8b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0c8e: goto 344c
        // 0c91: ldc_w 1851385189
        // 0c94: iload 11
        // 0c96: ldc_w -1864607720
        // 0c99: ixor
        // 0c9a: iload 11
        // 0c9c: ldc_w -514730693
        // 0c9f: ixor
        // 0ca0: iload 11
        // 0ca2: iload 12
        // 0ca4: ixor
        // 0ca5: ior
        // 0ca6: ifne 0cab
        // 0ca9: aconst_null
        // 0caa: athrow
        // 0cab: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0cae: ldc2_w 8367742668961577934
        // 0cb1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0cb4: goto 344c
        // 0cb7: bipush 0
        // 0cb8: goto 344c
        // 0cbb: ldc_w 1851385188
        // 0cbe: iload 11
        // 0cc0: ldc_w 1045458171
        // 0cc3: ixor
        // 0cc4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0cc7: ldc2_w 5120756998109186207
        // 0cca: iload 11
        // 0ccc: ldc_w -514727378
        // 0ccf: ixor
        // 0cd0: iload 11
        // 0cd2: iload 12
        // 0cd4: ixor
        // 0cd5: ior
        // 0cd6: ifne 0cdb
        // 0cd9: aconst_null
        // 0cda: athrow
        // 0cdb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0cde: goto 344c
        // 0ce1: ldc_w 1851385179
        // 0ce4: iload 11
        // 0ce6: ldc_w -346451950
        // 0ce9: ixor
        // 0cea: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0ced: ldc2_w 1033119907487776091
        // 0cf0: iload 11
        // 0cf2: ldc_w -514735099
        // 0cf5: ixor
        // 0cf6: iload 11
        // 0cf8: ldc_w -514735099
        // 0cfb: ixor
        // 0cfc: iload 11
        // 0cfe: iload 12
        // 0d00: ixor
        // 0d01: iadd
        // 0d02: imul
        // 0d03: iload 11
        // 0d05: iload 10
        // 0d07: ixor
        // 0d08: irem
        // 0d09: ifeq 0d0e
        // 0d0c: aconst_null
        // 0d0d: athrow
        // 0d0e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0d11: goto 344c
        // 0d14: ldc_w 1851385178
        // 0d17: iload 11
        // 0d19: ldc_w -1405470646
        // 0d1c: ixor
        // 0d1d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0d20: ldc2_w 3953988048735927541
        // 0d23: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0d26: goto 344c
        // 0d29: ldc_w 1851385177
        // 0d2c: iload 11
        // 0d2e: ldc_w -186543397
        // 0d31: ixor
        // 0d32: iload 11
        // 0d34: ldc_w -514138398
        // 0d37: ixor
        // 0d38: iload 11
        // 0d3a: ldc_w -514597518
        // 0d3d: ixor
        // 0d3e: iadd
        // 0d3f: ifge 0d44
        // 0d42: aconst_null
        // 0d43: athrow
        // 0d44: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0d47: ldc2_w 8503938577911639142
        // 0d4a: iload 11
        // 0d4c: ldc_w -513847845
        // 0d4f: ixor
        // 0d50: iload 11
        // 0d52: ldc_w -514383653
        // 0d55: ixor
        // 0d56: iadd
        // 0d57: ifge 0d5c
        // 0d5a: aconst_null
        // 0d5b: athrow
        // 0d5c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0d5f: goto 344c
        // 0d62: ldc_w 1851385176
        // 0d65: iload 11
        // 0d67: ldc_w -667640929
        // 0d6a: ixor
        // 0d6b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0d6e: ldc2_w 3166563589914811008
        // 0d71: iload 11
        // 0d73: ldc_w -514121230
        // 0d76: ixor
        // 0d77: iload 11
        // 0d79: ldc_w -514688518
        // 0d7c: ixor
        // 0d7d: iadd
        // 0d7e: ifge 0d83
        // 0d81: aconst_null
        // 0d82: athrow
        // 0d83: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0d86: goto 344c
        // 0d89: ldc_w 1851385183
        // 0d8c: iload 11
        // 0d8e: ldc_w 77224408
        // 0d91: ixor
        // 0d92: iload 11
        // 0d94: ldc_w -514740722
        // 0d97: ixor
        // 0d98: iload 11
        // 0d9a: iload 12
        // 0d9c: ixor
        // 0d9d: ior
        // 0d9e: ifne 0da3
        // 0da1: aconst_null
        // 0da2: athrow
        // 0da3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0da6: ldc2_w 8700980364349035683
        // 0da9: iload 11
        // 0dab: ldc_w -514734767
        // 0dae: ixor
        // 0daf: iload 11
        // 0db1: ldc_w -514734767
        // 0db4: ixor
        // 0db5: iload 11
        // 0db7: iload 12
        // 0db9: ixor
        // 0dba: iadd
        // 0dbb: imul
        // 0dbc: iload 11
        // 0dbe: iload 10
        // 0dc0: ixor
        // 0dc1: irem
        // 0dc2: ifeq 0dc7
        // 0dc5: aconst_null
        // 0dc6: athrow
        // 0dc7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0dca: goto 344c
        // 0dcd: ldc_w 1851385182
        // 0dd0: iload 11
        // 0dd2: ldc_w -1480910528
        // 0dd5: ixor
        // 0dd6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0dd9: ldc2_w 3876112858418319278
        // 0ddc: iload 11
        // 0dde: ldc_w -514734910
        // 0de1: ixor
        // 0de2: iload 11
        // 0de4: ldc_w -514812545
        // 0de7: ixor
        // 0de8: iadd
        // 0de9: ifge 0dee
        // 0dec: aconst_null
        // 0ded: athrow
        // 0dee: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0df1: goto 344c
        // 0df4: ldc_w 1851385181
        // 0df7: iload 11
        // 0df9: ldc_w -576451523
        // 0dfc: ixor
        // 0dfd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0e00: ldc2_w 1416371096359973386
        // 0e03: iload 11
        // 0e05: ldc_w -514745302
        // 0e08: ixor
        // 0e09: iload 11
        // 0e0b: iload 12
        // 0e0d: ixor
        // 0e0e: ior
        // 0e0f: ifne 0e14
        // 0e12: aconst_null
        // 0e13: athrow
        // 0e14: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0e17: goto 344c
        // 0e1a: ldc_w 1851385180
        // 0e1d: iload 11
        // 0e1f: ldc_w -1519413485
        // 0e22: ixor
        // 0e23: iload 11
        // 0e25: ldc_w -514734796
        // 0e28: ixor
        // 0e29: iload 11
        // 0e2b: ldc_w -514734796
        // 0e2e: ixor
        // 0e2f: iload 11
        // 0e31: iload 12
        // 0e33: ixor
        // 0e34: iadd
        // 0e35: imul
        // 0e36: iload 11
        // 0e38: iload 10
        // 0e3a: ixor
        // 0e3b: irem
        // 0e3c: ifeq 0e41
        // 0e3f: aconst_null
        // 0e40: athrow
        // 0e41: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0e44: ldc2_w 4745110539435362271
        // 0e47: iload 11
        // 0e49: ldc_w -514559029
        // 0e4c: ixor
        // 0e4d: iload 11
        // 0e4f: ldc_w -513974414
        // 0e52: ixor
        // 0e53: iadd
        // 0e54: ifge 0e59
        // 0e57: aconst_null
        // 0e58: athrow
        // 0e59: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0e5c: goto 344c
        // 0e5f: ldc_w 1851385171
        // 0e62: iload 11
        // 0e64: ldc_w 419340529
        // 0e67: ixor
        // 0e68: iload 11
        // 0e6a: ldc_w -514734893
        // 0e6d: ixor
        // 0e6e: iload 11
        // 0e70: ldc_w -514734893
        // 0e73: ixor
        // 0e74: iload 11
        // 0e76: iload 12
        // 0e78: ixor
        // 0e79: iadd
        // 0e7a: imul
        // 0e7b: iload 11
        // 0e7d: iload 10
        // 0e7f: ixor
        // 0e80: irem
        // 0e81: ifeq 0e86
        // 0e84: aconst_null
        // 0e85: athrow
        // 0e86: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0e89: ldc2_w 4194733525269454741
        // 0e8c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0e8f: goto 344c
        // 0e92: ldc_w 1851385170
        // 0e95: iload 11
        // 0e97: ldc_w 12450437
        // 0e9a: ixor
        // 0e9b: iload 11
        // 0e9d: ldc_w -514734834
        // 0ea0: ixor
        // 0ea1: iload 11
        // 0ea3: ldc_w -514734834
        // 0ea6: ixor
        // 0ea7: iload 11
        // 0ea9: iload 12
        // 0eab: ixor
        // 0eac: iadd
        // 0ead: imul
        // 0eae: iload 11
        // 0eb0: iload 10
        // 0eb2: ixor
        // 0eb3: irem
        // 0eb4: ifeq 0eb9
        // 0eb7: aconst_null
        // 0eb8: athrow
        // 0eb9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0ebc: ldc2_w 4059365080419756429
        // 0ebf: iload 11
        // 0ec1: ldc_w -514743676
        // 0ec4: ixor
        // 0ec5: iload 11
        // 0ec7: iload 12
        // 0ec9: ixor
        // 0eca: ior
        // 0ecb: ifne 0ed0
        // 0ece: aconst_null
        // 0ecf: athrow
        // 0ed0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0ed3: goto 344c
        // 0ed6: ldc_w 1851385169
        // 0ed9: iload 11
        // 0edb: ldc_w -1462250730
        // 0ede: ixor
        // 0edf: iload 11
        // 0ee1: ldc_w -514734597
        // 0ee4: ixor
        // 0ee5: iload 11
        // 0ee7: ldc_w -514734597
        // 0eea: ixor
        // 0eeb: iload 11
        // 0eed: iload 12
        // 0eef: ixor
        // 0ef0: iadd
        // 0ef1: imul
        // 0ef2: iload 11
        // 0ef4: iload 10
        // 0ef6: ixor
        // 0ef7: irem
        // 0ef8: ifeq 0efd
        // 0efb: aconst_null
        // 0efc: athrow
        // 0efd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0f00: ldc2_w 1424102804301567604
        // 0f03: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0f06: goto 344c
        // 0f09: ldc_w 1851385168
        // 0f0c: iload 11
        // 0f0e: ldc_w -13830903
        // 0f11: ixor
        // 0f12: iload 11
        // 0f14: ldc_w -514723780
        // 0f17: ixor
        // 0f18: iload 11
        // 0f1a: iload 12
        // 0f1c: ixor
        // 0f1d: ior
        // 0f1e: ifne 0f23
        // 0f21: aconst_null
        // 0f22: athrow
        // 0f23: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0f26: ldc2_w 7393622327367099338
        // 0f29: iload 11
        // 0f2b: ldc_w -514786302
        // 0f2e: ixor
        // 0f2f: iload 11
        // 0f31: ldc_w -514429118
        // 0f34: ixor
        // 0f35: iadd
        // 0f36: ifge 0f3b
        // 0f39: aconst_null
        // 0f3a: athrow
        // 0f3b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0f3e: goto 344c
        // 0f41: ldc_w 1851385175
        // 0f44: iload 11
        // 0f46: ldc_w 1303922076
        // 0f49: ixor
        // 0f4a: iload 11
        // 0f4c: ldc_w -514734687
        // 0f4f: ixor
        // 0f50: iload 11
        // 0f52: ldc_w -514734687
        // 0f55: ixor
        // 0f56: iload 11
        // 0f58: iload 12
        // 0f5a: ixor
        // 0f5b: iadd
        // 0f5c: imul
        // 0f5d: iload 11
        // 0f5f: iload 10
        // 0f61: ixor
        // 0f62: irem
        // 0f63: ifeq 0f68
        // 0f66: aconst_null
        // 0f67: athrow
        // 0f68: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0f6b: ldc2_w 7181176426524445329
        // 0f6e: iload 11
        // 0f70: ldc_w -514745663
        // 0f73: ixor
        // 0f74: iload 11
        // 0f76: iload 12
        // 0f78: ixor
        // 0f79: ior
        // 0f7a: ifne 0f7f
        // 0f7d: aconst_null
        // 0f7e: athrow
        // 0f7f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0f82: goto 344c
        // 0f85: ldc_w 1851385174
        // 0f88: iload 11
        // 0f8a: ldc_w -553299130
        // 0f8d: ixor
        // 0f8e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0f91: ldc2_w 4184562495248682199
        // 0f94: iload 11
        // 0f96: ldc_w -514735102
        // 0f99: ixor
        // 0f9a: iload 11
        // 0f9c: ldc_w -514735102
        // 0f9f: ixor
        // 0fa0: iload 11
        // 0fa2: iload 12
        // 0fa4: ixor
        // 0fa5: iadd
        // 0fa6: imul
        // 0fa7: iload 11
        // 0fa9: iload 10
        // 0fab: ixor
        // 0fac: irem
        // 0fad: ifeq 0fb2
        // 0fb0: aconst_null
        // 0fb1: athrow
        // 0fb2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0fb5: goto 344c
        // 0fb8: ldc_w 1851385173
        // 0fbb: iload 11
        // 0fbd: ldc_w 320579383
        // 0fc0: ixor
        // 0fc1: iload 11
        // 0fc3: ldc_w -514734766
        // 0fc6: ixor
        // 0fc7: iload 11
        // 0fc9: ldc_w -514734766
        // 0fcc: ixor
        // 0fcd: iload 11
        // 0fcf: iload 12
        // 0fd1: ixor
        // 0fd2: iadd
        // 0fd3: imul
        // 0fd4: iload 11
        // 0fd6: iload 10
        // 0fd8: ixor
        // 0fd9: irem
        // 0fda: ifeq 0fdf
        // 0fdd: aconst_null
        // 0fde: athrow
        // 0fdf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 0fe2: ldc2_w 5948157343736539760
        // 0fe5: iload 11
        // 0fe7: ldc_w -514732614
        // 0fea: ixor
        // 0feb: iload 11
        // 0fed: ldc_w -514466561
        // 0ff0: ixor
        // 0ff1: iadd
        // 0ff2: ifge 0ff7
        // 0ff5: aconst_null
        // 0ff6: athrow
        // 0ff7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 0ffa: goto 344c
        // 0ffd: ldc_w 1851385172
        // 1000: iload 11
        // 1002: ldc_w 677767159
        // 1005: ixor
        // 1006: iload 11
        // 1008: ldc_w -514736676
        // 100b: ixor
        // 100c: iload 11
        // 100e: iload 12
        // 1010: ixor
        // 1011: ior
        // 1012: ifne 1017
        // 1015: aconst_null
        // 1016: athrow
        // 1017: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 101a: ldc2_w 8528605156674435999
        // 101d: iload 11
        // 101f: ldc_w -514790069
        // 1022: ixor
        // 1023: iload 11
        // 1025: ldc_w -514185141
        // 1028: ixor
        // 1029: iadd
        // 102a: ifge 102f
        // 102d: aconst_null
        // 102e: athrow
        // 102f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1032: goto 344c
        // 1035: ldc_w 1851385163
        // 1038: iload 11
        // 103a: ldc_w 1255421682
        // 103d: ixor
        // 103e: iload 11
        // 1040: ldc_w -514743858
        // 1043: ixor
        // 1044: iload 11
        // 1046: iload 12
        // 1048: ixor
        // 1049: ior
        // 104a: ifne 104f
        // 104d: aconst_null
        // 104e: athrow
        // 104f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1052: ldc2_w 8712400630915836876
        // 1055: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1058: goto 344c
        // 105b: ldc_w 1851385162
        // 105e: iload 11
        // 1060: ldc_w -1771185643
        // 1063: ixor
        // 1064: iload 11
        // 1066: ldc_w -514800421
        // 1069: ixor
        // 106a: iload 11
        // 106c: ldc_w -514108838
        // 106f: ixor
        // 1070: iadd
        // 1071: ifge 1076
        // 1074: aconst_null
        // 1075: athrow
        // 1076: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1079: ldc2_w 2043004625578066761
        // 107c: iload 11
        // 107e: ldc_w -514734793
        // 1081: ixor
        // 1082: iload 11
        // 1084: ldc_w -514734793
        // 1087: ixor
        // 1088: iload 11
        // 108a: iload 12
        // 108c: ixor
        // 108d: iadd
        // 108e: imul
        // 108f: iload 11
        // 1091: iload 10
        // 1093: ixor
        // 1094: irem
        // 1095: ifeq 109a
        // 1098: aconst_null
        // 1099: athrow
        // 109a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 109d: goto 344c
        // 10a0: ldc_w 1851385161
        // 10a3: iload 11
        // 10a5: ldc_w -699516475
        // 10a8: ixor
        // 10a9: iload 11
        // 10ab: ldc_w -514731748
        // 10ae: ixor
        // 10af: iload 11
        // 10b1: iload 12
        // 10b3: ixor
        // 10b4: ior
        // 10b5: ifne 10ba
        // 10b8: aconst_null
        // 10b9: athrow
        // 10ba: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 10bd: ldc2_w 9026569009527691229
        // 10c0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 10c3: goto 344c
        // 10c6: ldc_w 1851385160
        // 10c9: iload 11
        // 10cb: ldc_w -1157537438
        // 10ce: ixor
        // 10cf: iload 11
        // 10d1: ldc_w -514564513
        // 10d4: ixor
        // 10d5: iload 11
        // 10d7: ldc_w -514794421
        // 10da: ixor
        // 10db: iadd
        // 10dc: ifge 10e1
        // 10df: aconst_null
        // 10e0: athrow
        // 10e1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 10e4: ldc2_w 5751245147813382429
        // 10e7: iload 11
        // 10e9: ldc_w -514723178
        // 10ec: ixor
        // 10ed: iload 11
        // 10ef: iload 12
        // 10f1: ixor
        // 10f2: ior
        // 10f3: ifne 10f8
        // 10f6: aconst_null
        // 10f7: athrow
        // 10f8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 10fb: goto 344c
        // 10fe: ldc_w 1851385167
        // 1101: iload 11
        // 1103: ldc_w 865204831
        // 1106: ixor
        // 1107: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 110a: ldc2_w 5341047997816415946
        // 110d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1110: goto 344c
        // 1113: ldc_w 1851385166
        // 1116: iload 11
        // 1118: ldc_w -2031744867
        // 111b: ixor
        // 111c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 111f: ldc2_w 8592469729929113909
        // 1122: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1125: goto 344c
        // 1128: ldc_w 1851385165
        // 112b: iload 11
        // 112d: ldc_w -409895325
        // 1130: ixor
        // 1131: iload 11
        // 1133: ldc_w -514734949
        // 1136: ixor
        // 1137: iload 11
        // 1139: ldc_w -514734949
        // 113c: ixor
        // 113d: iload 11
        // 113f: iload 12
        // 1141: ixor
        // 1142: iadd
        // 1143: imul
        // 1144: iload 11
        // 1146: iload 10
        // 1148: ixor
        // 1149: irem
        // 114a: ifeq 114f
        // 114d: aconst_null
        // 114e: athrow
        // 114f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1152: ldc2_w 7646565840960679513
        // 1155: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1158: goto 344c
        // 115b: ldc_w 1851385164
        // 115e: iload 11
        // 1160: ldc_w 73425453
        // 1163: ixor
        // 1164: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1167: ldc2_w 869296374147215066
        // 116a: iload 11
        // 116c: ldc_w -514748085
        // 116f: ixor
        // 1170: iload 11
        // 1172: ldc_w -514736353
        // 1175: ixor
        // 1176: iadd
        // 1177: ifge 117c
        // 117a: aconst_null
        // 117b: athrow
        // 117c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 117f: goto 344c
        // 1182: ldc_w 1851385155
        // 1185: iload 11
        // 1187: ldc_w -445578611
        // 118a: ixor
        // 118b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 118e: ldc2_w 729887661005824318
        // 1191: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1194: goto 344c
        // 1197: ldc_w 1851385154
        // 119a: iload 11
        // 119c: ldc_w -483514231
        // 119f: ixor
        // 11a0: iload 11
        // 11a2: ldc_w -514742998
        // 11a5: ixor
        // 11a6: iload 11
        // 11a8: iload 12
        // 11aa: ixor
        // 11ab: ior
        // 11ac: ifne 11b1
        // 11af: aconst_null
        // 11b0: athrow
        // 11b1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 11b4: ldc2_w 4713656171804716256
        // 11b7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 11ba: goto 344c
        // 11bd: bipush 2
        // 11be: goto 344c
        // 11c1: ldc_w 1851385153
        // 11c4: iload 11
        // 11c6: ldc_w 589751013
        // 11c9: ixor
        // 11ca: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 11cd: ldc2_w 2554184582892489360
        // 11d0: iload 11
        // 11d2: ldc_w -514747228
        // 11d5: ixor
        // 11d6: iload 11
        // 11d8: iload 12
        // 11da: ixor
        // 11db: ior
        // 11dc: ifne 11e1
        // 11df: aconst_null
        // 11e0: athrow
        // 11e1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 11e4: goto 344c
        // 11e7: ldc_w 1851385152
        // 11ea: iload 11
        // 11ec: ldc_w 902966432
        // 11ef: ixor
        // 11f0: iload 11
        // 11f2: ldc_w -514740481
        // 11f5: ixor
        // 11f6: iload 11
        // 11f8: iload 12
        // 11fa: ixor
        // 11fb: ior
        // 11fc: ifne 1201
        // 11ff: aconst_null
        // 1200: athrow
        // 1201: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1204: ldc2_w 8294591796782099772
        // 1207: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 120a: goto 344c
        // 120d: ldc_w 1851385159
        // 1210: iload 11
        // 1212: ldc_w 647363391
        // 1215: ixor
        // 1216: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1219: ldc2_w 4581497382170304296
        // 121c: iload 11
        // 121e: ldc_w -514474145
        // 1221: ixor
        // 1222: iload 11
        // 1224: ldc_w -514676353
        // 1227: ixor
        // 1228: iadd
        // 1229: ifge 122e
        // 122c: aconst_null
        // 122d: athrow
        // 122e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1231: goto 344c
        // 1234: ldc_w 1851385158
        // 1237: iload 11
        // 1239: ldc_w 74550198
        // 123c: ixor
        // 123d: iload 11
        // 123f: ldc_w -513836470
        // 1242: ixor
        // 1243: iload 11
        // 1245: ldc_w -514558318
        // 1248: ixor
        // 1249: iadd
        // 124a: ifge 124f
        // 124d: aconst_null
        // 124e: athrow
        // 124f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1252: ldc2_w 5636214281104616167
        // 1255: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1258: goto 344c
        // 125b: ldc_w 1851385157
        // 125e: iload 11
        // 1260: ldc_w 67738220
        // 1263: ixor
        // 1264: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1267: ldc2_w 7974899498288602849
        // 126a: iload 11
        // 126c: ldc_w -514734943
        // 126f: ixor
        // 1270: iload 11
        // 1272: ldc_w -514734943
        // 1275: ixor
        // 1276: iload 11
        // 1278: iload 12
        // 127a: ixor
        // 127b: iadd
        // 127c: imul
        // 127d: iload 11
        // 127f: iload 10
        // 1281: ixor
        // 1282: irem
        // 1283: ifeq 1288
        // 1286: aconst_null
        // 1287: athrow
        // 1288: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 128b: goto 344c
        // 128e: ldc_w 1851385156
        // 1291: iload 11
        // 1293: ldc_w 462384422
        // 1296: ixor
        // 1297: iload 11
        // 1299: ldc_w -514734767
        // 129c: ixor
        // 129d: iload 11
        // 129f: ldc_w -514734767
        // 12a2: ixor
        // 12a3: iload 11
        // 12a5: iload 12
        // 12a7: ixor
        // 12a8: iadd
        // 12a9: imul
        // 12aa: iload 11
        // 12ac: iload 10
        // 12ae: ixor
        // 12af: irem
        // 12b0: ifeq 12b5
        // 12b3: aconst_null
        // 12b4: athrow
        // 12b5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 12b8: ldc2_w 4511205714650510870
        // 12bb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 12be: goto 344c
        // 12c1: ldc_w 1851385147
        // 12c4: iload 11
        // 12c6: ldc_w -820162352
        // 12c9: ixor
        // 12ca: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 12cd: ldc2_w 2756690317767939561
        // 12d0: iload 11
        // 12d2: ldc_w -514746917
        // 12d5: ixor
        // 12d6: iload 11
        // 12d8: ldc_w -514009062
        // 12db: ixor
        // 12dc: iadd
        // 12dd: ifge 12e2
        // 12e0: aconst_null
        // 12e1: athrow
        // 12e2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 12e5: goto 344c
        // 12e8: ldc_w 1851385146
        // 12eb: iload 11
        // 12ed: ldc_w -1635235123
        // 12f0: ixor
        // 12f1: iload 11
        // 12f3: ldc_w -514734674
        // 12f6: ixor
        // 12f7: iload 11
        // 12f9: ldc_w -514734674
        // 12fc: ixor
        // 12fd: iload 11
        // 12ff: iload 12
        // 1301: ixor
        // 1302: iadd
        // 1303: imul
        // 1304: iload 11
        // 1306: iload 10
        // 1308: ixor
        // 1309: irem
        // 130a: ifeq 130f
        // 130d: aconst_null
        // 130e: athrow
        // 130f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1312: ldc2_w 2222653290710439855
        // 1315: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1318: goto 344c
        // 131b: ldc_w 1851385145
        // 131e: iload 11
        // 1320: ldc_w -531681567
        // 1323: ixor
        // 1324: iload 11
        // 1326: ldc_w -514751077
        // 1329: ixor
        // 132a: iload 11
        // 132c: iload 12
        // 132e: ixor
        // 132f: ior
        // 1330: ifne 1335
        // 1333: aconst_null
        // 1334: athrow
        // 1335: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1338: ldc2_w 4028341823316206623
        // 133b: iload 11
        // 133d: ldc_w -514171237
        // 1340: ixor
        // 1341: iload 11
        // 1343: ldc_w -514740174
        // 1346: ixor
        // 1347: iadd
        // 1348: ifge 134d
        // 134b: aconst_null
        // 134c: athrow
        // 134d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1350: goto 344c
        // 1353: ldc_w 1851385144
        // 1356: iload 11
        // 1358: ldc_w -1717254136
        // 135b: ixor
        // 135c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 135f: ldc2_w 7321749043417567991
        // 1362: iload 11
        // 1364: ldc_w -514721959
        // 1367: ixor
        // 1368: iload 11
        // 136a: iload 12
        // 136c: ixor
        // 136d: ior
        // 136e: ifne 1373
        // 1371: aconst_null
        // 1372: athrow
        // 1373: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1376: goto 344c
        // 1379: ldc_w 1851385151
        // 137c: iload 11
        // 137e: ldc_w -1719141777
        // 1381: ixor
        // 1382: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1385: ldc2_w 7450576998228860840
        // 1388: iload 11
        // 138a: ldc_w -514748550
        // 138d: ixor
        // 138e: iload 11
        // 1390: iload 12
        // 1392: ixor
        // 1393: ior
        // 1394: ifne 1399
        // 1397: aconst_null
        // 1398: athrow
        // 1399: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 139c: goto 344c
        // 139f: ldc_w 1851385150
        // 13a2: iload 11
        // 13a4: ldc_w 1585712840
        // 13a7: ixor
        // 13a8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 13ab: ldc2_w 2211686089419659639
        // 13ae: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 13b1: goto 344c
        // 13b4: ldc_w 1851385149
        // 13b7: iload 11
        // 13b9: ldc_w 1352534206
        // 13bc: ixor
        // 13bd: iload 11
        // 13bf: ldc_w -514728398
        // 13c2: ixor
        // 13c3: iload 11
        // 13c5: ldc_w -514077214
        // 13c8: ixor
        // 13c9: iadd
        // 13ca: ifge 13cf
        // 13cd: aconst_null
        // 13ce: athrow
        // 13cf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 13d2: ldc2_w 816294535407015145
        // 13d5: iload 11
        // 13d7: ldc_w -514734835
        // 13da: ixor
        // 13db: iload 11
        // 13dd: ldc_w -514734835
        // 13e0: ixor
        // 13e1: iload 11
        // 13e3: iload 12
        // 13e5: ixor
        // 13e6: iadd
        // 13e7: imul
        // 13e8: iload 11
        // 13ea: iload 10
        // 13ec: ixor
        // 13ed: irem
        // 13ee: ifeq 13f3
        // 13f1: aconst_null
        // 13f2: athrow
        // 13f3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 13f6: goto 344c
        // 13f9: ldc_w 1851385148
        // 13fc: iload 11
        // 13fe: ldc_w -1391548536
        // 1401: ixor
        // 1402: iload 11
        // 1404: ldc_w -514735018
        // 1407: ixor
        // 1408: iload 11
        // 140a: ldc_w -514735018
        // 140d: ixor
        // 140e: iload 11
        // 1410: iload 12
        // 1412: ixor
        // 1413: iadd
        // 1414: imul
        // 1415: iload 11
        // 1417: iload 10
        // 1419: ixor
        // 141a: irem
        // 141b: ifeq 1420
        // 141e: aconst_null
        // 141f: athrow
        // 1420: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1423: ldc2_w 7742115700367321225
        // 1426: iload 11
        // 1428: ldc_w -514732071
        // 142b: ixor
        // 142c: iload 11
        // 142e: iload 12
        // 1430: ixor
        // 1431: ior
        // 1432: ifne 1437
        // 1435: aconst_null
        // 1436: athrow
        // 1437: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 143a: goto 344c
        // 143d: ldc_w 1851385139
        // 1440: iload 11
        // 1442: ldc_w -1980244275
        // 1445: ixor
        // 1446: iload 11
        // 1448: ldc_w -514733132
        // 144b: ixor
        // 144c: iload 11
        // 144e: iload 12
        // 1450: ixor
        // 1451: ior
        // 1452: ifne 1457
        // 1455: aconst_null
        // 1456: athrow
        // 1457: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 145a: ldc2_w 4688921143077474159
        // 145d: iload 11
        // 145f: ldc_w -514734596
        // 1462: ixor
        // 1463: iload 11
        // 1465: ldc_w -514734596
        // 1468: ixor
        // 1469: iload 11
        // 146b: iload 12
        // 146d: ixor
        // 146e: iadd
        // 146f: imul
        // 1470: iload 11
        // 1472: iload 10
        // 1474: ixor
        // 1475: irem
        // 1476: ifeq 147b
        // 1479: aconst_null
        // 147a: athrow
        // 147b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 147e: goto 344c
        // 1481: ldc_w 1851385138
        // 1484: iload 11
        // 1486: ldc_w -1768858788
        // 1489: ixor
        // 148a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 148d: ldc2_w 4721755451246612357
        // 1490: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1493: goto 344c
        // 1496: ldc_w 1851385137
        // 1499: iload 11
        // 149b: ldc_w -786438010
        // 149e: ixor
        // 149f: iload 11
        // 14a1: ldc_w -514726000
        // 14a4: ixor
        // 14a5: iload 11
        // 14a7: iload 12
        // 14a9: ixor
        // 14aa: ior
        // 14ab: ifne 14b0
        // 14ae: aconst_null
        // 14af: athrow
        // 14b0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 14b3: ldc2_w 6493846933968832717
        // 14b6: iload 11
        // 14b8: ldc_w -514735057
        // 14bb: ixor
        // 14bc: iload 11
        // 14be: ldc_w -514735057
        // 14c1: ixor
        // 14c2: iload 11
        // 14c4: iload 12
        // 14c6: ixor
        // 14c7: iadd
        // 14c8: imul
        // 14c9: iload 11
        // 14cb: iload 10
        // 14cd: ixor
        // 14ce: irem
        // 14cf: ifeq 14d4
        // 14d2: aconst_null
        // 14d3: athrow
        // 14d4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 14d7: goto 344c
        // 14da: ldc_w 1851385136
        // 14dd: iload 11
        // 14df: ldc_w -740500823
        // 14e2: ixor
        // 14e3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 14e6: ldc2_w 4766430090313487188
        // 14e9: iload 11
        // 14eb: ldc_w -514727354
        // 14ee: ixor
        // 14ef: iload 11
        // 14f1: iload 12
        // 14f3: ixor
        // 14f4: ior
        // 14f5: ifne 14fa
        // 14f8: aconst_null
        // 14f9: athrow
        // 14fa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 14fd: goto 344c
        // 1500: ldc_w 1851385143
        // 1503: iload 11
        // 1505: ldc_w -1392708827
        // 1508: ixor
        // 1509: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 150c: ldc2_w 3593003409325161804
        // 150f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1512: goto 344c
        // 1515: ldc_w 1851385142
        // 1518: iload 11
        // 151a: ldc_w -1365605220
        // 151d: ixor
        // 151e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1521: ldc2_w 6682789323234511733
        // 1524: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1527: goto 344c
        // 152a: ldc_w 1851385141
        // 152d: iload 11
        // 152f: ldc_w -202984964
        // 1532: ixor
        // 1533: iload 11
        // 1535: ldc_w -514733687
        // 1538: ixor
        // 1539: iload 11
        // 153b: iload 12
        // 153d: ixor
        // 153e: ior
        // 153f: ifne 1544
        // 1542: aconst_null
        // 1543: athrow
        // 1544: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1547: ldc2_w 5008373331702150746
        // 154a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 154d: goto 344c
        // 1550: ldc_w 1851385140
        // 1553: iload 11
        // 1555: ldc_w 1540497266
        // 1558: ixor
        // 1559: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 155c: ldc2_w 2419296491884532651
        // 155f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1562: goto 344c
        // 1565: ldc_w 1851385131
        // 1568: iload 11
        // 156a: ldc_w 1509253469
        // 156d: ixor
        // 156e: iload 11
        // 1570: ldc_w -514722840
        // 1573: ixor
        // 1574: iload 11
        // 1576: iload 12
        // 1578: ixor
        // 1579: ior
        // 157a: ifne 157f
        // 157d: aconst_null
        // 157e: athrow
        // 157f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1582: ldc2_w 1654585048074802891
        // 1585: iload 11
        // 1587: ldc_w -514730000
        // 158a: ixor
        // 158b: iload 11
        // 158d: iload 12
        // 158f: ixor
        // 1590: ior
        // 1591: ifne 1596
        // 1594: aconst_null
        // 1595: athrow
        // 1596: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1599: goto 344c
        // 159c: ldc_w 1851385130
        // 159f: iload 11
        // 15a1: ldc_w 1267489114
        // 15a4: ixor
        // 15a5: iload 11
        // 15a7: ldc_w -514810806
        // 15aa: ixor
        // 15ab: iload 11
        // 15ad: ldc_w -514615553
        // 15b0: ixor
        // 15b1: iadd
        // 15b2: ifge 15b7
        // 15b5: aconst_null
        // 15b6: athrow
        // 15b7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 15ba: ldc2_w 8513911869233512737
        // 15bd: iload 11
        // 15bf: ldc_w -514734817
        // 15c2: ixor
        // 15c3: iload 11
        // 15c5: ldc_w -514734817
        // 15c8: ixor
        // 15c9: iload 11
        // 15cb: iload 12
        // 15cd: ixor
        // 15ce: iadd
        // 15cf: imul
        // 15d0: iload 11
        // 15d2: iload 10
        // 15d4: ixor
        // 15d5: irem
        // 15d6: ifeq 15db
        // 15d9: aconst_null
        // 15da: athrow
        // 15db: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 15de: goto 344c
        // 15e1: ldc_w 1851385129
        // 15e4: iload 11
        // 15e6: ldc_w -1961689932
        // 15e9: ixor
        // 15ea: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 15ed: ldc2_w 8775378589422197348
        // 15f0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 15f3: goto 344c
        // 15f6: ldc_w 1851385128
        // 15f9: iload 11
        // 15fb: ldc_w -1053574922
        // 15fe: ixor
        // 15ff: iload 11
        // 1601: ldc_w -514734437
        // 1604: ixor
        // 1605: iload 11
        // 1607: ldc_w -514417217
        // 160a: ixor
        // 160b: iadd
        // 160c: ifge 1611
        // 160f: aconst_null
        // 1610: athrow
        // 1611: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1614: ldc2_w 2115328799099507637
        // 1617: iload 11
        // 1619: ldc_w -514735064
        // 161c: ixor
        // 161d: iload 11
        // 161f: ldc_w -514735064
        // 1622: ixor
        // 1623: iload 11
        // 1625: iload 12
        // 1627: ixor
        // 1628: iadd
        // 1629: imul
        // 162a: iload 11
        // 162c: iload 10
        // 162e: ixor
        // 162f: irem
        // 1630: ifeq 1635
        // 1633: aconst_null
        // 1634: athrow
        // 1635: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1638: goto 344c
        // 163b: ldc_w 1851385135
        // 163e: iload 11
        // 1640: ldc_w 828473936
        // 1643: ixor
        // 1644: iload 11
        // 1646: ldc_w -514734969
        // 1649: ixor
        // 164a: iload 11
        // 164c: ldc_w -514734969
        // 164f: ixor
        // 1650: iload 11
        // 1652: iload 12
        // 1654: ixor
        // 1655: iadd
        // 1656: imul
        // 1657: iload 11
        // 1659: iload 10
        // 165b: ixor
        // 165c: irem
        // 165d: ifeq 1662
        // 1660: aconst_null
        // 1661: athrow
        // 1662: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1665: ldc2_w 190085691074085136
        // 1668: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 166b: goto 344c
        // 166e: ldc_w 1851385134
        // 1671: iload 11
        // 1673: ldc_w -185086049
        // 1676: ixor
        // 1677: iload 11
        // 1679: ldc_w -514732518
        // 167c: ixor
        // 167d: iload 11
        // 167f: iload 12
        // 1681: ixor
        // 1682: ior
        // 1683: ifne 1688
        // 1686: aconst_null
        // 1687: athrow
        // 1688: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 168b: ldc2_w 5931433646213008766
        // 168e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1691: goto 344c
        // 1694: ldc_w 1851385133
        // 1697: iload 11
        // 1699: ldc_w 349636718
        // 169c: ixor
        // 169d: iload 11
        // 169f: ldc_w -514504609
        // 16a2: ixor
        // 16a3: iload 11
        // 16a5: ldc_w -514296430
        // 16a8: ixor
        // 16a9: iadd
        // 16aa: ifge 16af
        // 16ad: aconst_null
        // 16ae: athrow
        // 16af: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 16b2: ldc2_w 8673144383332622921
        // 16b5: iload 11
        // 16b7: ldc_w -514734864
        // 16ba: ixor
        // 16bb: iload 11
        // 16bd: ldc_w -514734864
        // 16c0: ixor
        // 16c1: iload 11
        // 16c3: iload 12
        // 16c5: ixor
        // 16c6: iadd
        // 16c7: imul
        // 16c8: iload 11
        // 16ca: iload 10
        // 16cc: ixor
        // 16cd: irem
        // 16ce: ifeq 16d3
        // 16d1: aconst_null
        // 16d2: athrow
        // 16d3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 16d6: goto 344c
        // 16d9: ldc_w 1851385132
        // 16dc: iload 11
        // 16de: ldc_w 695701432
        // 16e1: ixor
        // 16e2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 16e5: ldc2_w 911828714741078749
        // 16e8: iload 11
        // 16ea: ldc_w -514730576
        // 16ed: ixor
        // 16ee: iload 11
        // 16f0: iload 12
        // 16f2: ixor
        // 16f3: ior
        // 16f4: ifne 16f9
        // 16f7: aconst_null
        // 16f8: athrow
        // 16f9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 16fc: goto 344c
        // 16ff: ldc_w 1851385123
        // 1702: iload 11
        // 1704: ldc_w -1294292766
        // 1707: ixor
        // 1708: iload 11
        // 170a: ldc_w -514734608
        // 170d: ixor
        // 170e: iload 11
        // 1710: ldc_w -514734608
        // 1713: ixor
        // 1714: iload 11
        // 1716: iload 12
        // 1718: ixor
        // 1719: iadd
        // 171a: imul
        // 171b: iload 11
        // 171d: iload 10
        // 171f: ixor
        // 1720: irem
        // 1721: ifeq 1726
        // 1724: aconst_null
        // 1725: athrow
        // 1726: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1729: ldc2_w 6068386397339484512
        // 172c: iload 11
        // 172e: ldc_w -514388734
        // 1731: ixor
        // 1732: iload 11
        // 1734: ldc_w -514733925
        // 1737: ixor
        // 1738: iadd
        // 1739: ifge 173e
        // 173c: aconst_null
        // 173d: athrow
        // 173e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1741: goto 344c
        // 1744: ldc_w 1851385122
        // 1747: iload 11
        // 1749: ldc_w -1265485356
        // 174c: ixor
        // 174d: iload 11
        // 174f: ldc_w -514738251
        // 1752: ixor
        // 1753: iload 11
        // 1755: iload 12
        // 1757: ixor
        // 1758: ior
        // 1759: ifne 175e
        // 175c: aconst_null
        // 175d: athrow
        // 175e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1761: ldc2_w 2786258311714672785
        // 1764: iload 11
        // 1766: ldc_w -514050357
        // 1769: ixor
        // 176a: iload 11
        // 176c: ldc_w -514377086
        // 176f: ixor
        // 1770: iadd
        // 1771: ifge 1776
        // 1774: aconst_null
        // 1775: athrow
        // 1776: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1779: goto 344c
        // 177c: ldc_w 1851385121
        // 177f: iload 11
        // 1781: ldc_w 1310324622
        // 1784: ixor
        // 1785: iload 11
        // 1787: ldc_w -514736968
        // 178a: ixor
        // 178b: iload 11
        // 178d: iload 12
        // 178f: ixor
        // 1790: ior
        // 1791: ifne 1796
        // 1794: aconst_null
        // 1795: athrow
        // 1796: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1799: ldc2_w 7034161825793519330
        // 179c: iload 11
        // 179e: ldc_w -514738709
        // 17a1: ixor
        // 17a2: iload 11
        // 17a4: iload 12
        // 17a6: ixor
        // 17a7: ior
        // 17a8: ifne 17ad
        // 17ab: aconst_null
        // 17ac: athrow
        // 17ad: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 17b0: goto 344c
        // 17b3: ldc_w 1851385120
        // 17b6: iload 11
        // 17b8: ldc_w 1169500430
        // 17bb: ixor
        // 17bc: iload 11
        // 17be: ldc_w -514734956
        // 17c1: ixor
        // 17c2: iload 11
        // 17c4: ldc_w -514734956
        // 17c7: ixor
        // 17c8: iload 11
        // 17ca: iload 12
        // 17cc: ixor
        // 17cd: iadd
        // 17ce: imul
        // 17cf: iload 11
        // 17d1: iload 10
        // 17d3: ixor
        // 17d4: irem
        // 17d5: ifeq 17da
        // 17d8: aconst_null
        // 17d9: athrow
        // 17da: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 17dd: ldc2_w 7560182067332400277
        // 17e0: iload 11
        // 17e2: ldc_w -514734901
        // 17e5: ixor
        // 17e6: iload 11
        // 17e8: ldc_w -514783230
        // 17eb: ixor
        // 17ec: iadd
        // 17ed: ifge 17f2
        // 17f0: aconst_null
        // 17f1: athrow
        // 17f2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 17f5: goto 344c
        // 17f8: ldc_w 1851385127
        // 17fb: iload 11
        // 17fd: ldc_w -1104216941
        // 1800: ixor
        // 1801: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1804: ldc2_w 3656942553298059390
        // 1807: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 180a: goto 344c
        // 180d: ldc_w 1851385126
        // 1810: iload 11
        // 1812: ldc_w 224155547
        // 1815: ixor
        // 1816: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1819: ldc2_w 8500906552007631632
        // 181c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 181f: goto 344c
        // 1822: ldc_w 1851385125
        // 1825: iload 11
        // 1827: ldc_w 1605977818
        // 182a: ixor
        // 182b: iload 11
        // 182d: ldc_w -514085377
        // 1830: ixor
        // 1831: iload 11
        // 1833: ldc_w -514709310
        // 1836: ixor
        // 1837: iadd
        // 1838: ifge 183d
        // 183b: aconst_null
        // 183c: athrow
        // 183d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1840: ldc2_w 3130830280847189472
        // 1843: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1846: goto 344c
        // 1849: ldc_w 1851385124
        // 184c: iload 11
        // 184e: ldc_w -2014797478
        // 1851: ixor
        // 1852: iload 11
        // 1854: ldc_w -514355489
        // 1857: ixor
        // 1858: iload 11
        // 185a: ldc_w -514725198
        // 185d: ixor
        // 185e: iadd
        // 185f: ifge 1864
        // 1862: aconst_null
        // 1863: athrow
        // 1864: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1867: ldc2_w 1493016121190059918
        // 186a: iload 11
        // 186c: ldc_w -514133974
        // 186f: ixor
        // 1870: iload 11
        // 1872: ldc_w -514594049
        // 1875: ixor
        // 1876: iadd
        // 1877: ifge 187c
        // 187a: aconst_null
        // 187b: athrow
        // 187c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 187f: goto 344c
        // 1882: ldc_w 1851385115
        // 1885: iload 11
        // 1887: ldc_w 69881508
        // 188a: ixor
        // 188b: iload 11
        // 188d: ldc_w -514038598
        // 1890: ixor
        // 1891: iload 11
        // 1893: ldc_w -514641765
        // 1896: ixor
        // 1897: iadd
        // 1898: ifge 189d
        // 189b: aconst_null
        // 189c: athrow
        // 189d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 18a0: ldc2_w 2344911173570664619
        // 18a3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 18a6: goto 344c
        // 18a9: ldc_w 1851385114
        // 18ac: iload 11
        // 18ae: ldc_w -1613462292
        // 18b1: ixor
        // 18b2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 18b5: ldc2_w 1653657272934381560
        // 18b8: iload 11
        // 18ba: ldc_w -514734119
        // 18bd: ixor
        // 18be: iload 11
        // 18c0: iload 12
        // 18c2: ixor
        // 18c3: ior
        // 18c4: ifne 18c9
        // 18c7: aconst_null
        // 18c8: athrow
        // 18c9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 18cc: goto 344c
        // 18cf: ldc_w 1851385113
        // 18d2: iload 11
        // 18d4: ldc_w -140814720
        // 18d7: ixor
        // 18d8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 18db: ldc2_w 8695281788190883707
        // 18de: iload 11
        // 18e0: ldc_w -514732581
        // 18e3: ixor
        // 18e4: iload 11
        // 18e6: ldc_w -514690638
        // 18e9: ixor
        // 18ea: iadd
        // 18eb: ifge 18f0
        // 18ee: aconst_null
        // 18ef: athrow
        // 18f0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 18f3: goto 344c
        // 18f6: ldc_w 1851385112
        // 18f9: iload 11
        // 18fb: ldc_w 934457918
        // 18fe: ixor
        // 18ff: iload 11
        // 1901: ldc_w -514734871
        // 1904: ixor
        // 1905: iload 11
        // 1907: ldc_w -514734871
        // 190a: ixor
        // 190b: iload 11
        // 190d: iload 12
        // 190f: ixor
        // 1910: iadd
        // 1911: imul
        // 1912: iload 11
        // 1914: iload 10
        // 1916: ixor
        // 1917: irem
        // 1918: ifeq 191d
        // 191b: aconst_null
        // 191c: athrow
        // 191d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1920: ldc2_w 6639306295907960346
        // 1923: iload 11
        // 1925: ldc_w -514815541
        // 1928: ixor
        // 1929: iload 11
        // 192b: ldc_w -513968677
        // 192e: ixor
        // 192f: iadd
        // 1930: ifge 1935
        // 1933: aconst_null
        // 1934: athrow
        // 1935: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1938: goto 344c
        // 193b: ldc_w 1851385119
        // 193e: iload 11
        // 1940: ldc_w 1092708681
        // 1943: ixor
        // 1944: iload 11
        // 1946: ldc_w -514251070
        // 1949: ixor
        // 194a: iload 11
        // 194c: ldc_w -514737374
        // 194f: ixor
        // 1950: iadd
        // 1951: ifge 1956
        // 1954: aconst_null
        // 1955: athrow
        // 1956: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1959: ldc2_w 7982882490750039682
        // 195c: iload 11
        // 195e: ldc_w -514721154
        // 1961: ixor
        // 1962: iload 11
        // 1964: iload 12
        // 1966: ixor
        // 1967: ior
        // 1968: ifne 196d
        // 196b: aconst_null
        // 196c: athrow
        // 196d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1970: goto 344c
        // 1973: ldc_w 1851385118
        // 1976: iload 11
        // 1978: ldc_w -1765519905
        // 197b: ixor
        // 197c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 197f: ldc2_w 8625343474761546234
        // 1982: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1985: goto 344c
        // 1988: ldc_w 1851385117
        // 198b: iload 11
        // 198d: ldc_w -796196157
        // 1990: ixor
        // 1991: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1994: ldc2_w 1892376793020844617
        // 1997: iload 11
        // 1999: ldc_w -514741504
        // 199c: ixor
        // 199d: iload 11
        // 199f: iload 12
        // 19a1: ixor
        // 19a2: ior
        // 19a3: ifne 19a8
        // 19a6: aconst_null
        // 19a7: athrow
        // 19a8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 19ab: goto 344c
        // 19ae: ldc_w 1851385116
        // 19b1: iload 11
        // 19b3: ldc_w 1887071875
        // 19b6: ixor
        // 19b7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 19ba: ldc2_w 1449670087585450828
        // 19bd: iload 11
        // 19bf: ldc_w -514211358
        // 19c2: ixor
        // 19c3: iload 11
        // 19c5: ldc_w -514773941
        // 19c8: ixor
        // 19c9: iadd
        // 19ca: ifge 19cf
        // 19cd: aconst_null
        // 19ce: athrow
        // 19cf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 19d2: goto 344c
        // 19d5: ldc_w 1851385107
        // 19d8: iload 11
        // 19da: ldc_w 1271841373
        // 19dd: ixor
        // 19de: iload 11
        // 19e0: ldc_w -514739639
        // 19e3: ixor
        // 19e4: iload 11
        // 19e6: iload 12
        // 19e8: ixor
        // 19e9: ior
        // 19ea: ifne 19ef
        // 19ed: aconst_null
        // 19ee: athrow
        // 19ef: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 19f2: ldc2_w 5125752005154459760
        // 19f5: iload 11
        // 19f7: ldc_w -513961518
        // 19fa: ixor
        // 19fb: iload 11
        // 19fd: ldc_w -514481494
        // 1a00: ixor
        // 1a01: iadd
        // 1a02: ifge 1a07
        // 1a05: aconst_null
        // 1a06: athrow
        // 1a07: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1a0a: goto 344c
        // 1a0d: ldc_w 1851385106
        // 1a10: iload 11
        // 1a12: ldc_w 368716933
        // 1a15: ixor
        // 1a16: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1a19: ldc2_w 1693169833497351766
        // 1a1c: iload 11
        // 1a1e: ldc_w -514733728
        // 1a21: ixor
        // 1a22: iload 11
        // 1a24: iload 12
        // 1a26: ixor
        // 1a27: ior
        // 1a28: ifne 1a2d
        // 1a2b: aconst_null
        // 1a2c: athrow
        // 1a2d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1a30: goto 344c
        // 1a33: ldc_w 1851385105
        // 1a36: iload 11
        // 1a38: ldc_w -1256161405
        // 1a3b: ixor
        // 1a3c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1a3f: ldc2_w 2923679626227706599
        // 1a42: iload 11
        // 1a44: ldc_w -514734833
        // 1a47: ixor
        // 1a48: iload 11
        // 1a4a: ldc_w -514734833
        // 1a4d: ixor
        // 1a4e: iload 11
        // 1a50: iload 12
        // 1a52: ixor
        // 1a53: iadd
        // 1a54: imul
        // 1a55: iload 11
        // 1a57: iload 10
        // 1a59: ixor
        // 1a5a: irem
        // 1a5b: ifeq 1a60
        // 1a5e: aconst_null
        // 1a5f: athrow
        // 1a60: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1a63: goto 344c
        // 1a66: ldc_w 1851385104
        // 1a69: iload 11
        // 1a6b: ldc_w 1992188470
        // 1a6e: ixor
        // 1a6f: iload 11
        // 1a71: ldc_w -514734753
        // 1a74: ixor
        // 1a75: iload 11
        // 1a77: ldc_w -514734753
        // 1a7a: ixor
        // 1a7b: iload 11
        // 1a7d: iload 12
        // 1a7f: ixor
        // 1a80: iadd
        // 1a81: imul
        // 1a82: iload 11
        // 1a84: iload 10
        // 1a86: ixor
        // 1a87: irem
        // 1a88: ifeq 1a8d
        // 1a8b: aconst_null
        // 1a8c: athrow
        // 1a8d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1a90: ldc2_w 3815032005257445554
        // 1a93: iload 11
        // 1a95: ldc_w -514556158
        // 1a98: ixor
        // 1a99: iload 11
        // 1a9b: ldc_w -514370085
        // 1a9e: ixor
        // 1a9f: iadd
        // 1aa0: ifge 1aa5
        // 1aa3: aconst_null
        // 1aa4: athrow
        // 1aa5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1aa8: goto 344c
        // 1aab: ldc_w 1851385111
        // 1aae: iload 11
        // 1ab0: ldc_w 712040281
        // 1ab3: ixor
        // 1ab4: iload 11
        // 1ab6: ldc_w -514684806
        // 1ab9: ixor
        // 1aba: iload 11
        // 1abc: ldc_w -514264438
        // 1abf: ixor
        // 1ac0: iadd
        // 1ac1: ifge 1ac6
        // 1ac4: aconst_null
        // 1ac5: athrow
        // 1ac6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1ac9: ldc2_w 6996561438245926771
        // 1acc: iload 11
        // 1ace: ldc_w -514725061
        // 1ad1: ixor
        // 1ad2: iload 11
        // 1ad4: iload 12
        // 1ad6: ixor
        // 1ad7: ior
        // 1ad8: ifne 1add
        // 1adb: aconst_null
        // 1adc: athrow
        // 1add: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1ae0: goto 344c
        // 1ae3: ldc_w 1851385110
        // 1ae6: iload 11
        // 1ae8: ldc_w -736373029
        // 1aeb: ixor
        // 1aec: iload 11
        // 1aee: ldc_w -514734774
        // 1af1: ixor
        // 1af2: iload 11
        // 1af4: ldc_w -514734774
        // 1af7: ixor
        // 1af8: iload 11
        // 1afa: iload 12
        // 1afc: ixor
        // 1afd: iadd
        // 1afe: imul
        // 1aff: iload 11
        // 1b01: iload 10
        // 1b03: ixor
        // 1b04: irem
        // 1b05: ifeq 1b0a
        // 1b08: aconst_null
        // 1b09: athrow
        // 1b0a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1b0d: ldc2_w 668361680320572566
        // 1b10: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1b13: goto 344c
        // 1b16: ldc_w 1851385109
        // 1b19: iload 11
        // 1b1b: ldc_w -1794977017
        // 1b1e: ixor
        // 1b1f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1b22: ldc2_w 7226195571745200674
        // 1b25: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1b28: goto 344c
        // 1b2b: ldc_w 1851385108
        // 1b2e: iload 11
        // 1b30: ldc_w 522870325
        // 1b33: ixor
        // 1b34: iload 11
        // 1b36: ldc_w -514722273
        // 1b39: ixor
        // 1b3a: iload 11
        // 1b3c: ldc_w -514811061
        // 1b3f: ixor
        // 1b40: iadd
        // 1b41: ifge 1b46
        // 1b44: aconst_null
        // 1b45: athrow
        // 1b46: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1b49: ldc2_w 1148632751346585241
        // 1b4c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1b4f: goto 344c
        // 1b52: bipush 3
        // 1b53: goto 344c
        // 1b56: ldc_w 1851385099
        // 1b59: iload 11
        // 1b5b: ldc_w -424716604
        // 1b5e: ixor
        // 1b5f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1b62: ldc2_w 6913458166317152132
        // 1b65: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1b68: goto 344c
        // 1b6b: ldc_w 1851385098
        // 1b6e: iload 11
        // 1b70: ldc_w 641739887
        // 1b73: ixor
        // 1b74: iload 11
        // 1b76: ldc_w -514734933
        // 1b79: ixor
        // 1b7a: iload 11
        // 1b7c: ldc_w -514734933
        // 1b7f: ixor
        // 1b80: iload 11
        // 1b82: iload 12
        // 1b84: ixor
        // 1b85: iadd
        // 1b86: imul
        // 1b87: iload 11
        // 1b89: iload 10
        // 1b8b: ixor
        // 1b8c: irem
        // 1b8d: ifeq 1b92
        // 1b90: aconst_null
        // 1b91: athrow
        // 1b92: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1b95: ldc2_w 538057995982112659
        // 1b98: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1b9b: goto 344c
        // 1b9e: ldc_w 1851385097
        // 1ba1: iload 11
        // 1ba3: ldc_w 1670231594
        // 1ba6: ixor
        // 1ba7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1baa: ldc2_w 4514659022290522069
        // 1bad: iload 11
        // 1baf: ldc_w -514711318
        // 1bb2: ixor
        // 1bb3: iload 11
        // 1bb5: ldc_w -514781806
        // 1bb8: ixor
        // 1bb9: iadd
        // 1bba: ifge 1bbf
        // 1bbd: aconst_null
        // 1bbe: athrow
        // 1bbf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1bc2: goto 344c
        // 1bc5: ldc_w 1851385096
        // 1bc8: iload 11
        // 1bca: ldc_w 1705901122
        // 1bcd: ixor
        // 1bce: iload 11
        // 1bd0: ldc_w -514492446
        // 1bd3: ixor
        // 1bd4: iload 11
        // 1bd6: ldc_w -514620197
        // 1bd9: ixor
        // 1bda: iadd
        // 1bdb: ifge 1be0
        // 1bde: aconst_null
        // 1bdf: athrow
        // 1be0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1be3: ldc2_w 6455900687354167042
        // 1be6: iload 11
        // 1be8: ldc_w -514734592
        // 1beb: ixor
        // 1bec: iload 11
        // 1bee: iload 12
        // 1bf0: ixor
        // 1bf1: ior
        // 1bf2: ifne 1bf7
        // 1bf5: aconst_null
        // 1bf6: athrow
        // 1bf7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1bfa: goto 344c
        // 1bfd: ldc_w 1851385103
        // 1c00: iload 11
        // 1c02: ldc_w 263684779
        // 1c05: ixor
        // 1c06: iload 11
        // 1c08: ldc_w -514747154
        // 1c0b: ixor
        // 1c0c: iload 11
        // 1c0e: iload 12
        // 1c10: ixor
        // 1c11: ior
        // 1c12: ifne 1c17
        // 1c15: aconst_null
        // 1c16: athrow
        // 1c17: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1c1a: ldc2_w 1248163787863348778
        // 1c1d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1c20: goto 344c
        // 1c23: ldc_w 1851385102
        // 1c26: iload 11
        // 1c28: ldc_w 221172043
        // 1c2b: ixor
        // 1c2c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1c2f: ldc2_w 3605476365937905690
        // 1c32: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1c35: goto 344c
        // 1c38: ldc_w 1851385101
        // 1c3b: iload 11
        // 1c3d: ldc_w 442613435
        // 1c40: ixor
        // 1c41: iload 11
        // 1c43: ldc_w -514735606
        // 1c46: ixor
        // 1c47: iload 11
        // 1c49: iload 12
        // 1c4b: ixor
        // 1c4c: ior
        // 1c4d: ifne 1c52
        // 1c50: aconst_null
        // 1c51: athrow
        // 1c52: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1c55: ldc2_w 5622364263383581231
        // 1c58: iload 11
        // 1c5a: ldc_w -514740311
        // 1c5d: ixor
        // 1c5e: iload 11
        // 1c60: iload 12
        // 1c62: ixor
        // 1c63: ior
        // 1c64: ifne 1c69
        // 1c67: aconst_null
        // 1c68: athrow
        // 1c69: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1c6c: goto 344c
        // 1c6f: ldc_w 1851385100
        // 1c72: iload 11
        // 1c74: ldc_w 1548412586
        // 1c77: ixor
        // 1c78: iload 11
        // 1c7a: ldc_w -514735742
        // 1c7d: ixor
        // 1c7e: iload 11
        // 1c80: ldc_w -514458593
        // 1c83: ixor
        // 1c84: iadd
        // 1c85: ifge 1c8a
        // 1c88: aconst_null
        // 1c89: athrow
        // 1c8a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1c8d: ldc2_w 3548881621496647106
        // 1c90: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1c93: goto 344c
        // 1c96: ldc_w 1851385091
        // 1c99: iload 11
        // 1c9b: ldc_w 847978058
        // 1c9e: ixor
        // 1c9f: iload 11
        // 1ca1: ldc_w -514734635
        // 1ca4: ixor
        // 1ca5: iload 11
        // 1ca7: ldc_w -514734635
        // 1caa: ixor
        // 1cab: iload 11
        // 1cad: iload 12
        // 1caf: ixor
        // 1cb0: iadd
        // 1cb1: imul
        // 1cb2: iload 11
        // 1cb4: iload 10
        // 1cb6: ixor
        // 1cb7: irem
        // 1cb8: ifeq 1cbd
        // 1cbb: aconst_null
        // 1cbc: athrow
        // 1cbd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1cc0: ldc2_w 6119890757336731433
        // 1cc3: iload 11
        // 1cc5: ldc_w -514014261
        // 1cc8: ixor
        // 1cc9: iload 11
        // 1ccb: ldc_w -514548261
        // 1cce: ixor
        // 1ccf: iadd
        // 1cd0: ifge 1cd5
        // 1cd3: aconst_null
        // 1cd4: athrow
        // 1cd5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1cd8: goto 344c
        // 1cdb: ldc_w 1851385090
        // 1cde: iload 11
        // 1ce0: ldc_w 777642907
        // 1ce3: ixor
        // 1ce4: iload 11
        // 1ce6: ldc_w -514723424
        // 1ce9: ixor
        // 1cea: iload 11
        // 1cec: iload 12
        // 1cee: ixor
        // 1cef: ior
        // 1cf0: ifne 1cf5
        // 1cf3: aconst_null
        // 1cf4: athrow
        // 1cf5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1cf8: ldc2_w 5302047889766724749
        // 1cfb: iload 11
        // 1cfd: ldc_w -514752208
        // 1d00: ixor
        // 1d01: iload 11
        // 1d03: iload 12
        // 1d05: ixor
        // 1d06: ior
        // 1d07: ifne 1d0c
        // 1d0a: aconst_null
        // 1d0b: athrow
        // 1d0c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1d0f: goto 344c
        // 1d12: ldc_w 1851385089
        // 1d15: iload 11
        // 1d17: ldc_w 672423449
        // 1d1a: ixor
        // 1d1b: iload 11
        // 1d1d: ldc_w -514734920
        // 1d20: ixor
        // 1d21: iload 11
        // 1d23: ldc_w -514734920
        // 1d26: ixor
        // 1d27: iload 11
        // 1d29: iload 12
        // 1d2b: ixor
        // 1d2c: iadd
        // 1d2d: imul
        // 1d2e: iload 11
        // 1d30: iload 10
        // 1d32: ixor
        // 1d33: irem
        // 1d34: ifeq 1d39
        // 1d37: aconst_null
        // 1d38: athrow
        // 1d39: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1d3c: ldc2_w 5371051049956660399
        // 1d3f: iload 11
        // 1d41: ldc_w -514352385
        // 1d44: ixor
        // 1d45: iload 11
        // 1d47: ldc_w -514735830
        // 1d4a: ixor
        // 1d4b: iadd
        // 1d4c: ifge 1d51
        // 1d4f: aconst_null
        // 1d50: athrow
        // 1d51: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1d54: goto 344c
        // 1d57: ldc_w 1851385088
        // 1d5a: iload 11
        // 1d5c: ldc_w -2060784871
        // 1d5f: ixor
        // 1d60: iload 11
        // 1d62: ldc_w -514720969
        // 1d65: ixor
        // 1d66: iload 11
        // 1d68: iload 12
        // 1d6a: ixor
        // 1d6b: ior
        // 1d6c: ifne 1d71
        // 1d6f: aconst_null
        // 1d70: athrow
        // 1d71: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1d74: ldc2_w 936907334724398336
        // 1d77: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1d7a: goto 344c
        // 1d7d: ldc_w 1851385095
        // 1d80: iload 11
        // 1d82: ldc_w 365725790
        // 1d85: ixor
        // 1d86: iload 11
        // 1d88: ldc_w -514834789
        // 1d8b: ixor
        // 1d8c: iload 11
        // 1d8e: ldc_w -514606773
        // 1d91: ixor
        // 1d92: iadd
        // 1d93: ifge 1d98
        // 1d96: aconst_null
        // 1d97: athrow
        // 1d98: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1d9b: ldc2_w 5076874966482041572
        // 1d9e: iload 11
        // 1da0: ldc_w -514746307
        // 1da3: ixor
        // 1da4: iload 11
        // 1da6: iload 12
        // 1da8: ixor
        // 1da9: ior
        // 1daa: ifne 1daf
        // 1dad: aconst_null
        // 1dae: athrow
        // 1daf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1db2: goto 344c
        // 1db5: ldc_w 1851385094
        // 1db8: iload 11
        // 1dba: ldc_w 1826041375
        // 1dbd: ixor
        // 1dbe: iload 11
        // 1dc0: ldc_w -514728479
        // 1dc3: ixor
        // 1dc4: iload 11
        // 1dc6: iload 12
        // 1dc8: ixor
        // 1dc9: ior
        // 1dca: ifne 1dcf
        // 1dcd: aconst_null
        // 1dce: athrow
        // 1dcf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1dd2: ldc2_w 7432832432414275920
        // 1dd5: iload 11
        // 1dd7: ldc_w -514734696
        // 1dda: ixor
        // 1ddb: iload 11
        // 1ddd: ldc_w -514734696
        // 1de0: ixor
        // 1de1: iload 11
        // 1de3: iload 12
        // 1de5: ixor
        // 1de6: iadd
        // 1de7: imul
        // 1de8: iload 11
        // 1dea: iload 10
        // 1dec: ixor
        // 1ded: irem
        // 1dee: ifeq 1df3
        // 1df1: aconst_null
        // 1df2: athrow
        // 1df3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1df6: goto 344c
        // 1df9: ldc_w 1851385093
        // 1dfc: iload 11
        // 1dfe: ldc_w 427392845
        // 1e01: ixor
        // 1e02: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1e05: ldc2_w 3578026698797224951
        // 1e08: iload 11
        // 1e0a: ldc_w -514564513
        // 1e0d: ixor
        // 1e0e: iload 11
        // 1e10: ldc_w -513943102
        // 1e13: ixor
        // 1e14: iadd
        // 1e15: ifge 1e1a
        // 1e18: aconst_null
        // 1e19: athrow
        // 1e1a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1e1d: goto 344c
        // 1e20: ldc_w 1851385092
        // 1e23: iload 11
        // 1e25: ldc_w 2123016281
        // 1e28: ixor
        // 1e29: iload 11
        // 1e2b: ldc_w -513996469
        // 1e2e: ixor
        // 1e2f: iload 11
        // 1e31: ldc_w -514752638
        // 1e34: ixor
        // 1e35: iadd
        // 1e36: ifge 1e3b
        // 1e39: aconst_null
        // 1e3a: athrow
        // 1e3b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1e3e: ldc2_w 3627257015529782577
        // 1e41: iload 11
        // 1e43: ldc_w -514727306
        // 1e46: ixor
        // 1e47: iload 11
        // 1e49: iload 12
        // 1e4b: ixor
        // 1e4c: ior
        // 1e4d: ifne 1e52
        // 1e50: aconst_null
        // 1e51: athrow
        // 1e52: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1e55: goto 344c
        // 1e58: ldc_w 1851385083
        // 1e5b: iload 11
        // 1e5d: ldc_w 9640186
        // 1e60: ixor
        // 1e61: iload 11
        // 1e63: ldc_w -514734830
        // 1e66: ixor
        // 1e67: iload 11
        // 1e69: ldc_w -514734830
        // 1e6c: ixor
        // 1e6d: iload 11
        // 1e6f: iload 12
        // 1e71: ixor
        // 1e72: iadd
        // 1e73: imul
        // 1e74: iload 11
        // 1e76: iload 10
        // 1e78: ixor
        // 1e79: irem
        // 1e7a: ifeq 1e7f
        // 1e7d: aconst_null
        // 1e7e: athrow
        // 1e7f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1e82: ldc2_w 1769889526897831069
        // 1e85: iload 11
        // 1e87: ldc_w -514508085
        // 1e8a: ixor
        // 1e8b: iload 11
        // 1e8d: ldc_w -514789206
        // 1e90: ixor
        // 1e91: iadd
        // 1e92: ifge 1e97
        // 1e95: aconst_null
        // 1e96: athrow
        // 1e97: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1e9a: goto 344c
        // 1e9d: ldc_w 1851385082
        // 1ea0: iload 11
        // 1ea2: ldc_w 651871634
        // 1ea5: ixor
        // 1ea6: iload 11
        // 1ea8: ldc_w -514736275
        // 1eab: ixor
        // 1eac: iload 11
        // 1eae: iload 12
        // 1eb0: ixor
        // 1eb1: ior
        // 1eb2: ifne 1eb7
        // 1eb5: aconst_null
        // 1eb6: athrow
        // 1eb7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1eba: ldc2_w 5182826145626141930
        // 1ebd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1ec0: goto 344c
        // 1ec3: ldc_w 1851385081
        // 1ec6: iload 11
        // 1ec8: ldc_w -408373334
        // 1ecb: ixor
        // 1ecc: iload 11
        // 1ece: ldc_w -514735047
        // 1ed1: ixor
        // 1ed2: iload 11
        // 1ed4: ldc_w -514735047
        // 1ed7: ixor
        // 1ed8: iload 11
        // 1eda: iload 12
        // 1edc: ixor
        // 1edd: iadd
        // 1ede: imul
        // 1edf: iload 11
        // 1ee1: iload 10
        // 1ee3: ixor
        // 1ee4: irem
        // 1ee5: ifeq 1eea
        // 1ee8: aconst_null
        // 1ee9: athrow
        // 1eea: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1eed: ldc2_w 2502759913337160011
        // 1ef0: iload 11
        // 1ef2: ldc_w -514734750
        // 1ef5: ixor
        // 1ef6: iload 11
        // 1ef8: ldc_w -514734750
        // 1efb: ixor
        // 1efc: iload 11
        // 1efe: iload 12
        // 1f00: ixor
        // 1f01: iadd
        // 1f02: imul
        // 1f03: iload 11
        // 1f05: iload 10
        // 1f07: ixor
        // 1f08: irem
        // 1f09: ifeq 1f0e
        // 1f0c: aconst_null
        // 1f0d: athrow
        // 1f0e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1f11: goto 344c
        // 1f14: ldc_w 1851385080
        // 1f17: iload 11
        // 1f19: ldc_w -119030718
        // 1f1c: ixor
        // 1f1d: iload 11
        // 1f1f: ldc_w -514731683
        // 1f22: ixor
        // 1f23: iload 11
        // 1f25: iload 12
        // 1f27: ixor
        // 1f28: ior
        // 1f29: ifne 1f2e
        // 1f2c: aconst_null
        // 1f2d: athrow
        // 1f2e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1f31: ldc2_w 229677839907022106
        // 1f34: iload 11
        // 1f36: ldc_w -514734900
        // 1f39: ixor
        // 1f3a: iload 11
        // 1f3c: ldc_w -514734900
        // 1f3f: ixor
        // 1f40: iload 11
        // 1f42: iload 12
        // 1f44: ixor
        // 1f45: iadd
        // 1f46: imul
        // 1f47: iload 11
        // 1f49: iload 10
        // 1f4b: ixor
        // 1f4c: irem
        // 1f4d: ifeq 1f52
        // 1f50: aconst_null
        // 1f51: athrow
        // 1f52: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1f55: goto 344c
        // 1f58: ldc_w 1851385087
        // 1f5b: iload 11
        // 1f5d: ldc_w 33454233
        // 1f60: ixor
        // 1f61: iload 11
        // 1f63: ldc_w -514734637
        // 1f66: ixor
        // 1f67: iload 11
        // 1f69: ldc_w -514734637
        // 1f6c: ixor
        // 1f6d: iload 11
        // 1f6f: iload 12
        // 1f71: ixor
        // 1f72: iadd
        // 1f73: imul
        // 1f74: iload 11
        // 1f76: iload 10
        // 1f78: ixor
        // 1f79: irem
        // 1f7a: ifeq 1f7f
        // 1f7d: aconst_null
        // 1f7e: athrow
        // 1f7f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1f82: ldc2_w 8360277536885534250
        // 1f85: iload 11
        // 1f87: ldc_w -514729540
        // 1f8a: ixor
        // 1f8b: iload 11
        // 1f8d: iload 12
        // 1f8f: ixor
        // 1f90: ior
        // 1f91: ifne 1f96
        // 1f94: aconst_null
        // 1f95: athrow
        // 1f96: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1f99: goto 344c
        // 1f9c: ldc_w 1851385086
        // 1f9f: iload 11
        // 1fa1: ldc_w -1842838482
        // 1fa4: ixor
        // 1fa5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1fa8: ldc2_w 8213239279916602291
        // 1fab: iload 11
        // 1fad: ldc_w -514725231
        // 1fb0: ixor
        // 1fb1: iload 11
        // 1fb3: iload 12
        // 1fb5: ixor
        // 1fb6: ior
        // 1fb7: ifne 1fbc
        // 1fba: aconst_null
        // 1fbb: athrow
        // 1fbc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1fbf: goto 344c
        // 1fc2: ldc_w 1851385085
        // 1fc5: iload 11
        // 1fc7: ldc_w 193150032
        // 1fca: ixor
        // 1fcb: iload 11
        // 1fcd: ldc_w -514749827
        // 1fd0: ixor
        // 1fd1: iload 11
        // 1fd3: iload 12
        // 1fd5: ixor
        // 1fd6: ior
        // 1fd7: ifne 1fdc
        // 1fda: aconst_null
        // 1fdb: athrow
        // 1fdc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 1fdf: ldc2_w 1817083201555904686
        // 1fe2: iload 11
        // 1fe4: ldc_w -514720613
        // 1fe7: ixor
        // 1fe8: iload 11
        // 1fea: ldc_w -514458593
        // 1fed: ixor
        // 1fee: iadd
        // 1fef: ifge 1ff4
        // 1ff2: aconst_null
        // 1ff3: athrow
        // 1ff4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 1ff7: goto 344c
        // 1ffa: ldc_w 1851385084
        // 1ffd: iload 11
        // 1fff: ldc_w 281858803
        // 2002: ixor
        // 2003: iload 11
        // 2005: ldc_w -514734765
        // 2008: ixor
        // 2009: iload 11
        // 200b: ldc_w -514734765
        // 200e: ixor
        // 200f: iload 11
        // 2011: iload 12
        // 2013: ixor
        // 2014: iadd
        // 2015: imul
        // 2016: iload 11
        // 2018: iload 10
        // 201a: ixor
        // 201b: irem
        // 201c: ifeq 2021
        // 201f: aconst_null
        // 2020: athrow
        // 2021: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2024: ldc2_w 3480793379886031463
        // 2027: iload 11
        // 2029: ldc_w -514734981
        // 202c: ixor
        // 202d: iload 11
        // 202f: ldc_w -514734981
        // 2032: ixor
        // 2033: iload 11
        // 2035: iload 12
        // 2037: ixor
        // 2038: iadd
        // 2039: imul
        // 203a: iload 11
        // 203c: iload 10
        // 203e: ixor
        // 203f: irem
        // 2040: ifeq 2045
        // 2043: aconst_null
        // 2044: athrow
        // 2045: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2048: goto 344c
        // 204b: ldc_w 1851385075
        // 204e: iload 11
        // 2050: ldc_w 566168136
        // 2053: ixor
        // 2054: iload 11
        // 2056: ldc_w -514517729
        // 2059: ixor
        // 205a: iload 11
        // 205c: ldc_w -514704161
        // 205f: ixor
        // 2060: iadd
        // 2061: ifge 2066
        // 2064: aconst_null
        // 2065: athrow
        // 2066: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2069: ldc2_w 4467420292647725301
        // 206c: iload 11
        // 206e: ldc_w -514726782
        // 2071: ixor
        // 2072: iload 11
        // 2074: ldc_w -514820321
        // 2077: ixor
        // 2078: iadd
        // 2079: ifge 207e
        // 207c: aconst_null
        // 207d: athrow
        // 207e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2081: goto 344c
        // 2084: ldc_w 1851385074
        // 2087: iload 11
        // 2089: ldc_w -222217136
        // 208c: ixor
        // 208d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2090: ldc2_w 2841141425645936312
        // 2093: iload 11
        // 2095: ldc_w -514734745
        // 2098: ixor
        // 2099: iload 11
        // 209b: ldc_w -514734745
        // 209e: ixor
        // 209f: iload 11
        // 20a1: iload 12
        // 20a3: ixor
        // 20a4: iadd
        // 20a5: imul
        // 20a6: iload 11
        // 20a8: iload 10
        // 20aa: ixor
        // 20ab: irem
        // 20ac: ifeq 20b1
        // 20af: aconst_null
        // 20b0: athrow
        // 20b1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 20b4: goto 344c
        // 20b7: ldc_w 1851385073
        // 20ba: iload 11
        // 20bc: ldc_w 1882984241
        // 20bf: ixor
        // 20c0: iload 11
        // 20c2: ldc_w -514747371
        // 20c5: ixor
        // 20c6: iload 11
        // 20c8: iload 12
        // 20ca: ixor
        // 20cb: ior
        // 20cc: ifne 20d1
        // 20cf: aconst_null
        // 20d0: athrow
        // 20d1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 20d4: ldc2_w 1704543810622070140
        // 20d7: iload 11
        // 20d9: ldc_w -514733302
        // 20dc: ixor
        // 20dd: iload 11
        // 20df: iload 12
        // 20e1: ixor
        // 20e2: ior
        // 20e3: ifne 20e8
        // 20e6: aconst_null
        // 20e7: athrow
        // 20e8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 20eb: goto 344c
        // 20ee: ldc_w 1851385072
        // 20f1: iload 11
        // 20f3: ldc_w -1595832812
        // 20f6: ixor
        // 20f7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 20fa: ldc2_w 1918615953096152657
        // 20fd: iload 11
        // 20ff: ldc_w -514734992
        // 2102: ixor
        // 2103: iload 11
        // 2105: ldc_w -514734992
        // 2108: ixor
        // 2109: iload 11
        // 210b: iload 12
        // 210d: ixor
        // 210e: iadd
        // 210f: imul
        // 2110: iload 11
        // 2112: iload 10
        // 2114: ixor
        // 2115: irem
        // 2116: ifeq 211b
        // 2119: aconst_null
        // 211a: athrow
        // 211b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 211e: goto 344c
        // 2121: ldc_w 1851385079
        // 2124: iload 11
        // 2126: ldc_w -2005358787
        // 2129: ixor
        // 212a: iload 11
        // 212c: ldc_w -514735310
        // 212f: ixor
        // 2130: iload 11
        // 2132: ldc_w -514732897
        // 2135: ixor
        // 2136: iadd
        // 2137: ifge 213c
        // 213a: aconst_null
        // 213b: athrow
        // 213c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 213f: ldc2_w 6454582353443415834
        // 2142: iload 11
        // 2144: ldc_w -514800421
        // 2147: ixor
        // 2148: iload 11
        // 214a: ldc_w -514717582
        // 214d: ixor
        // 214e: iadd
        // 214f: ifge 2154
        // 2152: aconst_null
        // 2153: athrow
        // 2154: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2157: goto 344c
        // 215a: ldc_w 1851385078
        // 215d: iload 11
        // 215f: ldc_w -1976964565
        // 2162: ixor
        // 2163: iload 11
        // 2165: ldc_w -514734901
        // 2168: ixor
        // 2169: iload 11
        // 216b: ldc_w -514822366
        // 216e: ixor
        // 216f: iadd
        // 2170: ifge 2175
        // 2173: aconst_null
        // 2174: athrow
        // 2175: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2178: ldc2_w 7658383241124633661
        // 217b: iload 11
        // 217d: ldc_w -514030133
        // 2180: ixor
        // 2181: iload 11
        // 2183: ldc_w -514745397
        // 2186: ixor
        // 2187: iadd
        // 2188: ifge 218d
        // 218b: aconst_null
        // 218c: athrow
        // 218d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2190: goto 344c
        // 2193: ldc_w 1851385077
        // 2196: iload 11
        // 2198: ldc_w -672439310
        // 219b: ixor
        // 219c: iload 11
        // 219e: ldc_w -514748930
        // 21a1: ixor
        // 21a2: iload 11
        // 21a4: iload 12
        // 21a6: ixor
        // 21a7: ior
        // 21a8: ifne 21ad
        // 21ab: aconst_null
        // 21ac: athrow
        // 21ad: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 21b0: ldc2_w 7543436082812627008
        // 21b3: iload 11
        // 21b5: ldc_w -514722208
        // 21b8: ixor
        // 21b9: iload 11
        // 21bb: iload 12
        // 21bd: ixor
        // 21be: ior
        // 21bf: ifne 21c4
        // 21c2: aconst_null
        // 21c3: athrow
        // 21c4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 21c7: goto 344c
        // 21ca: ldc_w 1851385076
        // 21cd: iload 11
        // 21cf: ldc_w 1375127628
        // 21d2: ixor
        // 21d3: iload 11
        // 21d5: ldc_w -514512961
        // 21d8: ixor
        // 21d9: iload 11
        // 21db: ldc_w -514732097
        // 21de: ixor
        // 21df: iadd
        // 21e0: ifge 21e5
        // 21e3: aconst_null
        // 21e4: athrow
        // 21e5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 21e8: ldc2_w 3030242739522364234
        // 21eb: iload 11
        // 21ed: ldc_w -514752181
        // 21f0: ixor
        // 21f1: iload 11
        // 21f3: iload 12
        // 21f5: ixor
        // 21f6: ior
        // 21f7: ifne 21fc
        // 21fa: aconst_null
        // 21fb: athrow
        // 21fc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 21ff: goto 344c
        // 2202: ldc_w 1851385067
        // 2205: iload 11
        // 2207: ldc_w 600134299
        // 220a: ixor
        // 220b: iload 11
        // 220d: ldc_w -514515381
        // 2210: ixor
        // 2211: iload 11
        // 2213: ldc_w -514560998
        // 2216: ixor
        // 2217: iadd
        // 2218: ifge 221d
        // 221b: aconst_null
        // 221c: athrow
        // 221d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2220: ldc2_w 8989151180636576666
        // 2223: iload 11
        // 2225: ldc_w -514734590
        // 2228: ixor
        // 2229: iload 11
        // 222b: ldc_w -514702566
        // 222e: ixor
        // 222f: iadd
        // 2230: ifge 2235
        // 2233: aconst_null
        // 2234: athrow
        // 2235: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2238: goto 344c
        // 223b: ldc_w 1851385066
        // 223e: iload 11
        // 2240: ldc_w -729650529
        // 2243: ixor
        // 2244: iload 11
        // 2246: ldc_w -514734927
        // 2249: ixor
        // 224a: iload 11
        // 224c: ldc_w -514734927
        // 224f: ixor
        // 2250: iload 11
        // 2252: iload 12
        // 2254: ixor
        // 2255: iadd
        // 2256: imul
        // 2257: iload 11
        // 2259: iload 10
        // 225b: ixor
        // 225c: irem
        // 225d: ifeq 2262
        // 2260: aconst_null
        // 2261: athrow
        // 2262: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2265: ldc2_w 2401834871773334691
        // 2268: iload 11
        // 226a: ldc_w -514734700
        // 226d: ixor
        // 226e: iload 11
        // 2270: ldc_w -514734700
        // 2273: ixor
        // 2274: iload 11
        // 2276: iload 12
        // 2278: ixor
        // 2279: iadd
        // 227a: imul
        // 227b: iload 11
        // 227d: iload 10
        // 227f: ixor
        // 2280: irem
        // 2281: ifeq 2286
        // 2284: aconst_null
        // 2285: athrow
        // 2286: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2289: goto 344c
        // 228c: ldc_w 1851385065
        // 228f: iload 11
        // 2291: ldc_w 856322692
        // 2294: ixor
        // 2295: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2298: ldc2_w 5356195664890259066
        // 229b: iload 11
        // 229d: ldc_w -514681038
        // 22a0: ixor
        // 22a1: iload 11
        // 22a3: ldc_w -514734133
        // 22a6: ixor
        // 22a7: iadd
        // 22a8: ifge 22ad
        // 22ab: aconst_null
        // 22ac: athrow
        // 22ad: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 22b0: goto 344c
        // 22b3: ldc_w 1851385064
        // 22b6: iload 11
        // 22b8: ldc_w -252602890
        // 22bb: ixor
        // 22bc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 22bf: ldc2_w 5591076086869609867
        // 22c2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 22c5: goto 344c
        // 22c8: ldc_w 1851385071
        // 22cb: iload 11
        // 22cd: ldc_w 1593308834
        // 22d0: ixor
        // 22d1: iload 11
        // 22d3: ldc_w -514772286
        // 22d6: ixor
        // 22d7: iload 11
        // 22d9: ldc_w -514753153
        // 22dc: ixor
        // 22dd: iadd
        // 22de: ifge 22e3
        // 22e1: aconst_null
        // 22e2: athrow
        // 22e3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 22e6: ldc2_w 583982664044552521
        // 22e9: iload 11
        // 22eb: ldc_w -514812545
        // 22ee: ixor
        // 22ef: iload 11
        // 22f1: ldc_w -514788737
        // 22f4: ixor
        // 22f5: iadd
        // 22f6: ifge 22fb
        // 22f9: aconst_null
        // 22fa: athrow
        // 22fb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 22fe: goto 344c
        // 2301: ldc_w 1851385070
        // 2304: iload 11
        // 2306: ldc_w -241442994
        // 2309: ixor
        // 230a: iload 11
        // 230c: ldc_w -514734969
        // 230f: ixor
        // 2310: iload 11
        // 2312: ldc_w -514734969
        // 2315: ixor
        // 2316: iload 11
        // 2318: iload 12
        // 231a: ixor
        // 231b: iadd
        // 231c: imul
        // 231d: iload 11
        // 231f: iload 10
        // 2321: ixor
        // 2322: irem
        // 2323: ifeq 2328
        // 2326: aconst_null
        // 2327: athrow
        // 2328: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 232b: ldc2_w 7795253495524347850
        // 232e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2331: goto 344c
        // 2334: ldc_w 1851385069
        // 2337: iload 11
        // 2339: ldc_w 1914910661
        // 233c: ixor
        // 233d: iload 11
        // 233f: ldc_w -514735280
        // 2342: ixor
        // 2343: iload 11
        // 2345: iload 12
        // 2347: ixor
        // 2348: ior
        // 2349: ifne 234e
        // 234c: aconst_null
        // 234d: athrow
        // 234e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2351: ldc2_w 6170945113851380284
        // 2354: iload 11
        // 2356: ldc_w -514734975
        // 2359: ixor
        // 235a: iload 11
        // 235c: ldc_w -514734975
        // 235f: ixor
        // 2360: iload 11
        // 2362: iload 12
        // 2364: ixor
        // 2365: iadd
        // 2366: imul
        // 2367: iload 11
        // 2369: iload 10
        // 236b: ixor
        // 236c: irem
        // 236d: ifeq 2372
        // 2370: aconst_null
        // 2371: athrow
        // 2372: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2375: goto 344c
        // 2378: ldc_w 1851385068
        // 237b: iload 11
        // 237d: ldc_w -1101180508
        // 2380: ixor
        // 2381: iload 11
        // 2383: ldc_w -514728460
        // 2386: ixor
        // 2387: iload 11
        // 2389: iload 12
        // 238b: ixor
        // 238c: ior
        // 238d: ifne 2392
        // 2390: aconst_null
        // 2391: athrow
        // 2392: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2395: ldc2_w 8684530706816948321
        // 2398: iload 11
        // 239a: ldc_w -514734892
        // 239d: ixor
        // 239e: iload 11
        // 23a0: ldc_w -514734892
        // 23a3: ixor
        // 23a4: iload 11
        // 23a6: iload 12
        // 23a8: ixor
        // 23a9: iadd
        // 23aa: imul
        // 23ab: iload 11
        // 23ad: iload 10
        // 23af: ixor
        // 23b0: irem
        // 23b1: ifeq 23b6
        // 23b4: aconst_null
        // 23b5: athrow
        // 23b6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 23b9: goto 344c
        // 23bc: ldc_w 1851385059
        // 23bf: iload 11
        // 23c1: ldc_w 1428707949
        // 23c4: ixor
        // 23c5: iload 11
        // 23c7: ldc_w -514749559
        // 23ca: ixor
        // 23cb: iload 11
        // 23cd: iload 12
        // 23cf: ixor
        // 23d0: ior
        // 23d1: ifne 23d6
        // 23d4: aconst_null
        // 23d5: athrow
        // 23d6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 23d9: ldc2_w 2960956764927128163
        // 23dc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 23df: goto 344c
        // 23e2: bipush 4
        // 23e3: goto 344c
        // 23e6: ldc_w 1851385058
        // 23e9: iload 11
        // 23eb: ldc_w -1904505168
        // 23ee: ixor
        // 23ef: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 23f2: ldc2_w 3695257792121794072
        // 23f5: iload 11
        // 23f7: ldc_w -514734661
        // 23fa: ixor
        // 23fb: iload 11
        // 23fd: ldc_w -514734661
        // 2400: ixor
        // 2401: iload 11
        // 2403: iload 12
        // 2405: ixor
        // 2406: iadd
        // 2407: imul
        // 2408: iload 11
        // 240a: iload 10
        // 240c: ixor
        // 240d: irem
        // 240e: ifeq 2413
        // 2411: aconst_null
        // 2412: athrow
        // 2413: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2416: goto 344c
        // 2419: ldc_w 1851385057
        // 241c: iload 11
        // 241e: ldc_w 265514537
        // 2421: ixor
        // 2422: iload 11
        // 2424: ldc_w -514612366
        // 2427: ixor
        // 2428: iload 11
        // 242a: ldc_w -514640886
        // 242d: ixor
        // 242e: iadd
        // 242f: ifge 2434
        // 2432: aconst_null
        // 2433: athrow
        // 2434: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2437: ldc2_w 9207286577794869021
        // 243a: iload 11
        // 243c: ldc_w -514733238
        // 243f: ixor
        // 2440: iload 11
        // 2442: iload 12
        // 2444: ixor
        // 2445: ior
        // 2446: ifne 244b
        // 2449: aconst_null
        // 244a: athrow
        // 244b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 244e: goto 344c
        // 2451: ldc_w 1851385056
        // 2454: iload 11
        // 2456: ldc_w -698108290
        // 2459: ixor
        // 245a: iload 11
        // 245c: ldc_w -514734676
        // 245f: ixor
        // 2460: iload 11
        // 2462: ldc_w -514734676
        // 2465: ixor
        // 2466: iload 11
        // 2468: iload 12
        // 246a: ixor
        // 246b: iadd
        // 246c: imul
        // 246d: iload 11
        // 246f: iload 10
        // 2471: ixor
        // 2472: irem
        // 2473: ifeq 2478
        // 2476: aconst_null
        // 2477: athrow
        // 2478: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 247b: ldc2_w 1203666066814446126
        // 247e: iload 11
        // 2480: ldc_w -514734977
        // 2483: ixor
        // 2484: iload 11
        // 2486: ldc_w -514734977
        // 2489: ixor
        // 248a: iload 11
        // 248c: iload 12
        // 248e: ixor
        // 248f: iadd
        // 2490: imul
        // 2491: iload 11
        // 2493: iload 10
        // 2495: ixor
        // 2496: irem
        // 2497: ifeq 249c
        // 249a: aconst_null
        // 249b: athrow
        // 249c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 249f: goto 344c
        // 24a2: ldc_w 1851385063
        // 24a5: iload 11
        // 24a7: ldc_w 2069350365
        // 24aa: ixor
        // 24ab: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 24ae: ldc2_w 7057727318995071548
        // 24b1: iload 11
        // 24b3: ldc_w -514734777
        // 24b6: ixor
        // 24b7: iload 11
        // 24b9: ldc_w -514734777
        // 24bc: ixor
        // 24bd: iload 11
        // 24bf: iload 12
        // 24c1: ixor
        // 24c2: iadd
        // 24c3: imul
        // 24c4: iload 11
        // 24c6: iload 10
        // 24c8: ixor
        // 24c9: irem
        // 24ca: ifeq 24cf
        // 24cd: aconst_null
        // 24ce: athrow
        // 24cf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 24d2: goto 344c
        // 24d5: ldc_w 1851385062
        // 24d8: iload 11
        // 24da: ldc_w 880901437
        // 24dd: ixor
        // 24de: iload 11
        // 24e0: ldc_w -514734918
        // 24e3: ixor
        // 24e4: iload 11
        // 24e6: ldc_w -514734918
        // 24e9: ixor
        // 24ea: iload 11
        // 24ec: iload 12
        // 24ee: ixor
        // 24ef: iadd
        // 24f0: imul
        // 24f1: iload 11
        // 24f3: iload 10
        // 24f5: ixor
        // 24f6: irem
        // 24f7: ifeq 24fc
        // 24fa: aconst_null
        // 24fb: athrow
        // 24fc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 24ff: ldc2_w 6499223300376161239
        // 2502: iload 11
        // 2504: ldc_w -514792526
        // 2507: ixor
        // 2508: iload 11
        // 250a: ldc_w -514178814
        // 250d: ixor
        // 250e: iadd
        // 250f: ifge 2514
        // 2512: aconst_null
        // 2513: athrow
        // 2514: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2517: goto 344c
        // 251a: ldc_w 1851385061
        // 251d: iload 11
        // 251f: ldc_w -709755545
        // 2522: ixor
        // 2523: iload 11
        // 2525: ldc_w -514735010
        // 2528: ixor
        // 2529: iload 11
        // 252b: ldc_w -514735010
        // 252e: ixor
        // 252f: iload 11
        // 2531: iload 12
        // 2533: ixor
        // 2534: iadd
        // 2535: imul
        // 2536: iload 11
        // 2538: iload 10
        // 253a: ixor
        // 253b: irem
        // 253c: ifeq 2541
        // 253f: aconst_null
        // 2540: athrow
        // 2541: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2544: ldc2_w 3926885816857311428
        // 2547: iload 11
        // 2549: ldc_w -514734845
        // 254c: ixor
        // 254d: iload 11
        // 254f: ldc_w -514734845
        // 2552: ixor
        // 2553: iload 11
        // 2555: iload 12
        // 2557: ixor
        // 2558: iadd
        // 2559: imul
        // 255a: iload 11
        // 255c: iload 10
        // 255e: ixor
        // 255f: irem
        // 2560: ifeq 2565
        // 2563: aconst_null
        // 2564: athrow
        // 2565: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2568: goto 344c
        // 256b: ldc_w 1851385060
        // 256e: iload 11
        // 2570: ldc_w 1372950275
        // 2573: ixor
        // 2574: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2577: ldc2_w 7802892724427186019
        // 257a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 257d: goto 344c
        // 2580: ldc_w 1851385051
        // 2583: iload 11
        // 2585: ldc_w -1751870124
        // 2588: ixor
        // 2589: iload 11
        // 258b: ldc_w -514744646
        // 258e: ixor
        // 258f: iload 11
        // 2591: iload 12
        // 2593: ixor
        // 2594: ior
        // 2595: ifne 259a
        // 2598: aconst_null
        // 2599: athrow
        // 259a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 259d: ldc2_w 901386071651896083
        // 25a0: iload 11
        // 25a2: iload 10
        // 25a4: ixor
        // 25a5: iload 11
        // 25a7: iload 10
        // 25a9: ixor
        // 25aa: iload 11
        // 25ac: iload 12
        // 25ae: ixor
        // 25af: iadd
        // 25b0: imul
        // 25b1: iload 11
        // 25b3: iload 10
        // 25b5: ixor
        // 25b6: irem
        // 25b7: ifeq 25bc
        // 25ba: aconst_null
        // 25bb: athrow
        // 25bc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 25bf: goto 344c
        // 25c2: ldc_w 1851385050
        // 25c5: iload 11
        // 25c7: ldc_w -1737438544
        // 25ca: ixor
        // 25cb: iload 11
        // 25cd: ldc_w -514734641
        // 25d0: ixor
        // 25d1: iload 11
        // 25d3: ldc_w -514734641
        // 25d6: ixor
        // 25d7: iload 11
        // 25d9: iload 12
        // 25db: ixor
        // 25dc: iadd
        // 25dd: imul
        // 25de: iload 11
        // 25e0: iload 10
        // 25e2: ixor
        // 25e3: irem
        // 25e4: ifeq 25e9
        // 25e7: aconst_null
        // 25e8: athrow
        // 25e9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 25ec: ldc2_w 1017258178973298305
        // 25ef: iload 11
        // 25f1: ldc_w -514518286
        // 25f4: ixor
        // 25f5: iload 11
        // 25f7: ldc_w -514786302
        // 25fa: ixor
        // 25fb: iadd
        // 25fc: ifge 2601
        // 25ff: aconst_null
        // 2600: athrow
        // 2601: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2604: goto 344c
        // 2607: ldc_w 1851385049
        // 260a: iload 11
        // 260c: ldc_w -886460824
        // 260f: ixor
        // 2610: iload 11
        // 2612: ldc_w -514743534
        // 2615: ixor
        // 2616: iload 11
        // 2618: ldc_w -514567918
        // 261b: ixor
        // 261c: iadd
        // 261d: ifge 2622
        // 2620: aconst_null
        // 2621: athrow
        // 2622: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2625: ldc2_w 8505415937367642529
        // 2628: iload 11
        // 262a: ldc_w -514737055
        // 262d: ixor
        // 262e: iload 11
        // 2630: iload 12
        // 2632: ixor
        // 2633: ior
        // 2634: ifne 2639
        // 2637: aconst_null
        // 2638: athrow
        // 2639: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 263c: goto 344c
        // 263f: ldc_w 1851385048
        // 2642: iload 11
        // 2644: ldc_w 512825496
        // 2647: ixor
        // 2648: iload 11
        // 264a: ldc_w -514734709
        // 264d: ixor
        // 264e: iload 11
        // 2650: ldc_w -514734709
        // 2653: ixor
        // 2654: iload 11
        // 2656: iload 12
        // 2658: ixor
        // 2659: iadd
        // 265a: imul
        // 265b: iload 11
        // 265d: iload 10
        // 265f: ixor
        // 2660: irem
        // 2661: ifeq 2666
        // 2664: aconst_null
        // 2665: athrow
        // 2666: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2669: ldc2_w 2939424382721247983
        // 266c: iload 11
        // 266e: ldc_w -514734611
        // 2671: ixor
        // 2672: iload 11
        // 2674: ldc_w -514734611
        // 2677: ixor
        // 2678: iload 11
        // 267a: iload 12
        // 267c: ixor
        // 267d: iadd
        // 267e: imul
        // 267f: iload 11
        // 2681: iload 10
        // 2683: ixor
        // 2684: irem
        // 2685: ifeq 268a
        // 2688: aconst_null
        // 2689: athrow
        // 268a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 268d: goto 344c
        // 2690: ldc_w 1851385055
        // 2693: iload 11
        // 2695: ldc_w 542704784
        // 2698: ixor
        // 2699: iload 11
        // 269b: ldc_w -514719850
        // 269e: ixor
        // 269f: iload 11
        // 26a1: iload 12
        // 26a3: ixor
        // 26a4: ior
        // 26a5: ifne 26aa
        // 26a8: aconst_null
        // 26a9: athrow
        // 26aa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 26ad: ldc2_w 1721828845757680502
        // 26b0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 26b3: goto 344c
        // 26b6: ldc_w 1851385054
        // 26b9: iload 11
        // 26bb: ldc_w -284277747
        // 26be: ixor
        // 26bf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 26c2: ldc2_w 4405228343403693322
        // 26c5: iload 11
        // 26c7: ldc_w -514734190
        // 26ca: ixor
        // 26cb: iload 11
        // 26cd: ldc_w -514846902
        // 26d0: ixor
        // 26d1: iadd
        // 26d2: ifge 26d7
        // 26d5: aconst_null
        // 26d6: athrow
        // 26d7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 26da: goto 344c
        // 26dd: ldc_w 1851385053
        // 26e0: iload 11
        // 26e2: ldc_w 501812792
        // 26e5: ixor
        // 26e6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 26e9: ldc2_w 7115255299968643068
        // 26ec: iload 11
        // 26ee: ldc_w -514741587
        // 26f1: ixor
        // 26f2: iload 11
        // 26f4: iload 12
        // 26f6: ixor
        // 26f7: ior
        // 26f8: ifne 26fd
        // 26fb: aconst_null
        // 26fc: athrow
        // 26fd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2700: goto 344c
        // 2703: ldc_w 1851385052
        // 2706: iload 11
        // 2708: ldc_w -983860074
        // 270b: ixor
        // 270c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 270f: ldc2_w 6254315206108452686
        // 2712: iload 11
        // 2714: ldc_w -514724604
        // 2717: ixor
        // 2718: iload 11
        // 271a: iload 12
        // 271c: ixor
        // 271d: ior
        // 271e: ifne 2723
        // 2721: aconst_null
        // 2722: athrow
        // 2723: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2726: goto 344c
        // 2729: ldc_w 1851385043
        // 272c: iload 11
        // 272e: ldc_w -1329675183
        // 2731: ixor
        // 2732: iload 11
        // 2734: ldc_w -514735002
        // 2737: ixor
        // 2738: iload 11
        // 273a: ldc_w -514735002
        // 273d: ixor
        // 273e: iload 11
        // 2740: iload 12
        // 2742: ixor
        // 2743: iadd
        // 2744: imul
        // 2745: iload 11
        // 2747: iload 10
        // 2749: ixor
        // 274a: irem
        // 274b: ifeq 2750
        // 274e: aconst_null
        // 274f: athrow
        // 2750: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2753: ldc2_w 1185516947172734812
        // 2756: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2759: goto 344c
        // 275c: ldc_w 1851385042
        // 275f: iload 11
        // 2761: ldc_w -1588698550
        // 2764: ixor
        // 2765: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2768: ldc2_w 2311334954508477721
        // 276b: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 276e: goto 344c
        // 2771: ldc_w 1851385041
        // 2774: iload 11
        // 2776: ldc_w -48548418
        // 2779: ixor
        // 277a: iload 11
        // 277c: ldc_w -514734686
        // 277f: ixor
        // 2780: iload 11
        // 2782: ldc_w -514734686
        // 2785: ixor
        // 2786: iload 11
        // 2788: iload 12
        // 278a: ixor
        // 278b: iadd
        // 278c: imul
        // 278d: iload 11
        // 278f: iload 10
        // 2791: ixor
        // 2792: irem
        // 2793: ifeq 2798
        // 2796: aconst_null
        // 2797: athrow
        // 2798: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 279b: ldc2_w 2456417058098567716
        // 279e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 27a1: goto 344c
        // 27a4: ldc_w 1851385040
        // 27a7: iload 11
        // 27a9: ldc_w 883777257
        // 27ac: ixor
        // 27ad: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 27b0: ldc2_w 1657072073836426551
        // 27b3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 27b6: goto 344c
        // 27b9: ldc_w 1851385047
        // 27bc: iload 11
        // 27be: ldc_w 223360285
        // 27c1: ixor
        // 27c2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 27c5: ldc2_w 3626340941047444784
        // 27c8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 27cb: goto 344c
        // 27ce: ldc_w 1851385046
        // 27d1: iload 11
        // 27d3: ldc_w 1650302691
        // 27d6: ixor
        // 27d7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 27da: ldc2_w 5505560638163451895
        // 27dd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 27e0: goto 344c
        // 27e3: ldc_w 1851385045
        // 27e6: iload 11
        // 27e8: ldc_w -1491193504
        // 27eb: ixor
        // 27ec: iload 11
        // 27ee: ldc_w -514734743
        // 27f1: ixor
        // 27f2: iload 11
        // 27f4: ldc_w -514734743
        // 27f7: ixor
        // 27f8: iload 11
        // 27fa: iload 12
        // 27fc: ixor
        // 27fd: iadd
        // 27fe: imul
        // 27ff: iload 11
        // 2801: iload 10
        // 2803: ixor
        // 2804: irem
        // 2805: ifeq 280a
        // 2808: aconst_null
        // 2809: athrow
        // 280a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 280d: ldc2_w 3545433446742329932
        // 2810: iload 11
        // 2812: ldc_w -513823157
        // 2815: ixor
        // 2816: iload 11
        // 2818: ldc_w -514130049
        // 281b: ixor
        // 281c: iadd
        // 281d: ifge 2822
        // 2820: aconst_null
        // 2821: athrow
        // 2822: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2825: goto 344c
        // 2828: ldc_w 1851385044
        // 282b: iload 11
        // 282d: ldc_w 431566668
        // 2830: ixor
        // 2831: iload 11
        // 2833: ldc_w -513955902
        // 2836: ixor
        // 2837: iload 11
        // 2839: ldc_w -514681697
        // 283c: ixor
        // 283d: iadd
        // 283e: ifge 2843
        // 2841: aconst_null
        // 2842: athrow
        // 2843: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2846: ldc2_w 3860412900494706590
        // 2849: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 284c: goto 344c
        // 284f: ldc_w 1851385035
        // 2852: iload 11
        // 2854: ldc_w -1371255447
        // 2857: ixor
        // 2858: iload 11
        // 285a: ldc_w -514734914
        // 285d: ixor
        // 285e: iload 11
        // 2860: ldc_w -514734914
        // 2863: ixor
        // 2864: iload 11
        // 2866: iload 12
        // 2868: ixor
        // 2869: iadd
        // 286a: imul
        // 286b: iload 11
        // 286d: iload 10
        // 286f: ixor
        // 2870: irem
        // 2871: ifeq 2876
        // 2874: aconst_null
        // 2875: athrow
        // 2876: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2879: ldc2_w 6783702772557907976
        // 287c: iload 11
        // 287e: ldc_w -514747771
        // 2881: ixor
        // 2882: iload 11
        // 2884: iload 12
        // 2886: ixor
        // 2887: ior
        // 2888: ifne 288d
        // 288b: aconst_null
        // 288c: athrow
        // 288d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2890: goto 344c
        // 2893: ldc_w 1851385034
        // 2896: iload 11
        // 2898: ldc_w -1393824324
        // 289b: ixor
        // 289c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 289f: ldc2_w 4538709928565011293
        // 28a2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 28a5: goto 344c
        // 28a8: ldc_w 1851385033
        // 28ab: iload 11
        // 28ad: ldc_w -1104740211
        // 28b0: ixor
        // 28b1: iload 11
        // 28b3: ldc_w -514502197
        // 28b6: ixor
        // 28b7: iload 11
        // 28b9: ldc_w -514778721
        // 28bc: ixor
        // 28bd: iadd
        // 28be: ifge 28c3
        // 28c1: aconst_null
        // 28c2: athrow
        // 28c3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 28c6: ldc2_w 6242336138467670823
        // 28c9: iload 11
        // 28cb: ldc_w -514713462
        // 28ce: ixor
        // 28cf: iload 11
        // 28d1: ldc_w -514643982
        // 28d4: ixor
        // 28d5: iadd
        // 28d6: ifge 28db
        // 28d9: aconst_null
        // 28da: athrow
        // 28db: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 28de: goto 344c
        // 28e1: ldc_w 1851385032
        // 28e4: iload 11
        // 28e6: ldc_w -651955967
        // 28e9: ixor
        // 28ea: iload 11
        // 28ec: ldc_w -514734866
        // 28ef: ixor
        // 28f0: iload 11
        // 28f2: ldc_w -514734866
        // 28f5: ixor
        // 28f6: iload 11
        // 28f8: iload 12
        // 28fa: ixor
        // 28fb: iadd
        // 28fc: imul
        // 28fd: iload 11
        // 28ff: iload 10
        // 2901: ixor
        // 2902: irem
        // 2903: ifeq 2908
        // 2906: aconst_null
        // 2907: athrow
        // 2908: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 290b: ldc2_w 3156398522370283812
        // 290e: iload 11
        // 2910: ldc_w -514730657
        // 2913: ixor
        // 2914: iload 11
        // 2916: iload 12
        // 2918: ixor
        // 2919: ior
        // 291a: ifne 291f
        // 291d: aconst_null
        // 291e: athrow
        // 291f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2922: goto 344c
        // 2925: ldc_w 1851385039
        // 2928: iload 11
        // 292a: ldc_w 2026779623
        // 292d: ixor
        // 292e: iload 11
        // 2930: ldc_w -514734913
        // 2933: ixor
        // 2934: iload 11
        // 2936: ldc_w -514748238
        // 2939: ixor
        // 293a: iadd
        // 293b: ifge 2940
        // 293e: aconst_null
        // 293f: athrow
        // 2940: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2943: ldc2_w 7106376730586164375
        // 2946: iload 11
        // 2948: ldc_w -514820622
        // 294b: ixor
        // 294c: iload 11
        // 294e: ldc_w -514264438
        // 2951: ixor
        // 2952: iadd
        // 2953: ifge 2958
        // 2956: aconst_null
        // 2957: athrow
        // 2958: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 295b: goto 344c
        // 295e: ldc_w 1851385038
        // 2961: iload 11
        // 2963: ldc_w 2135029994
        // 2966: ixor
        // 2967: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 296a: ldc2_w 5339725361252277065
        // 296d: iload 11
        // 296f: ldc_w -514745783
        // 2972: ixor
        // 2973: iload 11
        // 2975: iload 12
        // 2977: ixor
        // 2978: ior
        // 2979: ifne 297e
        // 297c: aconst_null
        // 297d: athrow
        // 297e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2981: goto 344c
        // 2984: ldc_w 1851385037
        // 2987: iload 11
        // 2989: ldc_w 1957087944
        // 298c: ixor
        // 298d: iload 11
        // 298f: ldc_w -514732897
        // 2992: ixor
        // 2993: iload 11
        // 2995: ldc_w -514619430
        // 2998: ixor
        // 2999: iadd
        // 299a: ifge 299f
        // 299d: aconst_null
        // 299e: athrow
        // 299f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 29a2: ldc2_w 2644444112866861494
        // 29a5: iload 11
        // 29a7: ldc_w -514735098
        // 29aa: ixor
        // 29ab: iload 11
        // 29ad: ldc_w -514735098
        // 29b0: ixor
        // 29b1: iload 11
        // 29b3: iload 12
        // 29b5: ixor
        // 29b6: iadd
        // 29b7: imul
        // 29b8: iload 11
        // 29ba: iload 10
        // 29bc: ixor
        // 29bd: irem
        // 29be: ifeq 29c3
        // 29c1: aconst_null
        // 29c2: athrow
        // 29c3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 29c6: goto 344c
        // 29c9: ldc_w 1851385036
        // 29cc: iload 11
        // 29ce: ldc_w -1156652710
        // 29d1: ixor
        // 29d2: iload 11
        // 29d4: ldc_w -514748886
        // 29d7: ixor
        // 29d8: iload 11
        // 29da: iload 12
        // 29dc: ixor
        // 29dd: ior
        // 29de: ifne 29e3
        // 29e1: aconst_null
        // 29e2: athrow
        // 29e3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 29e6: ldc2_w 1994540297145262233
        // 29e9: iload 11
        // 29eb: ldc_w -514731866
        // 29ee: ixor
        // 29ef: iload 11
        // 29f1: iload 12
        // 29f3: ixor
        // 29f4: ior
        // 29f5: ifne 29fa
        // 29f8: aconst_null
        // 29f9: athrow
        // 29fa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 29fd: goto 344c
        // 2a00: ldc_w 1851385027
        // 2a03: iload 11
        // 2a05: ldc_w 376292487
        // 2a08: ixor
        // 2a09: iload 11
        // 2a0b: ldc_w -514735098
        // 2a0e: ixor
        // 2a0f: iload 11
        // 2a11: iload 12
        // 2a13: ixor
        // 2a14: ior
        // 2a15: ifne 2a1a
        // 2a18: aconst_null
        // 2a19: athrow
        // 2a1a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2a1d: ldc2_w 4282837272256314277
        // 2a20: iload 11
        // 2a22: ldc_w -514739979
        // 2a25: ixor
        // 2a26: iload 11
        // 2a28: iload 12
        // 2a2a: ixor
        // 2a2b: ior
        // 2a2c: ifne 2a31
        // 2a2f: aconst_null
        // 2a30: athrow
        // 2a31: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2a34: goto 344c
        // 2a37: ldc_w 1851385026
        // 2a3a: iload 11
        // 2a3c: ldc_w 3608788
        // 2a3f: ixor
        // 2a40: iload 11
        // 2a42: ldc_w -514751517
        // 2a45: ixor
        // 2a46: iload 11
        // 2a48: iload 12
        // 2a4a: ixor
        // 2a4b: ior
        // 2a4c: ifne 2a51
        // 2a4f: aconst_null
        // 2a50: athrow
        // 2a51: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2a54: ldc2_w 4284994449083294095
        // 2a57: iload 11
        // 2a59: ldc_w -514739555
        // 2a5c: ixor
        // 2a5d: iload 11
        // 2a5f: iload 12
        // 2a61: ixor
        // 2a62: ior
        // 2a63: ifne 2a68
        // 2a66: aconst_null
        // 2a67: athrow
        // 2a68: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2a6b: goto 344c
        // 2a6e: ldc_w 1851385025
        // 2a71: iload 11
        // 2a73: ldc_w 993922354
        // 2a76: ixor
        // 2a77: iload 11
        // 2a79: ldc_w -514719884
        // 2a7c: ixor
        // 2a7d: iload 11
        // 2a7f: iload 12
        // 2a81: ixor
        // 2a82: ior
        // 2a83: ifne 2a88
        // 2a86: aconst_null
        // 2a87: athrow
        // 2a88: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2a8b: ldc2_w 2514510285213018969
        // 2a8e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2a91: goto 344c
        // 2a94: ldc_w 1851385024
        // 2a97: iload 11
        // 2a99: ldc_w 1482869885
        // 2a9c: ixor
        // 2a9d: iload 11
        // 2a9f: ldc_w -514730173
        // 2aa2: ixor
        // 2aa3: iload 11
        // 2aa5: iload 12
        // 2aa7: ixor
        // 2aa8: ior
        // 2aa9: ifne 2aae
        // 2aac: aconst_null
        // 2aad: athrow
        // 2aae: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2ab1: ldc2_w 7801766093414227504
        // 2ab4: iload 11
        // 2ab6: ldc_w -514735101
        // 2ab9: ixor
        // 2aba: iload 11
        // 2abc: ldc_w -514735101
        // 2abf: ixor
        // 2ac0: iload 11
        // 2ac2: iload 12
        // 2ac4: ixor
        // 2ac5: iadd
        // 2ac6: imul
        // 2ac7: iload 11
        // 2ac9: iload 10
        // 2acb: ixor
        // 2acc: irem
        // 2acd: ifeq 2ad2
        // 2ad0: aconst_null
        // 2ad1: athrow
        // 2ad2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2ad5: goto 344c
        // 2ad8: ldc_w 1851385031
        // 2adb: iload 11
        // 2add: ldc_w -2123051996
        // 2ae0: ixor
        // 2ae1: iload 11
        // 2ae3: ldc_w -514735066
        // 2ae6: ixor
        // 2ae7: iload 11
        // 2ae9: ldc_w -514735066
        // 2aec: ixor
        // 2aed: iload 11
        // 2aef: iload 12
        // 2af1: ixor
        // 2af2: iadd
        // 2af3: imul
        // 2af4: iload 11
        // 2af6: iload 10
        // 2af8: ixor
        // 2af9: irem
        // 2afa: ifeq 2aff
        // 2afd: aconst_null
        // 2afe: athrow
        // 2aff: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2b02: ldc2_w 588383658261283761
        // 2b05: iload 11
        // 2b07: ldc_w -514748000
        // 2b0a: ixor
        // 2b0b: iload 11
        // 2b0d: iload 12
        // 2b0f: ixor
        // 2b10: ior
        // 2b11: ifne 2b16
        // 2b14: aconst_null
        // 2b15: athrow
        // 2b16: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2b19: goto 344c
        // 2b1c: ldc_w 1851385030
        // 2b1f: iload 11
        // 2b21: ldc_w -31282683
        // 2b24: ixor
        // 2b25: iload 11
        // 2b27: ldc_w -514622821
        // 2b2a: ixor
        // 2b2b: iload 11
        // 2b2d: ldc_w -513983361
        // 2b30: ixor
        // 2b31: iadd
        // 2b32: ifge 2b37
        // 2b35: aconst_null
        // 2b36: athrow
        // 2b37: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2b3a: ldc2_w 8897640933155506418
        // 2b3d: iload 11
        // 2b3f: ldc_w -514772737
        // 2b42: ixor
        // 2b43: iload 11
        // 2b45: ldc_w -514332929
        // 2b48: ixor
        // 2b49: iadd
        // 2b4a: ifge 2b4f
        // 2b4d: aconst_null
        // 2b4e: athrow
        // 2b4f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2b52: goto 344c
        // 2b55: ldc_w 1851385029
        // 2b58: iload 11
        // 2b5a: ldc_w 1260212455
        // 2b5d: ixor
        // 2b5e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2b61: ldc2_w 5479326252277709576
        // 2b64: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2b67: goto 344c
        // 2b6a: ldc_w 1851385028
        // 2b6d: iload 11
        // 2b6f: ldc_w 2095698155
        // 2b72: ixor
        // 2b73: iload 11
        // 2b75: ldc_w -514738831
        // 2b78: ixor
        // 2b79: iload 11
        // 2b7b: iload 12
        // 2b7d: ixor
        // 2b7e: ior
        // 2b7f: ifne 2b84
        // 2b82: aconst_null
        // 2b83: athrow
        // 2b84: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2b87: ldc2_w 2438877489233595141
        // 2b8a: iload 11
        // 2b8c: ldc_w -513941301
        // 2b8f: ixor
        // 2b90: iload 11
        // 2b92: ldc_w -514421262
        // 2b95: ixor
        // 2b96: iadd
        // 2b97: ifge 2b9c
        // 2b9a: aconst_null
        // 2b9b: athrow
        // 2b9c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2b9f: goto 344c
        // 2ba2: ldc_w 1851385019
        // 2ba5: iload 11
        // 2ba7: ldc_w 978857703
        // 2baa: ixor
        // 2bab: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2bae: ldc2_w 1866004679426746846
        // 2bb1: iload 11
        // 2bb3: ldc_w -514250030
        // 2bb6: ixor
        // 2bb7: iload 11
        // 2bb9: ldc_w -514523014
        // 2bbc: ixor
        // 2bbd: iadd
        // 2bbe: ifge 2bc3
        // 2bc1: aconst_null
        // 2bc2: athrow
        // 2bc3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2bc6: goto 344c
        // 2bc9: ldc_w 1851385018
        // 2bcc: iload 11
        // 2bce: ldc_w 1760956783
        // 2bd1: ixor
        // 2bd2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2bd5: ldc2_w 179138705645526664
        // 2bd8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2bdb: goto 344c
        // 2bde: ldc_w 1851385017
        // 2be1: iload 11
        // 2be3: ldc_w -1819016298
        // 2be6: ixor
        // 2be7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2bea: ldc2_w 6979331029739778270
        // 2bed: iload 11
        // 2bef: ldc_w -514625406
        // 2bf2: ixor
        // 2bf3: iload 11
        // 2bf5: ldc_w -514765758
        // 2bf8: ixor
        // 2bf9: iadd
        // 2bfa: ifge 2bff
        // 2bfd: aconst_null
        // 2bfe: athrow
        // 2bff: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2c02: goto 344c
        // 2c05: ldc_w 1851385016
        // 2c08: iload 11
        // 2c0a: ldc_w 2109674603
        // 2c0d: ixor
        // 2c0e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2c11: ldc2_w 8486289267906528515
        // 2c14: iload 11
        // 2c16: ldc_w -514197998
        // 2c19: ixor
        // 2c1a: iload 11
        // 2c1c: ldc_w -514743713
        // 2c1f: ixor
        // 2c20: iadd
        // 2c21: ifge 2c26
        // 2c24: aconst_null
        // 2c25: athrow
        // 2c26: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2c29: goto 344c
        // 2c2c: ldc_w 1851385023
        // 2c2f: iload 11
        // 2c31: ldc_w -1597664920
        // 2c34: ixor
        // 2c35: iload 11
        // 2c37: ldc_w -514734310
        // 2c3a: ixor
        // 2c3b: iload 11
        // 2c3d: ldc_w -514609633
        // 2c40: ixor
        // 2c41: iadd
        // 2c42: ifge 2c47
        // 2c45: aconst_null
        // 2c46: athrow
        // 2c47: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2c4a: ldc2_w 4894362580908098163
        // 2c4d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2c50: goto 344c
        // 2c53: ldc_w 1851385022
        // 2c56: iload 11
        // 2c58: ldc_w 209798947
        // 2c5b: ixor
        // 2c5c: iload 11
        // 2c5e: ldc_w -514735057
        // 2c61: ixor
        // 2c62: iload 11
        // 2c64: ldc_w -514735057
        // 2c67: ixor
        // 2c68: iload 11
        // 2c6a: iload 12
        // 2c6c: ixor
        // 2c6d: iadd
        // 2c6e: imul
        // 2c6f: iload 11
        // 2c71: iload 10
        // 2c73: ixor
        // 2c74: irem
        // 2c75: ifeq 2c7a
        // 2c78: aconst_null
        // 2c79: athrow
        // 2c7a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2c7d: ldc2_w 5168234382165932961
        // 2c80: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2c83: goto 344c
        // 2c86: ldc_w 1851385021
        // 2c89: iload 11
        // 2c8b: ldc_w -1192919915
        // 2c8e: ixor
        // 2c8f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2c92: ldc2_w 2042326043784715706
        // 2c95: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2c98: goto 344c
        // 2c9b: ldc_w 1851385020
        // 2c9e: iload 11
        // 2ca0: ldc_w -756530989
        // 2ca3: ixor
        // 2ca4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2ca7: ldc2_w 7729881386979521878
        // 2caa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2cad: goto 344c
        // 2cb0: ldc_w 1851385011
        // 2cb3: iload 11
        // 2cb5: ldc_w 487790784
        // 2cb8: ixor
        // 2cb9: iload 11
        // 2cbb: ldc_w -514737589
        // 2cbe: ixor
        // 2cbf: iload 11
        // 2cc1: ldc_w -514734942
        // 2cc4: ixor
        // 2cc5: iadd
        // 2cc6: ifge 2ccb
        // 2cc9: aconst_null
        // 2cca: athrow
        // 2ccb: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2cce: ldc2_w 8751891294343450360
        // 2cd1: iload 11
        // 2cd3: ldc_w -514734984
        // 2cd6: ixor
        // 2cd7: iload 11
        // 2cd9: ldc_w -514734984
        // 2cdc: ixor
        // 2cdd: iload 11
        // 2cdf: iload 12
        // 2ce1: ixor
        // 2ce2: iadd
        // 2ce3: imul
        // 2ce4: iload 11
        // 2ce6: iload 10
        // 2ce8: ixor
        // 2ce9: irem
        // 2cea: ifeq 2cef
        // 2ced: aconst_null
        // 2cee: athrow
        // 2cef: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2cf2: goto 344c
        // 2cf5: ldc_w 1851385010
        // 2cf8: iload 11
        // 2cfa: ldc_w -1787961871
        // 2cfd: ixor
        // 2cfe: iload 11
        // 2d00: ldc_w -514618430
        // 2d03: ixor
        // 2d04: iload 11
        // 2d06: ldc_w -513935649
        // 2d09: ixor
        // 2d0a: iadd
        // 2d0b: ifge 2d10
        // 2d0e: aconst_null
        // 2d0f: athrow
        // 2d10: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2d13: ldc2_w 569021711670805073
        // 2d16: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2d19: goto 344c
        // 2d1c: ldc_w 1851385009
        // 2d1f: iload 11
        // 2d21: ldc_w 850842377
        // 2d24: ixor
        // 2d25: iload 11
        // 2d27: ldc_w -514741339
        // 2d2a: ixor
        // 2d2b: iload 11
        // 2d2d: iload 12
        // 2d2f: ixor
        // 2d30: ior
        // 2d31: ifne 2d36
        // 2d34: aconst_null
        // 2d35: athrow
        // 2d36: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2d39: ldc2_w 653909615142798930
        // 2d3c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2d3f: goto 344c
        // 2d42: ldc_w 1851385008
        // 2d45: iload 11
        // 2d47: ldc_w 1839923645
        // 2d4a: ixor
        // 2d4b: iload 11
        // 2d4d: ldc_w -514734610
        // 2d50: ixor
        // 2d51: iload 11
        // 2d53: ldc_w -514734610
        // 2d56: ixor
        // 2d57: iload 11
        // 2d59: iload 12
        // 2d5b: ixor
        // 2d5c: iadd
        // 2d5d: imul
        // 2d5e: iload 11
        // 2d60: iload 10
        // 2d62: ixor
        // 2d63: irem
        // 2d64: ifeq 2d69
        // 2d67: aconst_null
        // 2d68: athrow
        // 2d69: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2d6c: ldc2_w 2279854957774445509
        // 2d6f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2d72: goto 344c
        // 2d75: ldc_w 1851385015
        // 2d78: iload 11
        // 2d7a: ldc_w -1490065123
        // 2d7d: ixor
        // 2d7e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2d81: ldc2_w 3724105294482982152
        // 2d84: iload 11
        // 2d86: ldc_w -514734965
        // 2d89: ixor
        // 2d8a: iload 11
        // 2d8c: ldc_w -514734965
        // 2d8f: ixor
        // 2d90: iload 11
        // 2d92: iload 12
        // 2d94: ixor
        // 2d95: iadd
        // 2d96: imul
        // 2d97: iload 11
        // 2d99: iload 10
        // 2d9b: ixor
        // 2d9c: irem
        // 2d9d: ifeq 2da2
        // 2da0: aconst_null
        // 2da1: athrow
        // 2da2: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2da5: goto 344c
        // 2da8: ldc_w 1851385014
        // 2dab: iload 11
        // 2dad: ldc_w -1344899592
        // 2db0: ixor
        // 2db1: iload 11
        // 2db3: ldc_w -514734611
        // 2db6: ixor
        // 2db7: iload 11
        // 2db9: ldc_w -514734611
        // 2dbc: ixor
        // 2dbd: iload 11
        // 2dbf: iload 12
        // 2dc1: ixor
        // 2dc2: iadd
        // 2dc3: imul
        // 2dc4: iload 11
        // 2dc6: iload 10
        // 2dc8: ixor
        // 2dc9: irem
        // 2dca: ifeq 2dcf
        // 2dcd: aconst_null
        // 2dce: athrow
        // 2dcf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2dd2: ldc2_w 5066818930660256395
        // 2dd5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2dd8: goto 344c
        // 2ddb: ldc_w 1851385013
        // 2dde: iload 11
        // 2de0: ldc_w -1526550157
        // 2de3: ixor
        // 2de4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2de7: ldc2_w 1506523942119590702
        // 2dea: iload 11
        // 2dec: ldc_w -514619430
        // 2def: ixor
        // 2df0: iload 11
        // 2df2: ldc_w -514487886
        // 2df5: ixor
        // 2df6: iadd
        // 2df7: ifge 2dfc
        // 2dfa: aconst_null
        // 2dfb: athrow
        // 2dfc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2dff: goto 344c
        // 2e02: ldc_w 1851385012
        // 2e05: iload 11
        // 2e07: ldc_w 1699456865
        // 2e0a: ixor
        // 2e0b: iload 11
        // 2e0d: ldc_w -514745857
        // 2e10: ixor
        // 2e11: iload 11
        // 2e13: iload 12
        // 2e15: ixor
        // 2e16: ior
        // 2e17: ifne 2e1c
        // 2e1a: aconst_null
        // 2e1b: athrow
        // 2e1c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2e1f: ldc2_w 225817949422472016
        // 2e22: iload 11
        // 2e24: ldc_w -514734876
        // 2e27: ixor
        // 2e28: iload 11
        // 2e2a: ldc_w -514734876
        // 2e2d: ixor
        // 2e2e: iload 11
        // 2e30: iload 12
        // 2e32: ixor
        // 2e33: iadd
        // 2e34: imul
        // 2e35: iload 11
        // 2e37: iload 10
        // 2e39: ixor
        // 2e3a: irem
        // 2e3b: ifeq 2e40
        // 2e3e: aconst_null
        // 2e3f: athrow
        // 2e40: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2e43: goto 344c
        // 2e46: bipush 1
        // 2e47: goto 344c
        // 2e4a: ldc_w 1851385003
        // 2e4d: iload 11
        // 2e4f: ldc_w -940177686
        // 2e52: ixor
        // 2e53: iload 11
        // 2e55: ldc_w -514652854
        // 2e58: ixor
        // 2e59: iload 11
        // 2e5b: ldc_w -514750510
        // 2e5e: ixor
        // 2e5f: iadd
        // 2e60: ifge 2e65
        // 2e63: aconst_null
        // 2e64: athrow
        // 2e65: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2e68: ldc2_w 2108691088409439755
        // 2e6b: iload 11
        // 2e6d: ldc_w -514735019
        // 2e70: ixor
        // 2e71: iload 11
        // 2e73: ldc_w -514735019
        // 2e76: ixor
        // 2e77: iload 11
        // 2e79: iload 12
        // 2e7b: ixor
        // 2e7c: iadd
        // 2e7d: imul
        // 2e7e: iload 11
        // 2e80: iload 10
        // 2e82: ixor
        // 2e83: irem
        // 2e84: ifeq 2e89
        // 2e87: aconst_null
        // 2e88: athrow
        // 2e89: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2e8c: goto 344c
        // 2e8f: ldc_w 1851385002
        // 2e92: iload 11
        // 2e94: ldc_w 1632331658
        // 2e97: ixor
        // 2e98: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2e9b: ldc2_w 6977328528761468495
        // 2e9e: iload 11
        // 2ea0: ldc_w -514009062
        // 2ea3: ixor
        // 2ea4: iload 11
        // 2ea6: ldc_w -514137270
        // 2ea9: ixor
        // 2eaa: iadd
        // 2eab: ifge 2eb0
        // 2eae: aconst_null
        // 2eaf: athrow
        // 2eb0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2eb3: goto 344c
        // 2eb6: ldc_w 1851385001
        // 2eb9: iload 11
        // 2ebb: ldc_w 1689988409
        // 2ebe: ixor
        // 2ebf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2ec2: ldc2_w 400870259393342924
        // 2ec5: iload 11
        // 2ec7: ldc_w -514735011
        // 2eca: ixor
        // 2ecb: iload 11
        // 2ecd: ldc_w -514735011
        // 2ed0: ixor
        // 2ed1: iload 11
        // 2ed3: iload 12
        // 2ed5: ixor
        // 2ed6: iadd
        // 2ed7: imul
        // 2ed8: iload 11
        // 2eda: iload 10
        // 2edc: ixor
        // 2edd: irem
        // 2ede: ifeq 2ee3
        // 2ee1: aconst_null
        // 2ee2: athrow
        // 2ee3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2ee6: goto 344c
        // 2ee9: ldc_w 1851385000
        // 2eec: iload 11
        // 2eee: ldc_w -1593487290
        // 2ef1: ixor
        // 2ef2: iload 11
        // 2ef4: ldc_w -514734842
        // 2ef7: ixor
        // 2ef8: iload 11
        // 2efa: ldc_w -514734842
        // 2efd: ixor
        // 2efe: iload 11
        // 2f00: iload 12
        // 2f02: ixor
        // 2f03: iadd
        // 2f04: imul
        // 2f05: iload 11
        // 2f07: iload 10
        // 2f09: ixor
        // 2f0a: irem
        // 2f0b: ifeq 2f10
        // 2f0e: aconst_null
        // 2f0f: athrow
        // 2f10: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2f13: ldc2_w 4016473344850989529
        // 2f16: iload 11
        // 2f18: ldc_w -514734670
        // 2f1b: ixor
        // 2f1c: iload 11
        // 2f1e: ldc_w -514734670
        // 2f21: ixor
        // 2f22: iload 11
        // 2f24: iload 12
        // 2f26: ixor
        // 2f27: iadd
        // 2f28: imul
        // 2f29: iload 11
        // 2f2b: iload 10
        // 2f2d: ixor
        // 2f2e: irem
        // 2f2f: ifeq 2f34
        // 2f32: aconst_null
        // 2f33: athrow
        // 2f34: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2f37: goto 344c
        // 2f3a: ldc_w 1851385007
        // 2f3d: iload 11
        // 2f3f: ldc_w 25888566
        // 2f42: ixor
        // 2f43: iload 11
        // 2f45: ldc_w -514734640
        // 2f48: ixor
        // 2f49: iload 11
        // 2f4b: ldc_w -514734640
        // 2f4e: ixor
        // 2f4f: iload 11
        // 2f51: iload 12
        // 2f53: ixor
        // 2f54: iadd
        // 2f55: imul
        // 2f56: iload 11
        // 2f58: iload 10
        // 2f5a: ixor
        // 2f5b: irem
        // 2f5c: ifeq 2f61
        // 2f5f: aconst_null
        // 2f60: athrow
        // 2f61: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2f64: ldc2_w 8380540284864912421
        // 2f67: iload 11
        // 2f69: ldc_w -514283105
        // 2f6c: ixor
        // 2f6d: iload 11
        // 2f6f: ldc_w -514620705
        // 2f72: ixor
        // 2f73: iadd
        // 2f74: ifge 2f79
        // 2f77: aconst_null
        // 2f78: athrow
        // 2f79: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2f7c: goto 344c
        // 2f7f: ldc_w 1851385006
        // 2f82: iload 11
        // 2f84: ldc_w 91530600
        // 2f87: ixor
        // 2f88: iload 11
        // 2f8a: ldc_w -514720929
        // 2f8d: ixor
        // 2f8e: iload 11
        // 2f90: iload 12
        // 2f92: ixor
        // 2f93: ior
        // 2f94: ifne 2f99
        // 2f97: aconst_null
        // 2f98: athrow
        // 2f99: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2f9c: ldc2_w 988231526171339579
        // 2f9f: iload 11
        // 2fa1: ldc_w -514734877
        // 2fa4: ixor
        // 2fa5: iload 11
        // 2fa7: iload 12
        // 2fa9: ixor
        // 2faa: ior
        // 2fab: ifne 2fb0
        // 2fae: aconst_null
        // 2faf: athrow
        // 2fb0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2fb3: goto 344c
        // 2fb6: bipush 5
        // 2fb7: goto 344c
        // 2fba: ldc_w 1851385005
        // 2fbd: iload 11
        // 2fbf: ldc_w -474129277
        // 2fc2: ixor
        // 2fc3: iload 11
        // 2fc5: ldc_w -514735974
        // 2fc8: ixor
        // 2fc9: iload 11
        // 2fcb: ldc_w -514111521
        // 2fce: ixor
        // 2fcf: iadd
        // 2fd0: ifge 2fd5
        // 2fd3: aconst_null
        // 2fd4: athrow
        // 2fd5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 2fd8: ldc2_w 1406702349497188733
        // 2fdb: iload 11
        // 2fdd: ldc_w -513965094
        // 2fe0: ixor
        // 2fe1: iload 11
        // 2fe3: ldc_w -514145633
        // 2fe6: ixor
        // 2fe7: iadd
        // 2fe8: ifge 2fed
        // 2feb: aconst_null
        // 2fec: athrow
        // 2fed: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 2ff0: goto 344c
        // 2ff3: ldc_w 1851385004
        // 2ff6: iload 11
        // 2ff8: ldc_w -1143077635
        // 2ffb: ixor
        // 2ffc: iload 11
        // 2ffe: ldc_w -514834789
        // 3001: ixor
        // 3002: iload 11
        // 3004: ldc_w -514234917
        // 3007: ixor
        // 3008: iadd
        // 3009: ifge 300e
        // 300c: aconst_null
        // 300d: athrow
        // 300e: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3011: ldc2_w 4460270007656997152
        // 3014: iload 11
        // 3016: ldc_w -514734768
        // 3019: ixor
        // 301a: iload 11
        // 301c: ldc_w -514734768
        // 301f: ixor
        // 3020: iload 11
        // 3022: iload 12
        // 3024: ixor
        // 3025: iadd
        // 3026: imul
        // 3027: iload 11
        // 3029: iload 10
        // 302b: ixor
        // 302c: irem
        // 302d: ifeq 3032
        // 3030: aconst_null
        // 3031: athrow
        // 3032: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3035: goto 344c
        // 3038: ldc_w 1851384995
        // 303b: iload 11
        // 303d: ldc_w 365852590
        // 3040: ixor
        // 3041: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3044: ldc2_w 3667155765457519052
        // 3047: iload 11
        // 3049: ldc_w -514755941
        // 304c: ixor
        // 304d: iload 11
        // 304f: ldc_w -514706229
        // 3052: ixor
        // 3053: iadd
        // 3054: ifge 3059
        // 3057: aconst_null
        // 3058: athrow
        // 3059: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 305c: goto 344c
        // 305f: ldc_w 1851384994
        // 3062: iload 11
        // 3064: ldc_w 1585469495
        // 3067: ixor
        // 3068: iload 11
        // 306a: ldc_w -514392613
        // 306d: ixor
        // 306e: iload 11
        // 3070: ldc_w -514508085
        // 3073: ixor
        // 3074: iadd
        // 3075: ifge 307a
        // 3078: aconst_null
        // 3079: athrow
        // 307a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 307d: ldc2_w 3421437377938959391
        // 3080: iload 11
        // 3082: ldc_w -514602246
        // 3085: ixor
        // 3086: iload 11
        // 3088: ldc_w -514841190
        // 308b: ixor
        // 308c: iadd
        // 308d: ifge 3092
        // 3090: aconst_null
        // 3091: athrow
        // 3092: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3095: goto 344c
        // 3098: ldc_w 1851384993
        // 309b: iload 11
        // 309d: ldc_w -1150292227
        // 30a0: ixor
        // 30a1: iload 11
        // 30a3: ldc_w -514838401
        // 30a6: ixor
        // 30a7: iload 11
        // 30a9: ldc_w -514668454
        // 30ac: ixor
        // 30ad: iadd
        // 30ae: ifge 30b3
        // 30b1: aconst_null
        // 30b2: athrow
        // 30b3: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 30b6: ldc2_w 6821108532891125884
        // 30b9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 30bc: goto 344c
        // 30bf: ldc_w 1851384992
        // 30c2: iload 11
        // 30c4: ldc_w -1998472674
        // 30c7: ixor
        // 30c8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 30cb: ldc2_w 1486062384105295873
        // 30ce: iload 11
        // 30d0: ldc_w -514743683
        // 30d3: ixor
        // 30d4: iload 11
        // 30d6: iload 12
        // 30d8: ixor
        // 30d9: ior
        // 30da: ifne 30df
        // 30dd: aconst_null
        // 30de: athrow
        // 30df: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 30e2: goto 344c
        // 30e5: ldc_w 1851384999
        // 30e8: iload 11
        // 30ea: ldc_w -1066427318
        // 30ed: ixor
        // 30ee: iload 11
        // 30f0: ldc_w -514734709
        // 30f3: ixor
        // 30f4: iload 11
        // 30f6: ldc_w -514734709
        // 30f9: ixor
        // 30fa: iload 11
        // 30fc: iload 12
        // 30fe: ixor
        // 30ff: iadd
        // 3100: imul
        // 3101: iload 11
        // 3103: iload 10
        // 3105: ixor
        // 3106: irem
        // 3107: ifeq 310c
        // 310a: aconst_null
        // 310b: athrow
        // 310c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 310f: ldc2_w 4004956142993257828
        // 3112: iload 11
        // 3114: ldc_w -514748393
        // 3117: ixor
        // 3118: iload 11
        // 311a: iload 12
        // 311c: ixor
        // 311d: ior
        // 311e: ifne 3123
        // 3121: aconst_null
        // 3122: athrow
        // 3123: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3126: goto 344c
        // 3129: ldc_w 1851384998
        // 312c: iload 11
        // 312e: ldc_w -329879009
        // 3131: ixor
        // 3132: iload 11
        // 3134: ldc_w -514722706
        // 3137: ixor
        // 3138: iload 11
        // 313a: iload 12
        // 313c: ixor
        // 313d: ior
        // 313e: ifne 3143
        // 3141: aconst_null
        // 3142: athrow
        // 3143: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3146: ldc2_w 4735689744231170962
        // 3149: iload 11
        // 314b: ldc_w -514735092
        // 314e: ixor
        // 314f: iload 11
        // 3151: ldc_w -514735092
        // 3154: ixor
        // 3155: iload 11
        // 3157: iload 12
        // 3159: ixor
        // 315a: iadd
        // 315b: imul
        // 315c: iload 11
        // 315e: iload 10
        // 3160: ixor
        // 3161: irem
        // 3162: ifeq 3167
        // 3165: aconst_null
        // 3166: athrow
        // 3167: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 316a: goto 344c
        // 316d: ldc_w 1851384997
        // 3170: iload 11
        // 3172: ldc_w -1567244980
        // 3175: ixor
        // 3176: iload 11
        // 3178: ldc_w -514726183
        // 317b: ixor
        // 317c: iload 11
        // 317e: iload 12
        // 3180: ixor
        // 3181: ior
        // 3182: ifne 3187
        // 3185: aconst_null
        // 3186: athrow
        // 3187: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 318a: ldc2_w 1668060838150619850
        // 318d: iload 11
        // 318f: ldc_w -514472741
        // 3192: ixor
        // 3193: iload 11
        // 3195: ldc_w -514815102
        // 3198: ixor
        // 3199: iadd
        // 319a: ifge 319f
        // 319d: aconst_null
        // 319e: athrow
        // 319f: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 31a2: goto 344c
        // 31a5: ldc_w 1851384996
        // 31a8: iload 11
        // 31aa: ldc_w 749217835
        // 31ad: ixor
        // 31ae: iload 11
        // 31b0: ldc_w -514737437
        // 31b3: ixor
        // 31b4: iload 11
        // 31b6: iload 12
        // 31b8: ixor
        // 31b9: ior
        // 31ba: ifne 31bf
        // 31bd: aconst_null
        // 31be: athrow
        // 31bf: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 31c2: ldc2_w 5349703962918723526
        // 31c5: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 31c8: goto 344c
        // 31cb: ldc_w 1851384987
        // 31ce: iload 11
        // 31d0: ldc_w 1686307663
        // 31d3: ixor
        // 31d4: iload 11
        // 31d6: ldc_w -514607653
        // 31d9: ixor
        // 31da: iload 11
        // 31dc: ldc_w -514026966
        // 31df: ixor
        // 31e0: iadd
        // 31e1: ifge 31e6
        // 31e4: aconst_null
        // 31e5: athrow
        // 31e6: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 31e9: ldc2_w 5338010834129479522
        // 31ec: iload 11
        // 31ee: ldc_w -514745927
        // 31f1: ixor
        // 31f2: iload 11
        // 31f4: iload 12
        // 31f6: ixor
        // 31f7: ior
        // 31f8: ifne 31fd
        // 31fb: aconst_null
        // 31fc: athrow
        // 31fd: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3200: goto 344c
        // 3203: ldc_w 1851384986
        // 3206: iload 11
        // 3208: ldc_w 1640715358
        // 320b: ixor
        // 320c: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 320f: ldc2_w 2676724152147039992
        // 3212: iload 11
        // 3214: ldc_w -514371782
        // 3217: ixor
        // 3218: iload 11
        // 321a: ldc_w -514784417
        // 321d: ixor
        // 321e: iadd
        // 321f: ifge 3224
        // 3222: aconst_null
        // 3223: athrow
        // 3224: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3227: goto 344c
        // 322a: ldc_w 1851384985
        // 322d: iload 11
        // 322f: ldc_w 815279428
        // 3232: ixor
        // 3233: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3236: ldc2_w 4122252347202069954
        // 3239: iload 11
        // 323b: ldc_w -514734965
        // 323e: ixor
        // 323f: iload 11
        // 3241: ldc_w -514734965
        // 3244: ixor
        // 3245: iload 11
        // 3247: iload 12
        // 3249: ixor
        // 324a: iadd
        // 324b: imul
        // 324c: iload 11
        // 324e: iload 10
        // 3250: ixor
        // 3251: irem
        // 3252: ifeq 3257
        // 3255: aconst_null
        // 3256: athrow
        // 3257: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 325a: goto 344c
        // 325d: ldc_w 1851384984
        // 3260: iload 11
        // 3262: ldc_w -58780640
        // 3265: ixor
        // 3266: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3269: ldc2_w 3261374388600035175
        // 326c: iload 11
        // 326e: ldc_w -514734726
        // 3271: ixor
        // 3272: iload 11
        // 3274: ldc_w -514734726
        // 3277: ixor
        // 3278: iload 11
        // 327a: iload 12
        // 327c: ixor
        // 327d: iadd
        // 327e: imul
        // 327f: iload 11
        // 3281: iload 10
        // 3283: ixor
        // 3284: irem
        // 3285: ifeq 328a
        // 3288: aconst_null
        // 3289: athrow
        // 328a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 328d: goto 344c
        // 3290: ldc_w 1851384991
        // 3293: iload 11
        // 3295: ldc_w 1540001701
        // 3298: ixor
        // 3299: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 329c: ldc2_w 1386633957465242099
        // 329f: iload 11
        // 32a1: ldc_w -514732609
        // 32a4: ixor
        // 32a5: iload 11
        // 32a7: iload 12
        // 32a9: ixor
        // 32aa: ior
        // 32ab: ifne 32b0
        // 32ae: aconst_null
        // 32af: athrow
        // 32b0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 32b3: goto 344c
        // 32b6: ldc_w 1851384990
        // 32b9: iload 11
        // 32bb: ldc_w -1075699651
        // 32be: ixor
        // 32bf: iload 11
        // 32c1: ldc_w -514747592
        // 32c4: ixor
        // 32c5: iload 11
        // 32c7: iload 12
        // 32c9: ixor
        // 32ca: ior
        // 32cb: ifne 32d0
        // 32ce: aconst_null
        // 32cf: athrow
        // 32d0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 32d3: ldc2_w 399696842080904981
        // 32d6: iload 11
        // 32d8: ldc_w -514741828
        // 32db: ixor
        // 32dc: iload 11
        // 32de: iload 12
        // 32e0: ixor
        // 32e1: ior
        // 32e2: ifne 32e7
        // 32e5: aconst_null
        // 32e6: athrow
        // 32e7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 32ea: goto 344c
        // 32ed: ldc_w 1851384989
        // 32f0: iload 11
        // 32f2: ldc_w 570371898
        // 32f5: ixor
        // 32f6: iload 11
        // 32f8: ldc_w -514740789
        // 32fb: ixor
        // 32fc: iload 11
        // 32fe: iload 12
        // 3300: ixor
        // 3301: ior
        // 3302: ifne 3307
        // 3305: aconst_null
        // 3306: athrow
        // 3307: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 330a: ldc2_w 663528244445279430
        // 330d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3310: goto 344c
        // 3313: ldc_w 1851384988
        // 3316: iload 11
        // 3318: ldc_w 458395150
        // 331b: ixor
        // 331c: iload 11
        // 331e: ldc_w -514737957
        // 3321: ixor
        // 3322: iload 11
        // 3324: iload 12
        // 3326: ixor
        // 3327: ior
        // 3328: ifne 332d
        // 332b: aconst_null
        // 332c: athrow
        // 332d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3330: ldc2_w 2465222310810063898
        // 3333: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3336: goto 344c
        // 3339: ldc_w 1851384979
        // 333c: iload 11
        // 333e: ldc_w -1347657643
        // 3341: ixor
        // 3342: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3345: ldc2_w 389324879071521812
        // 3348: iload 11
        // 334a: ldc_w -514408757
        // 334d: ixor
        // 334e: iload 11
        // 3350: ldc_w -514735553
        // 3353: ixor
        // 3354: iadd
        // 3355: ifge 335a
        // 3358: aconst_null
        // 3359: athrow
        // 335a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 335d: goto 344c
        // 3360: ldc_w 1851384978
        // 3363: iload 11
        // 3365: ldc_w 1165464931
        // 3368: ixor
        // 3369: iload 11
        // 336b: ldc_w -514729187
        // 336e: ixor
        // 336f: iload 11
        // 3371: iload 12
        // 3373: ixor
        // 3374: ior
        // 3375: ifne 337a
        // 3378: aconst_null
        // 3379: athrow
        // 337a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 337d: ldc2_w 7728555009622268994
        // 3380: iload 11
        // 3382: ldc_w -514721443
        // 3385: ixor
        // 3386: iload 11
        // 3388: iload 12
        // 338a: ixor
        // 338b: ior
        // 338c: ifne 3391
        // 338f: aconst_null
        // 3390: athrow
        // 3391: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3394: goto 344c
        // 3397: ldc_w 1851384977
        // 339a: iload 11
        // 339c: ldc_w 672079561
        // 339f: ixor
        // 33a0: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 33a3: ldc2_w 759016002094089166
        // 33a6: iload 11
        // 33a8: ldc_w -514749464
        // 33ab: ixor
        // 33ac: iload 11
        // 33ae: iload 12
        // 33b0: ixor
        // 33b1: ior
        // 33b2: ifne 33b7
        // 33b5: aconst_null
        // 33b6: athrow
        // 33b7: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 33ba: goto 344c
        // 33bd: ldc_w 1851384976
        // 33c0: iload 11
        // 33c2: ldc_w -600473232
        // 33c5: ixor
        // 33c6: iload 11
        // 33c8: ldc_w -514740174
        // 33cb: ixor
        // 33cc: iload 11
        // 33ce: ldc_w -514599461
        // 33d1: ixor
        // 33d2: iadd
        // 33d3: ifge 33d8
        // 33d6: aconst_null
        // 33d7: athrow
        // 33d8: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 33db: ldc2_w 7422597609217056281
        // 33de: iload 11
        // 33e0: ldc_w -514735019
        // 33e3: ixor
        // 33e4: iload 11
        // 33e6: ldc_w -514735019
        // 33e9: ixor
        // 33ea: iload 11
        // 33ec: iload 12
        // 33ee: ixor
        // 33ef: iadd
        // 33f0: imul
        // 33f1: iload 11
        // 33f3: iload 10
        // 33f5: ixor
        // 33f6: irem
        // 33f7: ifeq 33fc
        // 33fa: aconst_null
        // 33fb: athrow
        // 33fc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 33ff: goto 344c
        // 3402: ldc_w 1851384983
        // 3405: iload 11
        // 3407: ldc_w 1822214290
        // 340a: ixor
        // 340b: iload 11
        // 340d: ldc_w -513965094
        // 3410: ixor
        // 3411: iload 11
        // 3413: ldc_w -514751510
        // 3416: ixor
        // 3417: iadd
        // 3418: ifge 341d
        // 341b: aconst_null
        // 341c: athrow
        // 341d: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3420: ldc2_w 4664361075620577276
        // 3423: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3426: goto 344c
        // 3429: ldc_w 1851384982
        // 342c: iload 11
        // 342e: ldc_w -573814690
        // 3431: ixor
        // 3432: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3435: ldc2_w 4066405295241467385
        // 3438: iload 11
        // 343a: ldc_w -514747108
        // 343d: ixor
        // 343e: iload 11
        // 3440: iload 12
        // 3442: ixor
        // 3443: ior
        // 3444: ifne 3449
        // 3447: aconst_null
        // 3448: athrow
        // 3449: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 344c: istore 5
        // 344e: iload 1
        // 344f: ldc_w 1851384981
        // 3452: iload 11
        // 3454: ldc_w -1948663369
        // 3457: ixor
        // 3458: iload 11
        // 345a: ldc_w -513832805
        // 345d: ixor
        // 345e: iload 11
        // 3460: ldc_w -514389045
        // 3463: ixor
        // 3464: iadd
        // 3465: ifge 346a
        // 3468: aconst_null
        // 3469: athrow
        // 346a: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 346d: ldc2_w 2401834871773334691
        // 3470: iload 11
        // 3472: ldc_w -514729058
        // 3475: ixor
        // 3476: iload 11
        // 3478: iload 12
        // 347a: ixor
        // 347b: ior
        // 347c: ifne 3481
        // 347f: aconst_null
        // 3480: athrow
        // 3481: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3484: iand
        // 3485: iload 5
        // 3487: isub
        // 3488: istore 6
        // 348a: iload 6
        // 348c: iload 2
        // 348d: ifne 3527
        // 3490: ifge 34af
        // 3493: goto 34a9
        // 3496: iload 11
        // 3498: ldc_w -514766246
        // 349b: ixor
        // 349c: iload 11
        // 349e: ldc_w -514734590
        // 34a1: ixor
        // 34a2: iadd
        // 34a3: ifge 34a8
        // 34a6: aconst_null
        // 34a7: athrow
        // 34a8: athrow
        // 34a9: wide iinc 6 256
        // 34af: iload 1
        // 34b0: ldc_w 1851384980
        // 34b3: iload 11
        // 34b5: ldc_w -141013553
        // 34b8: ixor
        // 34b9: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 34bc: ldc2_w 2417889360161436150
        // 34bf: iload 11
        // 34c1: ldc_w -514731445
        // 34c4: ixor
        // 34c5: iload 11
        // 34c7: ldc_w -513981761
        // 34ca: ixor
        // 34cb: iadd
        // 34cc: ifge 34d1
        // 34cf: aconst_null
        // 34d0: athrow
        // 34d1: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 34d4: iand
        // 34d5: ldc_w 1851384971
        // 34d8: iload 11
        // 34da: ldc_w -1722606774
        // 34dd: ixor
        // 34de: iload 11
        // 34e0: ldc_w -514734619
        // 34e3: ixor
        // 34e4: iload 11
        // 34e6: ldc_w -514734619
        // 34e9: ixor
        // 34ea: iload 11
        // 34ec: iload 12
        // 34ee: ixor
        // 34ef: iadd
        // 34f0: imul
        // 34f1: iload 11
        // 34f3: iload 10
        // 34f5: ixor
        // 34f6: irem
        // 34f7: ifeq 34fc
        // 34fa: aconst_null
        // 34fb: athrow
        // 34fc: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 34ff: ldc2_w 8857851059727597083
        // 3502: iload 11
        // 3504: ldc_w -514735046
        // 3507: ixor
        // 3508: iload 11
        // 350a: ldc_w -514735046
        // 350d: ixor
        // 350e: iload 11
        // 3510: iload 12
        // 3512: ixor
        // 3513: iadd
        // 3514: imul
        // 3515: iload 11
        // 3517: iload 10
        // 3519: ixor
        // 351a: irem
        // 351b: ifeq 3520
        // 351e: aconst_null
        // 351f: athrow
        // 3520: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 3523: iushr
        // 3524: iload 5
        // 3526: isub
        // 3527: istore 7
        // 3529: iload 7
        // 352b: iload 2
        // 352c: ifne 355b
        // 352f: ifge 355a
        // 3532: goto 3554
        // 3535: iload 11
        // 3537: ldc_w -514734828
        // 353a: ixor
        // 353b: iload 11
        // 353d: ldc_w -514734828
        // 3540: ixor
        // 3541: iload 11
        // 3543: iload 12
        // 3545: ixor
        // 3546: iadd
        // 3547: imul
        // 3548: iload 11
        // 354a: iload 10
        // 354c: ixor
        // 354d: irem
        // 354e: ifeq 3553
        // 3551: aconst_null
        // 3552: athrow
        // 3553: athrow
        // 3554: wide iinc 7 256
        // 355a: bipush 0
        // 355b: istore 8
        // 355d: iload 2
        // 355e: ifeq 35fd
        // 3561: iload 8
        // 3563: bipush 2
        // 3564: irem
        // 3565: istore 9
        // 3567: aload 4
        // 3569: iload 8
        // 356b: dup2
        // 356c: caload
        // 356d: iload 2
        // 356e: ifne 35b7
        // 3571: iload 9
        // 3573: ifne 35b3
        // 3576: iload 6
        // 3578: ixor
        // 3579: i2c
        // 357a: castore
        // 357b: iload 6
        // 357d: bipush 3
        // 357e: iushr
        // 357f: iload 6
        // 3581: bipush 5
        // 3582: ishl
        // 3583: ior
        // 3584: aload 4
        // 3586: iload 8
        // 3588: caload
        // 3589: ixor
        // 358a: ldc_w 1851384970
        // 358d: iload 11
        // 358f: ldc_w 1498042391
        // 3592: ixor
        // 3593: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 3596: ldc2_w 2401834871773334691
        // 3599: iload 11
        // 359b: ldc_w -514749442
        // 359e: ixor
        // 359f: iload 11
        // 35a1: iload 12
        // 35a3: ixor
        // 35a4: ior
        // 35a5: ifne 35aa
        // 35a8: aconst_null
        // 35a9: athrow
        // 35aa: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 35ad: iand
        // 35ae: istore 6
        // 35b0: goto 35fa
        // 35b3: iload 7
        // 35b5: ixor
        // 35b6: i2c
        // 35b7: castore
        // 35b8: iload 7
        // 35ba: bipush 3
        // 35bb: iushr
        // 35bc: iload 7
        // 35be: bipush 5
        // 35bf: ishl
        // 35c0: ior
        // 35c1: aload 4
        // 35c3: iload 8
        // 35c5: caload
        // 35c6: ixor
        // 35c7: ldc_w 1851384969
        // 35ca: iload 11
        // 35cc: ldc_w 652661703
        // 35cf: ixor
        // 35d0: iload 11
        // 35d2: ldc_w -514734807
        // 35d5: ixor
        // 35d6: iload 11
        // 35d8: ldc_w -514734807
        // 35db: ixor
        // 35dc: iload 11
        // 35de: iload 12
        // 35e0: ixor
        // 35e1: iadd
        // 35e2: imul
        // 35e3: iload 11
        // 35e5: iload 10
        // 35e7: ixor
        // 35e8: irem
        // 35e9: ifeq 35ee
        // 35ec: aconst_null
        // 35ed: athrow
        // 35ee: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aabb (II)I
        // 35f1: ldc2_w 2401834871773334691
        // 35f4: invokestatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaaa (IJ)I
        // 35f7: iand
        // 35f8: istore 7
        // 35fa: iinc 8 1
        // 35fd: iload 8
        // 35ff: aload 4
        // 3601: arraylength
        // 3602: if_icmplt 3561
        // 3605: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaa [Ljava/lang/String;
        // 3608: iload 3
        // 3609: new java/lang/String
        // 360c: dup
        // 360d: aload 4
        // 360f: iload 11
        // 3611: ldc_w -514742082
        // 3614: ixor
        // 3615: iload 11
        // 3617: iload 12
        // 3619: ixor
        // 361a: ior
        // 361b: ifne 3620
        // 361e: aconst_null
        // 361f: athrow
        // 3620: invokespecial java/lang/String.<init> ([C)V
        // 3623: iload 11
        // 3625: ldc_w -514728527
        // 3628: ixor
        // 3629: iload 11
        // 362b: iload 12
        // 362d: ixor
        // 362e: ior
        // 362f: ifne 3634
        // 3632: aconst_null
        // 3633: athrow
        // 3634: invokevirtual java/lang/String.intern ()Ljava/lang/String;
        // 3637: aastore
        // 3638: getstatic q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab.aaa [Ljava/lang/String;
        // 363b: iload 3
        // 363c: aaload
        // 363d: areturn
    }

    private ModContainerImpl a(List var1, LoaderModMetadata var2, Set var3) throws q9c1016a7aaf841d094528452b411cf00bab {
        int var6 = 2072858914;
        int var5 = 2072858915;

        q9c1016a7aaf841d094528452b411cf00ba var8;
        try {
            int var10002 = var5 ^ -1318459806;
            if ((var5 ^ 2072858957) * ((var5 ^ 2072858957) + (var5 ^ var6)) % (var5 ^ 2072858913) != 0) {
                throw null;
            }

            int var10001 = aabb(1851384968, var10002);
            if ((var5 ^ 2072858755) * ((var5 ^ 2072858755) + (var5 ^ var6)) % (var5 ^ 2072858913) != 0) {
                throw null;
            }

            var10001 = aaaa(var10001, 2876757026655000019L);
            var10002 = aabb(1851384975, var5 ^ 392885825);
            if ((var5 ^ 2072858993) * ((var5 ^ 2072858993) + (var5 ^ var6)) % (var5 ^ 2072858913) != 0) {
                throw null;
            }

            String var10 = aaba(var10001, aaaa(var10002, 3936231014155132284L));
            Class[] var12 = new Class[]{List.class, LoaderModMetadata.class, boolean.class, Collection.class};
            if ((var5 ^ 2072862428 | var5 ^ var6) == 0) {
                throw null;
            }

            Method var4 = ModCandidateImpl.class.getDeclaredMethod(var10, var12);
            var4.setAccessible(true);
            var8 = new q9c1016a7aaf841d094528452b411cf00ba;
            Object[] var10004 = new Object[]{var1, var2, null, null};
            if ((var5 ^ 2072630563) + (var5 ^ 2072868946) < 0) {
                throw null;
            }

            var10004[2] = false;
            if ((var5 ^ 2072863538 | var5 ^ var6) == 0) {
                throw null;
            }

            var10004[3] = List.of();
            if ((var5 ^ 2072936883) + (var5 ^ 2072011687) < 0) {
                throw null;
            }

            var8./* $VF: Unable to resugar constructor */<init>((ModCandidateImpl)var4.invoke(null, var10004), this.b, var3);
        } catch (RuntimeException | ReflectiveOperationException var7) {
            if ((var5 ^ 2072550243) + (var5 ^ 2072998727) < 0) {
                throw null;
            }

            q9c1016a7aaf841d094528452b411cf00bab var10000 = abb(var7);
            if ((var5 ^ 2072914410) + (var5 ^ 2072412195) < 0) {
                throw null;
            }

            throw var10000;
        }

        if ((var5 ^ 2072854500 | var5 ^ var6) == 0) {
            throw null;
        } else {
            return var8;
        }
    }
}
