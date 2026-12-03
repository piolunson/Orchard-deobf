package q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00;

import java.io.IOException;

public final class q0dfd066b2 extends q0dfd066b12 {
    public final byte[] buf = new byte[65531];
    public int pos = this.buf.length;

    public q0dfd066b2() {
    }

    @Override
    public void normalize() throws IOException {
        if ((this.range & 0xFF000000) == 0) {
            try {
                this.code = this.code << 8 | this.buf[this.pos++] & 255;
                this.range <<= 8;
            } catch (ArrayIndexOutOfBoundsException var2) {
                throw new IOException();
            }
        }
    }
}
