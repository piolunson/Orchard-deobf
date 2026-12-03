package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b5
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.io.IOException;

final class LenDecoder extends LenDecoderBase {
    private final LzmaDecoder decoder;

    LenDecoder(LzmaDecoder var1) {
        this.decoder = var1;
    }

    final int decode(int var1) throws IOException {
        if (this.decoder.rc.decodeBit(this.choice, 0) == 0) {
            return this.decoder.rc.decodeBitTree(this.low[var1]) + 2;
        } else {
            return this.decoder.rc.decodeBit(this.choice, 1) == 0
                ? this.decoder.rc.decodeBitTree(this.mid[var1]) + 2 + 8
                : this.decoder.rc.decodeBitTree(this.high) + 2 + 8 + 8;
        }
    }
}
