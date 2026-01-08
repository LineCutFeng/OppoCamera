package com.heytap.nearx.cloudconfig.util;

import com.google.common.base.Ascii;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;

/* loaded from: classes6.dex */
public class Base64 {

    /* loaded from: classes6.dex */
    public static class DecInputStream extends InputStream {
        private final int[] base64;
        private final InputStream is;
        private final boolean isMIME;
        private int bits = 0;
        private int nextin = 18;
        private int nextout = -8;
        private boolean eof = false;
        private boolean closed = false;
        private byte[] sbBuf = new byte[1];

        public DecInputStream(InputStream inputStream, int[] iArr, boolean z) {
            this.is = inputStream;
            this.base64 = iArr;
            this.isMIME = z;
        }

        @Override // java.io.InputStream
        public int available() {
            if (!this.closed) {
                return this.is.available();
            }
            throw new IOException("Stream is closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.closed) {
                this.closed = true;
                this.is.close();
            }
        }

        @Override // java.io.InputStream
        public int read() {
            if (read(this.sbBuf, 0, 1) == -1) {
                return -1;
            }
            return this.sbBuf[0] & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int i3;
            if (this.closed) {
                throw new IOException("Stream is closed");
            } else if (this.eof && this.nextout < 0) {
                return -1;
            } else {
                if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                    throw new IndexOutOfBoundsException();
                }
                if (this.nextout >= 0) {
                    int i4 = i;
                    while (i2 != 0) {
                        i3 = i4 + 1;
                        int i5 = this.bits;
                        int i6 = this.nextout;
                        bArr[i4] = (byte) (i5 >> i6);
                        i2--;
                        int i7 = i6 - 8;
                        this.nextout = i7;
                        if (i7 < 0) {
                            this.bits = 0;
                        } else {
                            i4 = i3;
                        }
                    }
                    return i4 - i;
                }
                i3 = i;
                while (true) {
                    if (i2 <= 0) {
                        break;
                    }
                    int read = this.is.read();
                    if (read == -1) {
                        this.eof = true;
                        int i8 = this.nextin;
                        if (i8 != 18) {
                            if (i8 != 12) {
                                int i9 = i3 + 1;
                                int i10 = this.bits;
                                bArr[i3] = (byte) (i10 >> 16);
                                int i11 = i2 - 1;
                                if (i8 == 0) {
                                    if (i11 == 0) {
                                        this.bits = i10 >> 8;
                                        this.nextout = 0;
                                    } else {
                                        i3 = i9 + 1;
                                        bArr[i9] = (byte) (i10 >> 8);
                                    }
                                }
                                i3 = i9;
                            } else {
                                throw new IOException("Base64 stream has one un-decoded dangling byte.");
                            }
                        }
                        if (i3 == i) {
                            return -1;
                        }
                        return i3 - i;
                    } else if (read == 61) {
                        int i12 = this.nextin;
                        if (i12 == 18 || i12 == 12 || (i12 == 6 && this.is.read() != 61)) {
                            throw new IOException("Illegal base64 ending sequence:" + this.nextin);
                        }
                        int i13 = i3 + 1;
                        int i14 = this.bits;
                        bArr[i3] = (byte) (i14 >> 16);
                        int i15 = i2 - 1;
                        if (this.nextin == 0) {
                            if (i15 == 0) {
                                this.bits = i14 >> 8;
                                this.nextout = 0;
                            } else {
                                bArr[i13] = (byte) (i14 >> 8);
                                i3 = i13 + 1;
                                this.eof = true;
                            }
                        }
                        i3 = i13;
                        this.eof = true;
                    } else {
                        int i16 = this.base64[read];
                        if (i16 != -1) {
                            int i17 = this.bits;
                            int i18 = this.nextin;
                            this.bits = (i16 << i18) | i17;
                            if (i18 == 0) {
                                this.nextin = 18;
                                this.nextout = 16;
                                while (true) {
                                    int i19 = this.nextout;
                                    if (i19 < 0) {
                                        this.bits = 0;
                                        break;
                                    }
                                    int i20 = i3 + 1;
                                    bArr[i3] = (byte) (this.bits >> i19);
                                    i2--;
                                    int i21 = i19 - 8;
                                    this.nextout = i21;
                                    if (i2 == 0 && i21 >= 0) {
                                        return i20 - i;
                                    }
                                    i3 = i20;
                                }
                            } else {
                                this.nextin = i18 - 6;
                            }
                        } else if (!this.isMIME) {
                            throw new IOException("Illegal base64 character " + Integer.toString(i16, 16));
                        }
                    }
                }
                return i3 - i;
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class EncOutputStream extends FilterOutputStream {
        private int b0;
        private int b1;
        private int b2;
        private final char[] base64;
        private final boolean doPadding;
        private final int linemax;
        private final byte[] newline;
        private int leftover = 0;
        private boolean closed = false;
        private int linepos = 0;

        public EncOutputStream(OutputStream outputStream, char[] cArr, byte[] bArr, int i, boolean z) {
            super(outputStream);
            this.base64 = cArr;
            this.newline = bArr;
            this.linemax = i;
            this.doPadding = z;
        }

        private void checkNewline() {
            if (this.linepos == this.linemax) {
                ((FilterOutputStream) this).out.write(this.newline);
                this.linepos = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.closed) {
                this.closed = true;
                int i = this.leftover;
                if (i == 1) {
                    checkNewline();
                    ((FilterOutputStream) this).out.write(this.base64[this.b0 >> 2]);
                    ((FilterOutputStream) this).out.write(this.base64[(this.b0 << 4) & 63]);
                    if (this.doPadding) {
                        ((FilterOutputStream) this).out.write(61);
                        ((FilterOutputStream) this).out.write(61);
                    }
                } else if (i == 2) {
                    checkNewline();
                    ((FilterOutputStream) this).out.write(this.base64[this.b0 >> 2]);
                    ((FilterOutputStream) this).out.write(this.base64[((this.b0 << 4) & 63) | (this.b1 >> 4)]);
                    ((FilterOutputStream) this).out.write(this.base64[(this.b1 << 2) & 63]);
                    if (this.doPadding) {
                        ((FilterOutputStream) this).out.write(61);
                    }
                }
                this.leftover = 0;
                ((FilterOutputStream) this).out.close();
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) {
            write(new byte[]{(byte) (i & 255)}, 0, 1);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            if (this.closed) {
                throw new IOException("Stream is closed");
            } else if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            } else if (i2 != 0) {
                int i3 = this.leftover;
                if (i3 != 0) {
                    if (i3 == 1) {
                        int i4 = i + 1;
                        this.b1 = bArr[i] & 255;
                        i2--;
                        if (i2 == 0) {
                            this.leftover = i3 + 1;
                            return;
                        }
                        i = i4;
                    }
                    this.b2 = bArr[i] & 255;
                    i2--;
                    checkNewline();
                    ((FilterOutputStream) this).out.write(this.base64[this.b0 >> 2]);
                    ((FilterOutputStream) this).out.write(this.base64[((this.b0 << 4) & 63) | (this.b1 >> 4)]);
                    ((FilterOutputStream) this).out.write(this.base64[((this.b1 << 2) & 63) | (this.b2 >> 6)]);
                    ((FilterOutputStream) this).out.write(this.base64[this.b2 & 63]);
                    this.linepos += 4;
                    i++;
                }
                int i5 = i2 / 3;
                this.leftover = i2 - (i5 * 3);
                while (true) {
                    int i6 = i5 - 1;
                    if (i5 <= 0) {
                        break;
                    }
                    checkNewline();
                    int i7 = i + 1;
                    int i8 = i7 + 1;
                    int i9 = ((bArr[i] & 255) << 16) | ((bArr[i7] & 255) << 8) | (bArr[i8] & 255);
                    ((FilterOutputStream) this).out.write(this.base64[(i9 >>> 18) & 63]);
                    ((FilterOutputStream) this).out.write(this.base64[(i9 >>> 12) & 63]);
                    ((FilterOutputStream) this).out.write(this.base64[(i9 >>> 6) & 63]);
                    ((FilterOutputStream) this).out.write(this.base64[i9 & 63]);
                    this.linepos += 4;
                    i = i8 + 1;
                    i5 = i6;
                }
                int i10 = this.leftover;
                if (i10 == 1) {
                    this.b0 = bArr[i] & 255;
                } else if (i10 == 2) {
                    this.b0 = bArr[i] & 255;
                    this.b1 = bArr[i + 1] & 255;
                }
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class Encoder {
        private static final byte[] CRLF;
        private static final int MIMELINEMAX = 76;
        static final Encoder RFC2045;
        private final boolean doPadding;
        private final boolean isURL;
        private final int linemax;
        private final byte[] newline;
        private static final char[] toBase64 = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', IOUtils.DIR_SEPARATOR_UNIX};
        private static final char[] toBase64URL = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', Soundex.SILENT_MARKER, '_'};
        static final Encoder RFC4648 = new Encoder(false, null, -1, true);
        static final Encoder RFC4648_URLSAFE = new Encoder(true, null, -1, true);

        static {
            byte[] bArr = {Ascii.CR, 10};
            CRLF = bArr;
            RFC2045 = new Encoder(false, bArr, 76, true);
        }

        private int encode0(byte[] bArr, int i, int i2, byte[] bArr2) {
            char[] cArr;
            if (this.isURL) {
                cArr = toBase64URL;
            } else {
                cArr = toBase64;
            }
            int i3 = ((i2 - i) / 3) * 3;
            int i4 = i + i3;
            int i5 = this.linemax;
            if (i5 > 0 && i3 > (i5 / 4) * 3) {
                i3 = (i5 / 4) * 3;
            }
            int i6 = 0;
            while (i < i4) {
                int min = Math.min(i + i3, i4);
                int i7 = i;
                int i8 = i6;
                while (i7 < min) {
                    int i9 = i7 + 1;
                    int i10 = i9 + 1;
                    int i11 = ((bArr[i7] & 255) << 16) | ((bArr[i9] & 255) << 8);
                    int i12 = i10 + 1;
                    int i13 = i11 | (bArr[i10] & 255);
                    int i14 = i8 + 1;
                    bArr2[i8] = (byte) cArr[(i13 >>> 18) & 63];
                    int i15 = i14 + 1;
                    bArr2[i14] = (byte) cArr[(i13 >>> 12) & 63];
                    int i16 = i15 + 1;
                    bArr2[i15] = (byte) cArr[(i13 >>> 6) & 63];
                    i8 = i16 + 1;
                    bArr2[i16] = (byte) cArr[i13 & 63];
                    i7 = i12;
                }
                int i17 = ((min - i) / 3) * 4;
                i6 += i17;
                if (i17 == this.linemax && min < i2) {
                    byte[] bArr3 = this.newline;
                    int length = bArr3.length;
                    int i18 = 0;
                    while (i18 < length) {
                        bArr2[i6] = bArr3[i18];
                        i18++;
                        i6++;
                    }
                }
                i = min;
            }
            if (i >= i2) {
                return i6;
            }
            int i19 = i + 1;
            int i20 = bArr[i] & 255;
            int i21 = i6 + 1;
            bArr2[i6] = (byte) cArr[i20 >> 2];
            if (i19 == i2) {
                int i22 = i21 + 1;
                bArr2[i21] = (byte) cArr[(i20 << 4) & 63];
                if (!this.doPadding) {
                    return i22;
                }
                int i23 = i22 + 1;
                bArr2[i22] = kotlin.io.encoding.Base64.padSymbol;
                int i24 = i23 + 1;
                bArr2[i23] = kotlin.io.encoding.Base64.padSymbol;
                return i24;
            }
            int i25 = bArr[i19] & 255;
            int i26 = i21 + 1;
            bArr2[i21] = (byte) cArr[((i20 << 4) & 63) | (i25 >> 4)];
            int i27 = i26 + 1;
            bArr2[i26] = (byte) cArr[(i25 << 2) & 63];
            if (!this.doPadding) {
                return i27;
            }
            int i28 = i27 + 1;
            bArr2[i27] = kotlin.io.encoding.Base64.padSymbol;
            return i28;
        }

        private final int outLength(int i) {
            int i2;
            int i3;
            if (this.doPadding) {
                i2 = ((i + 2) / 3) * 4;
            } else {
                int i4 = i % 3;
                int i5 = (i / 3) * 4;
                if (i4 == 0) {
                    i3 = 0;
                } else {
                    i3 = i4 + 1;
                }
                i2 = i5 + i3;
            }
            int i6 = this.linemax;
            if (i6 > 0) {
                return i2 + (((i2 - 1) / i6) * this.newline.length);
            }
            return i2;
        }

        public byte[] encode(byte[] bArr) {
            int outLength = outLength(bArr.length);
            byte[] bArr2 = new byte[outLength];
            int encode0 = encode0(bArr, 0, bArr.length, bArr2);
            return encode0 != outLength ? Arrays.copyOf(bArr2, encode0) : bArr2;
        }

        public String encodeToString(byte[] bArr) {
            byte[] encode = encode(bArr);
            return new String(encode, 0, 0, encode.length);
        }

        public Encoder withoutPadding() {
            if (!this.doPadding) {
                return this;
            }
            return new Encoder(this.isURL, this.newline, this.linemax, false);
        }

        public OutputStream wrap(OutputStream outputStream) {
            char[] cArr;
            Objects.requireNonNull(outputStream);
            if (this.isURL) {
                cArr = toBase64URL;
            } else {
                cArr = toBase64;
            }
            return new EncOutputStream(outputStream, cArr, this.newline, this.linemax, this.doPadding);
        }

        private Encoder(boolean z, byte[] bArr, int i, boolean z2) {
            this.isURL = z;
            this.newline = bArr;
            this.linemax = i;
            this.doPadding = z2;
        }

        public int encode(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= outLength(bArr.length)) {
                return encode0(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for encoding all input bytes");
        }

        public ByteBuffer encode(ByteBuffer byteBuffer) {
            int i;
            int outLength = outLength(byteBuffer.remaining());
            byte[] bArr = new byte[outLength];
            if (byteBuffer.hasArray()) {
                i = encode0(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() + byteBuffer.arrayOffset(), bArr);
                byteBuffer.position(byteBuffer.limit());
            } else {
                int remaining = byteBuffer.remaining();
                byte[] bArr2 = new byte[remaining];
                byteBuffer.get(bArr2);
                i = encode0(bArr2, 0, remaining, bArr);
            }
            if (i != outLength) {
                bArr = Arrays.copyOf(bArr, i);
            }
            return ByteBuffer.wrap(bArr);
        }
    }

    private Base64() {
    }

    public static Decoder getDecoder() {
        return Decoder.RFC4648;
    }

    public static Encoder getEncoder() {
        return Encoder.RFC4648;
    }

    public static Decoder getMimeDecoder() {
        return Decoder.RFC2045;
    }

    public static Encoder getMimeEncoder() {
        return Encoder.RFC2045;
    }

    public static Decoder getUrlDecoder() {
        return Decoder.RFC4648_URLSAFE;
    }

    public static Encoder getUrlEncoder() {
        return Encoder.RFC4648_URLSAFE;
    }

    public static Encoder getMimeEncoder(int i, byte[] bArr) {
        Objects.requireNonNull(bArr);
        int[] iArr = Decoder.fromBase64;
        for (byte b : bArr) {
            if (iArr[b & 255] != -1) {
                throw new IllegalArgumentException("Illegal base64 line separator character 0x" + Integer.toString(b, 16));
            }
        }
        if (i <= 0) {
            return Encoder.RFC4648;
        }
        return new Encoder(false, bArr, (i >> 2) << 2, true);
    }

    /* loaded from: classes6.dex */
    public static class Decoder {
        static final Decoder RFC2045;
        static final Decoder RFC4648;
        static final Decoder RFC4648_URLSAFE;
        private static final int[] fromBase64;
        private static final int[] fromBase64URL;
        private final boolean isMIME;
        private final boolean isURL;

        static {
            int[] iArr = new int[256];
            fromBase64 = iArr;
            Arrays.fill(iArr, -1);
            for (int i = 0; i < Encoder.toBase64.length; i++) {
                fromBase64[Encoder.toBase64[i]] = i;
            }
            fromBase64[61] = -2;
            int[] iArr2 = new int[256];
            fromBase64URL = iArr2;
            Arrays.fill(iArr2, -1);
            for (int i2 = 0; i2 < Encoder.toBase64URL.length; i2++) {
                fromBase64URL[Encoder.toBase64URL[i2]] = i2;
            }
            fromBase64URL[61] = -2;
            RFC4648 = new Decoder(false, false);
            RFC4648_URLSAFE = new Decoder(true, false);
            RFC2045 = new Decoder(false, true);
        }

        private Decoder(boolean z, boolean z2) {
            this.isURL = z;
            this.isMIME = z2;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
            if (r11[r8] == 61) goto L_0x002f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x002f, code lost:
            if (r3 != 18) goto L_0x0078;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private int decode0(byte[] r11, int r12, int r13, byte[] r14) {
            /*
            // Method dump skipped, instructions count: 190
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.util.Base64.Decoder.decode0(byte[], int, int, byte[]):int");
        }

        private int outLength(byte[] bArr, int i, int i2) {
            int[] iArr;
            int i3;
            if (this.isURL) {
                iArr = fromBase64URL;
            } else {
                iArr = fromBase64;
            }
            int i4 = i2 - i;
            int i5 = 0;
            if (i4 == 0) {
                return 0;
            }
            if (i4 >= 2) {
                if (this.isMIME) {
                    int i6 = 0;
                    while (true) {
                        if (i >= i2) {
                            break;
                        }
                        int i7 = i + 1;
                        int i8 = bArr[i] & 255;
                        if (i8 == 61) {
                            i4 -= (i2 - i7) + 1;
                            break;
                        }
                        if (iArr[i8] == -1) {
                            i6++;
                        }
                        i = i7;
                    }
                    i4 -= i6;
                } else if (bArr[i2 - 1] == 61) {
                    i5 = bArr[i2 - 2] == 61 ? 2 : 1;
                }
                if (i5 == 0 && (i3 = i4 & 3) != 0) {
                    i5 = 4 - i3;
                }
                return (((i4 + 3) / 4) * 3) - i5;
            } else if (this.isMIME && iArr[0] == -1) {
                return 0;
            } else {
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
        }

        public byte[] decode(byte[] bArr) {
            int outLength = outLength(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[outLength];
            int decode0 = decode0(bArr, 0, bArr.length, bArr2);
            return decode0 != outLength ? Arrays.copyOf(bArr2, decode0) : bArr2;
        }

        public InputStream wrap(InputStream inputStream) {
            int[] iArr;
            Objects.requireNonNull(inputStream);
            if (this.isURL) {
                iArr = fromBase64URL;
            } else {
                iArr = fromBase64;
            }
            return new DecInputStream(inputStream, iArr, this.isMIME);
        }

        public byte[] decode(String str) {
            return decode(str.getBytes(StandardCharsets.ISO_8859_1));
        }

        public int decode(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= outLength(bArr, 0, bArr.length)) {
                return decode0(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for decoding all input bytes");
        }

        public ByteBuffer decode(ByteBuffer byteBuffer) {
            int i;
            int i2;
            byte[] bArr;
            int position = byteBuffer.position();
            try {
                if (byteBuffer.hasArray()) {
                    bArr = byteBuffer.array();
                    i2 = byteBuffer.arrayOffset() + byteBuffer.position();
                    i = byteBuffer.arrayOffset() + byteBuffer.limit();
                    byteBuffer.position(byteBuffer.limit());
                } else {
                    i = byteBuffer.remaining();
                    bArr = new byte[i];
                    byteBuffer.get(bArr);
                    i2 = 0;
                }
                byte[] bArr2 = new byte[outLength(bArr, i2, i)];
                return ByteBuffer.wrap(bArr2, 0, decode0(bArr, i2, i, bArr2));
            } catch (IllegalArgumentException e) {
                byteBuffer.position(position);
                throw e;
            }
        }
    }
}
