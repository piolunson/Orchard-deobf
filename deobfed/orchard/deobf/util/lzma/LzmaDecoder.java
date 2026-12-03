package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b9
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.io.IOException;

public final class LzmaDecoder extends LzmaDecoderBase {
    final OutWindow dict;
    final RangeDecoderBase rc;
    private final LiteralDecoder literalDecoder;
    private final LenDecoder matchLenDecoder = new LenDecoder(this);
    private final LenDecoder repLenDecoder = new LenDecoder(this);

    public LzmaDecoder(OutWindow var1, RangeDecoderBase var2, int var3, int var4, int var5) {
        super(var5);
        this.dict = var1;
        this.rc = var2;
        this.literalDecoder = new LiteralDecoder(this, var3, var4);
        this.reset();
    }

    @Override
    public void reset() {
        super.reset();
        this.literalDecoder.reset();
        this.matchLenDecoder.reset();
        this.repLenDecoder.reset();
    }

    public void decode() throws IOException {
        if (this.dict.pendingLen > 0) {
            this.dict.repeat(this.dict.pendingDist, this.dict.pendingLen);
        }

        while (this.dict.pos < this.dict.limit) {
            int var1 = this.dict.pos & this.posMask;
            if (this.rc.decodeBit(this.isMatch[this.state.state], var1) == 0) {
                this.decodeLiteral();
            } else {
                int var2;
                if (this.rc.decodeBit(this.isRep, this.state.state) == 0) {
                    var2 = this.decodeMatch(var1);
                } else {
                    var2 = this.decodeRepMatch(var1);
                }

                this.dict.repeat(this.reps[0], var2);
            }
        }

        this.rc.normalize();
    }

    private void decodeLiteral() throws IOException {
        int var1 = (this.dict.getByte(0) >> 8 - this.literalDecoder.lc) + ((this.dict.pos & this.literalDecoder.posMask) << this.literalDecoder.lc);
        Subcoder var2 = this.literalDecoder.subcoders[var1];
        int var3 = 1;
        if (this.state.state < 7) {
            do {
                var3 = var3 << 1 | this.rc.decodeBit(var2.probs, var3);
            } while (var3 < 256);
        } else {
            int var4 = this.dict.getByte(this.reps[0]);
            int var5 = 256;

            do {
                var4 <<= 1;
                int var6 = var4 & var5;
                int var7 = this.rc.decodeBit(var2.probs, var5 + var6 + var3);
                var3 = var3 << 1 | var7;
                var5 &= 0 - var7 ^ ~var6;
            } while (var3 < 256);
        }

        this.dict.buf[this.dict.pos++] = (byte)var3;
        if (this.dict.full < this.dict.pos) {
            this.dict.full = this.dict.pos;
        }

        if (this.state.state <= 3) {
            this.state.state = 0;
        } else if (this.state.state <= 9) {
            this.state.state -= 3;
        } else {
            this.state.state -= 6;
        }
    }

    private int decodeMatch(int var1) throws IOException {
        this.state.state = this.state.state < 7 ? 7 : 10;
        this.reps[3] = this.reps[2];
        this.reps[2] = this.reps[1];
        this.reps[1] = this.reps[0];
        int var2 = this.matchLenDecoder.decode(var1);
        int var3 = this.rc.decodeBitTree(this.distSlots[var2 < 6 ? var2 - 2 : 3]);
        if (var3 < 4) {
            this.reps[0] = var3;
        } else {
            int var4 = (var3 >> 1) - 1;
            this.reps[0] = (2 | var3 & 1) << var4;
            if (var3 < 14) {
                this.reps[0] = this.reps[0] | this.rc.decodeReverseBitTree(this.distSpecial[var3 - 4]);
            } else {
                int var5 = var4 - 4;
                int var6 = 0;

                do {
                    this.rc.normalize();
                    this.rc.range >>>= 1;
                    int var7 = this.rc.code - this.rc.range >>> 31;
                    this.rc.code = this.rc.code - (this.rc.range & var7 - 1);
                    var6 = var6 << 1 | 1 - var7;
                } while (--var5 != 0);

                this.reps[0] = this.reps[0] | var6 << 4;
                this.reps[0] = this.reps[0] | this.rc.decodeReverseBitTree(this.distAlign);
            }
        }

        return var2;
    }

    private int decodeRepMatch(int var1) throws IOException {
        if (this.rc.decodeBit(this.isRep0, this.state.state) == 0) {
            if (this.rc.decodeBit(this.isRep0Long[this.state.state], var1) == 0) {
                this.state.state = this.state.state < 7 ? 9 : 11;
                return 1;
            }
        } else {
            int var2;
            if (this.rc.decodeBit(this.isRep1, this.state.state) == 0) {
                var2 = this.reps[1];
            } else {
                if (this.rc.decodeBit(this.isRep2, this.state.state) == 0) {
                    var2 = this.reps[2];
                } else {
                    var2 = this.reps[3];
                    this.reps[3] = this.reps[2];
                }

                this.reps[2] = this.reps[1];
            }

            this.reps[1] = this.reps[0];
            this.reps[0] = var2;
        }

        this.state.state = this.state.state < 7 ? 8 : 11;
        return this.repLenDecoder.decode(var1);
    }
}
