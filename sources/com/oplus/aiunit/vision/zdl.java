package com.oplus.aiunit.vision;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StrictLineReader.java */
/* loaded from: classes5.dex */
public final class zdl implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final InputStream f12958a;
    public final Charset b;
    public byte[] c;
    public int d;
    public int e;

    /* compiled from: StrictLineReader.java */
    /* loaded from: classes5.dex */
    public class a extends ByteArrayOutputStream {
        public a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream, java.lang.Object
        public final String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, zdl.this.b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public zdl(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        } else if (charset.equals(k9n.f6243a)) {
            this.f12958a = fileInputStream;
            this.b = charset;
            this.c = new byte[8192];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    public final String a() {
        int i;
        synchronized (this.f12958a) {
            byte[] bArr = this.c;
            if (bArr != null) {
                if (this.d >= this.e) {
                    int read = this.f12958a.read(bArr, 0, bArr.length);
                    if (read != -1) {
                        this.d = 0;
                        this.e = read;
                    } else {
                        throw new EOFException();
                    }
                }
                for (int i2 = this.d; i2 != this.e; i2++) {
                    byte[] bArr2 = this.c;
                    if (bArr2[i2] == 10) {
                        int i3 = this.d;
                        if (i2 != i3) {
                            i = i2 - 1;
                            if (bArr2[i] == 13) {
                                String str = new String(bArr2, i3, i - i3, this.b.name());
                                this.d = i2 + 1;
                                return str;
                            }
                        }
                        i = i2;
                        String str = new String(bArr2, i3, i - i3, this.b.name());
                        this.d = i2 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.e - this.d) + 80);
                while (true) {
                    byte[] bArr3 = this.c;
                    int i4 = this.d;
                    aVar.write(bArr3, i4, this.e - i4);
                    this.e = -1;
                    byte[] bArr4 = this.c;
                    int read2 = this.f12958a.read(bArr4, 0, bArr4.length);
                    if (read2 != -1) {
                        this.d = 0;
                        this.e = read2;
                        for (int i5 = 0; i5 != this.e; i5++) {
                            byte[] bArr5 = this.c;
                            if (bArr5[i5] == 10) {
                                int i6 = this.d;
                                if (i5 != i6) {
                                    aVar.write(bArr5, i6, i5 - i6);
                                }
                                this.d = i5 + 1;
                                return aVar.toString();
                            }
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            } else {
                throw new IOException("LineReader is closed");
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f12958a) {
            if (this.c != null) {
                this.c = null;
                this.f12958a.close();
            }
        }
    }
}
