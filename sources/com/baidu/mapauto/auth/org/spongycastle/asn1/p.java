package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public OutputStream f831a;

    /* loaded from: classes.dex */
    public class a extends p {
        public boolean b = true;

        public a(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p
        public final void a(int i) {
            if (this.b) {
                this.b = false;
            } else {
                this.f831a.write(i);
            }
        }
    }

    public p(OutputStream outputStream) {
        this.f831a = outputStream;
    }

    public x0 a() {
        return new x0(this.f831a);
    }

    public p b() {
        return new k1(this.f831a);
    }

    public void a(int i) {
        this.f831a.write(i);
    }

    public final void b(int i) {
        if (i > 127) {
            int i2 = i;
            int i3 = 1;
            while (true) {
                i2 >>>= 8;
                if (i2 == 0) {
                    break;
                }
                i3++;
            }
            a((byte) (i3 | 128));
            for (int i4 = (i3 - 1) * 8; i4 >= 0; i4 -= 8) {
                a((byte) (i >> i4));
            }
            return;
        }
        a((byte) i);
    }

    public void a(d dVar) {
        if (dVar != null) {
            dVar.c().a(this);
            return;
        }
        throw new IOException("null object detected");
    }

    public final void a(r rVar) {
        rVar.a(new a(this.f831a));
    }

    public final void a(byte[] bArr, int i) {
        a(i);
        b(bArr.length);
        this.f831a.write(bArr);
    }

    public final void a(int i, int i2) {
        if (i2 < 31) {
            a(i | i2);
            return;
        }
        a(i | 31);
        if (i2 < 128) {
            a(i2);
            return;
        }
        byte[] bArr = new byte[5];
        int i3 = 4;
        bArr[4] = (byte) (i2 & 127);
        do {
            i2 >>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | 128);
        } while (i2 > 127);
        this.f831a.write(bArr, i3, 5 - i3);
    }
}
