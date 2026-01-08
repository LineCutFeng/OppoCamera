package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: OplusExifModifier.java */
/* loaded from: classes9.dex */
public final class bhe {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f2369a;
    public final zge b;
    public final ArrayList c = new ArrayList();
    public final ahe d;
    public final int e;

    /* compiled from: OplusExifModifier.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f2370a;
        public final ehe b;

        public a(ehe ehe, int i) {
            this.b = ehe;
            this.f2370a = i;
        }
    }

    public bhe(ByteBuffer byteBuffer, ahe ahe) {
        Throwable th;
        qge qge;
        this.f2369a = byteBuffer;
        int position = byteBuffer.position();
        this.e = position;
        this.d = ahe;
        try {
            qge = new qge(byteBuffer);
            try {
                dhe dhe = new dhe(qge, 63, ahe);
                this.b = new zge(dhe.f3271a.c.order());
                this.e = position + dhe.p;
                byteBuffer.position(0);
                ahe.c(qge);
            } catch (Throwable th2) {
                th = th2;
                ahe.c(qge);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qge = null;
        }
    }

    public final boolean a() {
        Throwable th;
        int i;
        ehe ehe;
        ehe b;
        zge zge = this.b;
        qge qge = null;
        hhe hhe = null;
        try {
            qge qge2 = new qge(this.f2369a);
            try {
                hhe c = zge.c(4);
                hhe[] hheArr = {zge.c(0), zge.c(1), zge.c(2), zge.c(3), c};
                if (hheArr[0] != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (hheArr[1] != null) {
                    i |= 2;
                }
                if (hheArr[2] != null) {
                    i |= 4;
                }
                if (c != null) {
                    i |= 8;
                }
                if (hheArr[3] != null) {
                    i |= 16;
                }
                dhe dhe = new dhe(qge2, i, this.d);
                for (int f = dhe.f(); f != 5; f = dhe.f()) {
                    if (f == 0) {
                        hhe hhe2 = hheArr[dhe.e];
                        if (hhe2 == null) {
                            dhe.k();
                        }
                        hhe = hhe2;
                    } else if (f == 1 && (ehe = dhe.f) != null) {
                        short s = ehe.f3691a;
                        if (!(hhe == null || (b = hhe.b(s)) == null)) {
                            if (b.d == ehe.d && b.b == ehe.b) {
                                this.c.add(new a(b, ehe.g));
                                hhe.c(s);
                                if (hhe.b.size() == 0) {
                                    dhe.k();
                                }
                            }
                            ahe.c(qge2);
                            return false;
                        }
                    }
                }
                for (int i2 = 0; i2 < 5; i2++) {
                    hhe hhe3 = hheArr[i2];
                    if (hhe3 != null && hhe3.b.size() > 0) {
                        ahe.c(qge2);
                        return false;
                    }
                }
                b();
                ahe.c(qge2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                qge = qge2;
                ahe.c(qge);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void b() {
        ByteOrder byteOrder = this.b.d;
        ByteBuffer byteBuffer = this.f2369a;
        byteBuffer.order(byteOrder);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            ehe ehe = aVar.b;
            byteBuffer.position(aVar.f2370a + this.e);
            int i = 0;
            switch (ehe.b) {
                case 1:
                case 7:
                    byte[] bArr = new byte[ehe.d];
                    ehe.c(bArr);
                    byteBuffer.put(bArr);
                    break;
                case 2:
                    byte[] bArr2 = (byte[]) ehe.f;
                    if (bArr2.length != ehe.d) {
                        byteBuffer.put(bArr2);
                        byteBuffer.put((byte) 0);
                        break;
                    } else {
                        bArr2[bArr2.length - 1] = 0;
                        byteBuffer.put(bArr2);
                        break;
                    }
                case 3:
                    int i2 = ehe.d;
                    while (i < i2) {
                        byteBuffer.putShort((short) ((int) ehe.g(i)));
                        i++;
                    }
                    break;
                case 4:
                case 9:
                    int i3 = ehe.d;
                    while (i < i3) {
                        byteBuffer.putInt((int) ehe.g(i));
                        i++;
                    }
                    break;
                case 5:
                case 10:
                    int i4 = ehe.d;
                    while (i < i4) {
                        she e = ehe.e(i);
                        byteBuffer.putInt((int) e.f9930a);
                        byteBuffer.putInt((int) e.b);
                        i++;
                    }
                    break;
            }
        }
    }
}
