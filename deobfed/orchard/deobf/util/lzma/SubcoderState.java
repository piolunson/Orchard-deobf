package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b7
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.util.Arrays;

abstract class SubcoderState {
    final short[] probs = new short[768];

    SubcoderState() {
    }

    final void reset() {
        Arrays.fill(this.probs, (short)1024);
    }
}
