package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.Writer;
import java.nio.ByteBuffer;
import okio.Utf8;

/* compiled from: UTF8ByteBufferWriter.java */
/* loaded from: classes4.dex */
public final class b3n extends Writer implements b5j {

    /* renamed from: a  reason: collision with root package name */
    public ByteBuffer f2210a;
    public char b;

    public final void a(char c) {
        if (c < 55296 || c > 57343) {
            write(c);
        } else if (c < 56320) {
            this.b = c;
        } else {
            write((c - Utf8.LOG_SURROGATE_HEADER) + ((this.b - 55296) << 10) + 65536);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f2210a != null) {
            this.f2210a = null;
            this.b = 0;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        if (this.f2210a == null) {
            throw new IOException("Writer closed");
        }
    }

    @Override // com.oplus.aiunit.vision.b5j
    public final void reset() {
        this.f2210a = null;
        this.b = 0;
    }

    @Override // java.io.Writer
    public final void write(int i) {
        if ((i & -128) == 0) {
            this.f2210a.put((byte) i);
        } else if ((i & -2048) == 0) {
            this.f2210a.put((byte) ((i >> 6) | 192));
            this.f2210a.put((byte) ((i & 63) | 128));
        } else if ((-65536 & i) == 0) {
            this.f2210a.put((byte) ((i >> 12) | 224));
            this.f2210a.put((byte) (((i >> 6) & 63) | 128));
            this.f2210a.put((byte) ((i & 63) | 128));
        } else if ((-14680064 & i) == 0) {
            this.f2210a.put((byte) ((i >> 18) | PsExtractor.VIDEO_STREAM_MASK));
            this.f2210a.put((byte) (((i >> 12) & 63) | 128));
            this.f2210a.put((byte) (((i >> 6) & 63) | 128));
            this.f2210a.put((byte) ((i & 63) | 128));
        } else if ((-201326592 & i) == 0) {
            this.f2210a.put((byte) ((i >> 24) | 248));
            this.f2210a.put((byte) (((i >> 18) & 63) | 128));
            this.f2210a.put((byte) (((i >> 12) & 63) | 128));
            this.f2210a.put((byte) (((i >> 6) & 63) | 128));
            this.f2210a.put((byte) ((i & 63) | 128));
        } else if ((Integer.MIN_VALUE & i) == 0) {
            this.f2210a.put((byte) ((i >> 30) | 252));
            this.f2210a.put((byte) (((i >> 24) & 63) | 128));
            this.f2210a.put((byte) (((i >> 18) & 63) | 128));
            this.f2210a.put((byte) (((i >> 12) & 63) | 128));
            this.f2210a.put((byte) (((i >> 6) & 63) | 128));
            this.f2210a.put((byte) ((i & 63) | 128));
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
                this.f2210a.put((byte) c);
            } else {
                a(c);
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
                this.f2210a.put((byte) charAt);
            } else {
                a(charAt);
            }
            i = i4;
        }
    }
}
