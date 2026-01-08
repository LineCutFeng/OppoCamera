package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import java.io.EOFException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class o1 extends t1 {
    public static final byte[] e = new byte[0];
    public final int c;
    public int d;

    public o1(int i, InputStream inputStream) {
        super(i, inputStream);
        if (i >= 0) {
            this.c = i;
            this.d = i;
            if (i == 0) {
                b();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("negative lengths not allowed");
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.t1
    public final int a() {
        return this.d;
    }

    public final byte[] c() {
        int i = this.d;
        if (i == 0) {
            return e;
        }
        byte[] bArr = new byte[i];
        InputStream inputStream = this.f841a;
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, 0 + i2, i - i2);
            if (read < 0) {
                break;
            }
            i2 += read;
        }
        int i3 = i - i2;
        this.d = i3;
        if (i3 == 0) {
            b();
            return bArr;
        }
        StringBuilder a2 = b.a("DEF length ");
        a2.append(this.c);
        a2.append(" object truncated by ");
        a2.append(this.d);
        throw new EOFException(a2.toString());
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.d == 0) {
            return -1;
        }
        int read = this.f841a.read();
        if (read >= 0) {
            int i = this.d - 1;
            this.d = i;
            if (i == 0) {
                b();
            }
            return read;
        }
        StringBuilder a2 = b.a("DEF length ");
        a2.append(this.c);
        a2.append(" object truncated by ");
        a2.append(this.d);
        throw new EOFException(a2.toString());
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.d;
        if (i3 == 0) {
            return -1;
        }
        int read = this.f841a.read(bArr, i, Math.min(i2, i3));
        if (read >= 0) {
            int i4 = this.d - read;
            this.d = i4;
            if (i4 == 0) {
                b();
            }
            return read;
        }
        StringBuilder a2 = b.a("DEF length ");
        a2.append(this.c);
        a2.append(" object truncated by ");
        a2.append(this.d);
        throw new EOFException(a2.toString());
    }
}
