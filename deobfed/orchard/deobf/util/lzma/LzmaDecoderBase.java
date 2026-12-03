package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b10
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.util.Arrays;

abstract class LzmaDecoderBase {
    final int posMask;
    final int[] reps = new int[4];
    final LzmaState state = new LzmaState();
    final short[][] isMatch = new short[12][16];
    final short[] isRep = new short[12];
    final short[] isRep0 = new short[12];
    final short[] isRep1 = new short[12];
    final short[] isRep2 = new short[12];
    final short[][] isRep0Long = new short[12][16];
    final short[][] distSlots = new short[4][64];
    final short[][] distSpecial = new short[][]{
        new short[2], new short[2], new short[4], new short[4], new short[8], new short[8], new short[16], new short[16], new short[32], new short[32]
    };
    final short[] distAlign = new short[16];

    LzmaDecoderBase(int var1) {
        this.posMask = (1 << var1) - 1;
    }

    void reset() {
        Arrays.fill(this.reps, 0);
        this.state.state = 0;

        for (short[] var4 : this.isMatch) {
            Arrays.fill(var4, (short)1024);
        }

        Arrays.fill(this.isRep, (short)1024);
        Arrays.fill(this.isRep0, (short)1024);
        Arrays.fill(this.isRep1, (short)1024);
        Arrays.fill(this.isRep2, (short)1024);

        for (short[] var14 : this.isRep0Long) {
            Arrays.fill(var14, (short)1024);
        }

        for (short[] var15 : this.distSlots) {
            Arrays.fill(var15, (short)1024);
        }

        for (short[] var16 : this.distSpecial) {
            Arrays.fill(var16, (short)1024);
        }

        Arrays.fill(this.distAlign, (short)1024);
    }
}
