package com.oplus.aiunit.vision;

import com.google.common.base.Ascii;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.Reader;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import okio.Utf8;

/* compiled from: UTF8ByteBufferReader.java */
/* loaded from: classes4.dex */
public final class a3n extends Reader implements b5j {

    /* renamed from: a  reason: collision with root package name */
    public ByteBuffer f1776a;
    public int b;
    public int c;

    public final int a(byte b) {
        int i;
        if (b >= 0) {
            try {
                if (this.c == 0) {
                    return b;
                }
            } catch (BufferUnderflowException unused) {
                throw new CharConversionException("Incomplete Sequence");
            }
        }
        if ((b & 192) == 128 && (i = this.c) != 0) {
            int i2 = (b & Utf8.REPLACEMENT_BYTE) | (this.b << 6);
            this.b = i2;
            int i3 = i - 1;
            this.c = i3;
            if (i3 == 0) {
                return i2;
            }
            return a(this.f1776a.get());
        } else if ((b & 224) == 192 && this.c == 0) {
            this.b = b & Ascii.US;
            this.c = 1;
            return a(this.f1776a.get());
        } else if ((b & 240) == 224 && this.c == 0) {
            this.b = b & Ascii.SI;
            this.c = 2;
            return a(this.f1776a.get());
        } else if ((b & 248) == 240 && this.c == 0) {
            this.b = b & 7;
            this.c = 3;
            return a(this.f1776a.get());
        } else if ((b & 252) == 248 && this.c == 0) {
            this.b = b & 3;
            this.c = 4;
            return a(this.f1776a.get());
        } else if ((b & 254) == 252 && this.c == 0) {
            this.b = b & 1;
            this.c = 5;
            return a(this.f1776a.get());
        } else {
            throw new CharConversionException("Invalid UTF-8 Encoding");
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1776a != null) {
            reset();
        }
    }

    @Override // java.io.Reader
    public final int read() {
        ByteBuffer byteBuffer = this.f1776a;
        if (byteBuffer == null) {
            throw new IOException("Reader closed");
        } else if (!byteBuffer.hasRemaining()) {
            return -1;
        } else {
            byte b = this.f1776a.get();
            return b >= 0 ? b : a(b);
        }
    }

    @Override // java.io.Reader
    public final boolean ready() {
        ByteBuffer byteBuffer = this.f1776a;
        if (byteBuffer != null) {
            return byteBuffer.hasRemaining();
        }
        throw new IOException("Reader closed");
    }

    @Override // java.io.Reader, com.oplus.aiunit.vision.b5j
    public final void reset() {
        this.f1776a = null;
        this.b = 0;
        this.c = 0;
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) {
        int i3;
        ByteBuffer byteBuffer = this.f1776a;
        if (byteBuffer != null) {
            int i4 = i + i2;
            int remaining = byteBuffer.remaining();
            if (remaining <= 0) {
                return -1;
            }
            int i5 = i;
            while (i5 < i4) {
                int i6 = remaining - 1;
                if (remaining <= 0) {
                    return i5 - i;
                }
                byte b = this.f1776a.get();
                if (b >= 0) {
                    i3 = i5 + 1;
                    cArr[i5] = (char) b;
                } else if (i5 < i4 - 1) {
                    int a2 = a(b);
                    i6 = this.f1776a.remaining();
                    if (a2 < 65536) {
                        i3 = i5 + 1;
                        cArr[i5] = (char) a2;
                    } else if (a2 <= 1114111) {
                        int i7 = i5 + 1;
                        int i8 = a2 - 65536;
                        cArr[i5] = (char) ((i8 >> 10) + 55296);
                        i3 = i7 + 1;
                        cArr[i7] = (char) ((i8 & AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES) + Utf8.LOG_SURROGATE_HEADER);
                    } else {
                        throw new CharConversionException("Cannot convert U+" + Integer.toHexString(a2) + " to char (code greater than U+10FFFF)");
                    }
                } else {
                    ByteBuffer byteBuffer2 = this.f1776a;
                    byteBuffer2.position(byteBuffer2.position() - 1);
                    return i5 - i;
                }
                remaining = i6;
                i5 = i3;
            }
            return i2;
        }
        throw new IOException("Reader closed");
    }
}
