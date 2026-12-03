package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b3
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

final class LiteralDecoder extends LiteralDecoderBase {
    final Subcoder[] subcoders;
    final LzmaDecoder decoder;

    LiteralDecoder(LzmaDecoder var1, int var2, int var3) {
        super(var2, var3);
        this.decoder = var1;
        this.subcoders = new Subcoder[1 << var2 + var3];

        for (int var4 = 0; var4 < this.subcoders.length; var4++) {
            this.subcoders[var4] = new Subcoder(this);
        }
    }

    final void reset() {
        for (Subcoder var4 : this.subcoders) {
            var4.reset();
        }
    }
}
