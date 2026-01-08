package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import okio.Utf8;

/* compiled from: UTF8StreamWriter.java */
/* loaded from: classes4.dex */
public final class c3n extends Writer implements b5j {

    /* renamed from: a  reason: collision with root package name */
    public OutputStream f2635a;
    public final byte[] b = new byte[2048];
    public int c;
    public char d;

    public final void a() {
        OutputStream outputStream = this.f2635a;
        if (outputStream != null) {
            outputStream.write(this.b, 0, this.c);
            this.c = 0;
            return;
        }
        throw new IOException("Stream closed");
    }

    public final void c(char c) {
        if (c < 55296 || c > 57343) {
            write(c);
        } else if (c < 56320) {
            this.d = c;
        } else {
            write((c - Utf8.LOG_SURROGATE_HEADER) + ((this.d - 55296) << 10) + 65536);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f2635a != null) {
            a();
            this.f2635a.close();
            this.d = 0;
            this.c = 0;
            this.f2635a = null;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
        this.f2635a.flush();
    }

    @Override // com.oplus.aiunit.vision.b5j
    public final void reset() {
        this.d = 0;
        this.c = 0;
        this.f2635a = null;
    }

    @Override // java.io.Writer
    public final void write(int i) {
        int i2 = i & -128;
        byte[] bArr = this.b;
        if (i2 == 0) {
            int i3 = this.c;
            bArr[i3] = (byte) i;
            int i4 = i3 + 1;
            this.c = i4;
            if (i4 >= bArr.length) {
                a();
            }
        } else if ((i & -2048) == 0) {
            int i5 = this.c;
            bArr[i5] = (byte) ((i >> 6) | 192);
            int i6 = i5 + 1;
            this.c = i6;
            if (i6 >= bArr.length) {
                a();
            }
            int i7 = this.c;
            bArr[i7] = (byte) ((i & 63) | 128);
            int i8 = i7 + 1;
            this.c = i8;
            if (i8 >= bArr.length) {
                a();
            }
        } else if ((-65536 & i) == 0) {
            int i9 = this.c;
            bArr[i9] = (byte) ((i >> 12) | 224);
            int i10 = i9 + 1;
            this.c = i10;
            if (i10 >= bArr.length) {
                a();
            }
            int i11 = this.c;
            bArr[i11] = (byte) (((i >> 6) & 63) | 128);
            int i12 = i11 + 1;
            this.c = i12;
            if (i12 >= bArr.length) {
                a();
            }
            int i13 = this.c;
            bArr[i13] = (byte) ((i & 63) | 128);
            int i14 = i13 + 1;
            this.c = i14;
            if (i14 >= bArr.length) {
                a();
            }
        } else if ((-14680064 & i) == 0) {
            int i15 = this.c;
            bArr[i15] = (byte) ((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            int i16 = i15 + 1;
            this.c = i16;
            if (i16 >= bArr.length) {
                a();
            }
            int i17 = this.c;
            bArr[i17] = (byte) (((i >> 12) & 63) | 128);
            int i18 = i17 + 1;
            this.c = i18;
            if (i18 >= bArr.length) {
                a();
            }
            int i19 = this.c;
            bArr[i19] = (byte) (((i >> 6) & 63) | 128);
            int i20 = i19 + 1;
            this.c = i20;
            if (i20 >= bArr.length) {
                a();
            }
            int i21 = this.c;
            bArr[i21] = (byte) ((i & 63) | 128);
            int i22 = i21 + 1;
            this.c = i22;
            if (i22 >= bArr.length) {
                a();
            }
        } else if ((-201326592 & i) == 0) {
            int i23 = this.c;
            bArr[i23] = (byte) ((i >> 24) | 248);
            int i24 = i23 + 1;
            this.c = i24;
            if (i24 >= bArr.length) {
                a();
            }
            int i25 = this.c;
            bArr[i25] = (byte) (((i >> 18) & 63) | 128);
            int i26 = i25 + 1;
            this.c = i26;
            if (i26 >= bArr.length) {
                a();
            }
            int i27 = this.c;
            bArr[i27] = (byte) (((i >> 12) & 63) | 128);
            int i28 = i27 + 1;
            this.c = i28;
            if (i28 >= bArr.length) {
                a();
            }
            int i29 = this.c;
            bArr[i29] = (byte) (((i >> 6) & 63) | 128);
            int i30 = i29 + 1;
            this.c = i30;
            if (i30 >= bArr.length) {
                a();
            }
            int i31 = this.c;
            bArr[i31] = (byte) ((i & 63) | 128);
            int i32 = i31 + 1;
            this.c = i32;
            if (i32 >= bArr.length) {
                a();
            }
        } else if ((Integer.MIN_VALUE & i) == 0) {
            int i33 = this.c;
            bArr[i33] = (byte) ((i >> 30) | 252);
            int i34 = i33 + 1;
            this.c = i34;
            if (i34 >= bArr.length) {
                a();
            }
            int i35 = this.c;
            bArr[i35] = (byte) (((i >> 24) & 63) | 128);
            int i36 = i35 + 1;
            this.c = i36;
            if (i36 >= bArr.length) {
                a();
            }
            int i37 = this.c;
            bArr[i37] = (byte) (((i >> 18) & 63) | 128);
            int i38 = i37 + 1;
            this.c = i38;
            if (i38 >= bArr.length) {
                a();
            }
            int i39 = this.c;
            bArr[i39] = (byte) (((i >> 12) & 63) | 128);
            int i40 = i39 + 1;
            this.c = i40;
            if (i40 >= bArr.length) {
                a();
            }
            int i41 = this.c;
            bArr[i41] = (byte) (((i >> 6) & 63) | 128);
            int i42 = i41 + 1;
            this.c = i42;
            if (i42 >= bArr.length) {
                a();
            }
            int i43 = this.c;
            bArr[i43] = (byte) ((i & 63) | 128);
            int i44 = i43 + 1;
            this.c = i44;
            if (i44 >= bArr.length) {
                a();
            }
        } else {
            throw new CharConversionException(p15.a(i, new StringBuilder("Illegal character U+")));
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            int i4 = i + 1;
            char c = cArr[i];
            if (c < 128) {
                int i5 = this.c;
                byte[] bArr = this.b;
                bArr[i5] = (byte) c;
                int i6 = i5 + 1;
                this.c = i6;
                if (i6 >= bArr.length) {
                    a();
                }
            } else {
                c(c);
            }
            i = i4;
        }
    }

    @Override // java.io.Writer
    public final void write(String str, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            int i4 = i + 1;
            char charAt = str.charAt(i);
            if (charAt < 128) {
                int i5 = this.c;
                byte[] bArr = this.b;
                bArr[i5] = (byte) charAt;
                int i6 = i5 + 1;
                this.c = i6;
                if (i6 >= bArr.length) {
                    a();
                }
            } else {
                c(charAt);
            }
            i = i4;
        }
    }
}
