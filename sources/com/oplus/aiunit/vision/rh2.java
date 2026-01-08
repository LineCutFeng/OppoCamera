package com.oplus.aiunit.vision;

import java.io.InputStream;
import org.apache.commons.codec.CharEncoding;

/* compiled from: ByteBuffer.java */
/* loaded from: classes.dex */
public final class rh2 {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f9480a;
    public int b;
    public String c;

    public rh2(int i) {
        this.c = null;
        this.f9480a = new byte[i];
        this.b = 0;
    }

    public final void a(int i) {
        byte[] bArr = this.f9480a;
        if (i > bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            this.f9480a = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public final String b() {
        if (this.c == null) {
            int i = this.b;
            if (i < 2) {
                this.c = "UTF-8";
            } else {
                byte[] bArr = this.f9480a;
                byte b = bArr[0];
                if (b == 0) {
                    if (i < 4 || bArr[1] != 0) {
                        this.c = CharEncoding.UTF_16BE;
                    } else if ((bArr[2] & 255) == 254 && (bArr[3] & 255) == 255) {
                        this.c = "UTF-32BE";
                    } else {
                        this.c = "UTF-32";
                    }
                } else if ((b & 255) < 128) {
                    if (bArr[1] != 0) {
                        this.c = "UTF-8";
                    } else if (i < 4 || bArr[2] != 0) {
                        this.c = "UTF-16LE";
                    } else {
                        this.c = "UTF-32LE";
                    }
                } else if ((b & 255) == 239) {
                    this.c = "UTF-8";
                } else if ((b & 255) == 254) {
                    this.c = "UTF-16";
                } else if (i < 4 || bArr[2] != 0) {
                    this.c = "UTF-16";
                } else {
                    this.c = "UTF-32";
                }
            }
        }
        return this.c;
    }

    public rh2(byte[] bArr) {
        this.c = null;
        this.f9480a = bArr;
        this.b = bArr.length;
    }

    public rh2(InputStream inputStream) {
        this.c = null;
        this.b = 0;
        this.f9480a = new byte[16384];
        while (true) {
            int read = inputStream.read(this.f9480a, this.b, 16384);
            if (read > 0) {
                int i = this.b + read;
                this.b = i;
                if (read == 16384) {
                    a(i + 16384);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
