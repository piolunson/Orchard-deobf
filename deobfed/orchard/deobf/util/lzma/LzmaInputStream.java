package orchard.deobf.util.lzma;

// Deobfuscated view of original class: q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00.q0dfd066b0
// NOTE: at runtime the class name must stay as in original.jar -
// the obfuscator derives string keys from stack-trace class names. See MAPPING.md.

import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class LzmaInputStream extends InputStream {
    private static final String LAYOUT_PATH = "/dev/jnic/lib/layout.txt";
    private static final String BLOB_PATH = "/dev/jnic/lib/3273ada3-3474-4e4e-9623-319038d7e4bb.dat";
    public static ByteBuffer z = ByteBuffer.allocateDirect(64).order(ByteOrder.LITTLE_ENDIAN);
    private DataInputStream in;
    private OutWindow lz;
    private RangeDecoder rc;
    private LzmaDecoder lzma;
    private int uncompressedSize = 0;
    private boolean isLZMAChunk = false;
    private boolean needDictReset = true;
    private boolean needProps = true;
    private boolean endReached = false;
    private IOException exception = null;
    private final byte[] tempBuf = new byte[1];

    public LzmaInputStream(InputStream var1) {
        this(var1, 16777216, null);
    }

    public LzmaInputStream(InputStream var1, int var2, byte[] var3) {
        if (var1 == null) {
            throw new NullPointerException();
        } else if (var2 >= 4096 && var2 <= 2147483632) {
            this.in = new DataInputStream(var1);
            this.rc = new RangeDecoder();
            this.lz = new OutWindow(var2 + 15 & -16, var3);
            if (var3 != null && var3.length > 0) {
                this.needDictReset = false;
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public int read() throws IOException {
        return this.read(this.tempBuf, 0, 1) == -1 ? -1 : this.tempBuf[0] & 0xFF;
    }

    @Override
    public int read(byte[] var1, int var2, int var3) throws IOException {
        if (var2 < 0 || var3 < 0 || var2 + var3 < 0 || var2 + var3 > var1.length) {
            throw new IndexOutOfBoundsException();
        } else if (var3 == 0) {
            return 0;
        } else if (this.in == null) {
            throw new IOException();
        } else if (this.exception != null) {
            throw this.exception;
        } else if (this.endReached) {
            return -1;
        } else {
            try {
                int var4 = 0;

                while (var3 > 0) {
                    if (this.uncompressedSize == 0) {
                        this.decodeChunkHeader();
                        if (this.endReached) {
                            return var4 == 0 ? -1 : var4;
                        }
                    }

                    int var5 = Math.min(this.uncompressedSize, var3);
                    if (!this.isLZMAChunk) {
                        int var6 = Math.min(this.lz.size - this.lz.pos, var5);
                        this.in.readFully(this.lz.buf, this.lz.pos, var6);
                        this.lz.pos += var6;
                        if (this.lz.full < this.lz.pos) {
                            this.lz.full = this.lz.pos;
                        }
                    } else {
                        if (this.lz.size - this.lz.pos <= var5) {
                            this.lz.limit = this.lz.size;
                        } else {
                            this.lz.limit = this.lz.pos + var5;
                        }

                        this.lzma.decode();
                    }

                    int var8 = this.lz.pos - this.lz.start;
                    if (this.lz.pos == this.lz.size) {
                        this.lz.pos = 0;
                    }

                    System.arraycopy(this.lz.buf, this.lz.start, var1, var2, var8);
                    this.lz.start = this.lz.pos;
                    var2 += var8;
                    var3 -= var8;
                    var4 += var8;
                    this.uncompressedSize -= var8;
                    if (this.uncompressedSize == 0 && (this.rc.pos != this.rc.buf.length || this.rc.code != 0 || this.lz.pendingLen > 0)) {
                        throw new IOException();
                    }
                }

                return var4;
            } catch (IOException var7) {
                this.exception = var7;
                throw var7;
            }
        }
    }

    private void decodeChunkHeader() throws IOException {
        int var1 = this.in.readUnsignedByte();
        if (var1 == 0) {
            this.endReached = true;
            this.releaseResources();
        } else {
            if (var1 < 224 && var1 != 1) {
                if (this.needDictReset) {
                    throw new IOException();
                }
            } else {
                this.needProps = true;
                this.needDictReset = false;
                this.lz.start = 0;
                this.lz.pos = 0;
                this.lz.full = 0;
                this.lz.limit = 0;
                this.lz.buf[this.lz.size - 1] = 0;
            }

            if (var1 >= 128) {
                this.isLZMAChunk = true;
                this.uncompressedSize = (var1 & 31) << 16;
                this.uncompressedSize = this.uncompressedSize + this.in.readUnsignedShort() + 1;
                int var2 = this.in.readUnsignedShort() + 1;
                if (var1 >= 192) {
                    this.needProps = false;
                    this.decodeProps();
                } else {
                    if (this.needProps) {
                        throw new IOException();
                    }

                    if (var1 >= 160) {
                        this.lzma.reset();
                    }
                }

                if (var2 < 5) {
                    throw new IOException();
                }

                if (this.in.readUnsignedByte() != 0) {
                    throw new IOException();
                }

                this.rc.code = this.in.readInt();
                this.rc.range = -1;
                int var3 = var2 - 5;
                this.rc.pos = this.rc.buf.length - var3;
                this.in.readFully(this.rc.buf, this.rc.pos, var3);
            } else {
                if (var1 > 2) {
                    throw new IOException();
                }

                this.isLZMAChunk = false;
                this.uncompressedSize = this.in.readUnsignedShort() + 1;
            }
        }
    }

    private void decodeProps() throws IOException {
        int var1 = this.in.readUnsignedByte();
        if (var1 > 224) {
            throw new IOException();
        } else {
            int var2 = var1 / 45;
            var1 -= var2 * 9 * 5;
            int var3 = var1 / 9;
            int var4 = var1 - var3 * 9;
            if (var4 + var3 > 4) {
                throw new IOException();
            } else {
                this.lzma = new LzmaDecoder(this.lz, this.rc, var4, var3, var2);
            }
        }
    }

    @Override
    public int available() throws IOException {
        if (this.in == null) {
            throw new IOException("closed");
        } else if (this.exception != null) {
            throw this.exception;
        } else {
            return this.isLZMAChunk ? this.uncompressedSize : Math.min(this.uncompressedSize, this.in.available());
        }
    }

    private void releaseResources() {
        if (this.lz != null) {
            this.lz = null;
            this.rc = null;
        }
    }

    @Override
    public void close() throws IOException {
        if (this.in != null) {
            this.releaseResources();

            try {
                this.in.close();
            } finally {
                this.in = null;
            }
        }
    }

    public static void init() {
    }

    private static String platformKey(String var0, String var1) {
        boolean var2 = var1.equals("x86_64") || var1.equals("amd64") || var1.equals("x64");
        boolean var3 = var1.equals("aarch64") || var1.equals("arm64");
        if (var0.contains("win") && var2) {
            return "WINDOWS_X86_64";
        } else if (var0.contains("win") && var3) {
            return "WINDOWS_AARCH64";
        } else if ((var0.contains("mac") || var0.contains("darwin")) && var2) {
            return "MACOS_X86_64";
        } else if ((var0.contains("mac") || var0.contains("darwin")) && var3) {
            return "MACOS_AARCH64";
        } else if (var0.contains("lin") && var2) {
            return "LINUX_X86_64";
        } else {
            return var0.contains("lin") && var3 ? "LINUX_AARCH64" : null;
        }
    }

    private static long[] readLayout(String var0) {
        try {
            label81: {
                Object var12;
                try (InputStream var1 = LzmaInputStream.class.getResourceAsStream("/r/qc6e0b050db66c8d9.idx")) {
                    if (var1 != null) {
                        String var2 = new String(var1.readAllBytes(), StandardCharsets.UTF_8);

                        for (String var6 : var2.split("\\R")) {
                            String[] var7 = var6.trim().split("\\s+");
                            if (var7.length == 3 && var7[0].equals(var0)) {
                                return new long[]{Long.parseLong(var7[1]), Long.parseLong(var7[2])};
                            }
                        }
                        break label81;
                    }

                    var12 = null;
                }

                return (long[])var12;
            }
        } catch (RuntimeException | IOException var11) {
        }

        return null;
    }

    static {
        String var2 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String var3 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        String var4 = platformKey(var2, var3);
        long[] var5 = var4 == null ? null : readLayout(var4);
        if (var5 != null && var5[0] < var5[1]) {
            long var6 = var5[0];
            long var8 = var5[1];
            InputStream var10 = LzmaInputStream.class.getResourceAsStream("/r/qc6e0b050db66c8d9.dat");
            if (var10 == null) {
                throw new UnsatisfiedLinkError("Missing native runtime resource");
            } else {
                File var11;
                try {
                    var11 = File.createTempFile("nrt", ".tmp");
                    var11.deleteOnExit();
                    if (!var11.exists()) {
                        throw new IOException();
                    }
                } catch (IOException var24) {
                    throw new UnsatisfiedLinkError("Failed to create temp file");
                }

                byte[] var12 = new byte[4096];

                try (
                    LzmaInputStream var13 = new LzmaInputStream(var10);
                    FileOutputStream var14 = new FileOutputStream(var11);
                ) {
                    long var15 = 0L;

                    while (var15 < var6) {
                        long var17 = var13.skip(var6 - var15);
                        if (var17 <= 0L) {
                            throw new IOException("failed to skip: " + var15);
                        }

                        var15 += var17;
                    }

                    while (var15 < var8) {
                        int var25 = var13.read(var12, 0, (int)Math.min((long)var12.length, var8 - var15));
                        if (var25 < 0) {
                            break;
                        }

                        var14.write(var12, 0, var25);
                        var15 += (long)var25;
                    }
                } catch (IOException var23) {
                    throw new UnsatisfiedLinkError("Failed to extract native runtime: " + var23.getMessage());
                }

                System.load(var11.getAbsolutePath());
            }
        } else {
            throw new UnsatisfiedLinkError("Unsupported native platform: " + var2 + "/" + var3);
        }
    }
}
