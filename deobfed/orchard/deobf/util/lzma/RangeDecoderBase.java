package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b12
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.io.IOException;

public abstract class RangeDecoderBase {
    public int range = 0;
    public int code = 0;

    public RangeDecoderBase() {
    }

    public abstract void normalize() throws IOException;

    public final int decodeBit(short[] var1, int var2) throws IOException {
        this.normalize();
        short var3 = var1[var2];
        int var4 = (this.range >>> 11) * var3;
        if ((this.code ^ Integer.MIN_VALUE) < (var4 ^ Integer.MIN_VALUE)) {
            this.range = var4;
            var1[var2] = (short)(var3 + (2048 - var3 >>> 5));
            return 0;
        } else {
            this.range -= var4;
            this.code -= var4;
            var1[var2] = (short)(var3 - (var3 >>> 5));
            return 1;
        }
    }

    public final int decodeBitTree(short[] var1) throws IOException {
        int var2 = 1;

        do {
            var2 = var2 << 1 | this.decodeBit(var1, var2);
        } while (var2 < var1.length);

        return var2 - var1.length;
    }

    public final int decodeReverseBitTree(short[] var1) throws IOException {
        int var2 = 1;
        int var3 = 0;
        int var4 = 0;

        do {
            int var5 = this.decodeBit(var1, var2);
            var2 = var2 << 1 | var5;
            var4 |= var5 << var3++;
        } while (var2 < var1.length);

        return var4;
    }
}
