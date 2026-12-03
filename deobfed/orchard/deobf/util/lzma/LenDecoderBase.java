package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b6
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.util.Arrays;

abstract class LenDecoderBase {
    final short[] choice = new short[2];
    final short[][] low = new short[16][8];
    final short[][] mid = new short[16][8];
    final short[] high = new short[256];

    LenDecoderBase() {
    }

    final void reset() {
        Arrays.fill(this.choice, (short)1024);

        for (short[] var4 : this.low) {
            Arrays.fill(var4, (short)1024);
        }

        for (short[] var8 : this.mid) {
            Arrays.fill(var8, (short)1024);
        }

        Arrays.fill(this.high, (short)1024);
    }
}
