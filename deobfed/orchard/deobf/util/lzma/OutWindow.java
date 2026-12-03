package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b8
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.io.IOException;

public final class OutWindow {
    public final byte[] buf;
    public final int size;
    public int start = 0;
    public int pos = 0;
    public int full = 0;
    public int limit = 0;
    public int pendingLen = 0;
    public int pendingDist = 0;

    public OutWindow(int var1, byte[] var2) {
        this.size = var1;
        this.buf = new byte[this.size];
        if (var2 != null) {
            this.pos = Math.min(var2.length, var1);
            this.full = this.pos;
            this.start = this.pos;
            System.arraycopy(var2, var2.length - this.pos, this.buf, 0, this.pos);
        }
    }

    public int getByte(int var1) {
        int var2 = this.pos - var1 - 1;
        if (var1 >= this.pos) {
            var2 += this.size;
        }

        return this.buf[var2] & 0xFF;
    }

    public void repeat(int var1, int var2) throws IOException {
        if (var1 >= 0 && var1 < this.full) {
            int var3 = Math.min(this.limit - this.pos, var2);
            this.pendingLen = var2 - var3;
            this.pendingDist = var1;
            int var4 = this.pos - var1 - 1;
            if (var4 < 0) {
                assert this.full == this.size;

                var4 += this.size;
                int var5 = Math.min(this.size - var4, var3);

                assert var5 <= var1 + 1;

                System.arraycopy(this.buf, var4, this.buf, this.pos, var5);
                this.pos += var5;
                var4 = 0;
                var3 -= var5;
                if (var3 == 0) {
                    return;
                }
            }

            assert var4 < this.pos;

            assert var3 > 0;

            do {
                int var7 = Math.min(var3, this.pos - var4);
                System.arraycopy(this.buf, var4, this.buf, this.pos, var7);
                this.pos += var7;
                var3 -= var7;
            } while (var3 > 0);

            if (this.full < this.pos) {
                this.full = this.pos;
            }
        } else {
            throw new IOException();
        }
    }
}
