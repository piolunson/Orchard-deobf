package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b4
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

abstract class LiteralDecoderBase {
    final int lc;
    final int posMask;

    LiteralDecoderBase(int var1, int var2) {
        this.lc = var1;
        this.posMask = (1 << var2) - 1;
    }
}
