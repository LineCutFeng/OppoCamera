package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;

/* compiled from: NinePatchTexture.java */
/* loaded from: classes10.dex */
public final class rjd extends cyi {
    public pjd x;
    public final a<qjd> y = new a<>();

    /* compiled from: NinePatchTexture.java */
    /* loaded from: classes10.dex */
    public static class a<V> {

        /* renamed from: a  reason: collision with root package name */
        public final int[] f9508a = new int[16];
        public final V[] b = (V[]) new Object[16];
        public int c;
    }

    public rjd(Context context, int i) {
        super(context, i);
    }

    @Override // com.oplus.aiunit.vision.zy1
    public final void l(GLCanvas gLCanvas, int i, int i2, int i3, int i4) {
        qjd[] qjdArr;
        int[] iArr;
        qjd qjd;
        qjd qjd2;
        boolean h = h();
        int i5 = 0;
        a<qjd> aVar = this.y;
        if (!h) {
            for (int i6 = 0; i6 < aVar.c; i6++) {
                aVar.b[i6] = null;
            }
            aVar.c = 0;
        }
        if (i3 > 0 && i4 > 0) {
            int i7 = (i3 << 16) | i4;
            while (true) {
                int i8 = aVar.c;
                qjdArr = aVar.b;
                iArr = aVar.f9508a;
                if (i5 >= i8) {
                    qjd = null;
                    break;
                }
                int i9 = iArr[i5];
                if (i9 != i7) {
                    i5++;
                } else if (i8 <= 8 || i5 <= 0) {
                    qjd = qjdArr[i5];
                } else {
                    int i10 = i5 - 1;
                    iArr[i5] = iArr[i10];
                    iArr[i10] = i9;
                    qjd = qjdArr[i5];
                    qjdArr[i5] = qjdArr[i10];
                    qjdArr[i10] = qjd;
                }
            }
            qjd qjd3 = qjd;
            if (qjd3 == null) {
                qjd3 = new qjd(this, i3, i4);
                int i11 = aVar.c;
                if (i11 == 16) {
                    qjd2 = qjdArr[15];
                    iArr[15] = i7;
                    qjdArr[15] = qjd3;
                } else {
                    iArr[i11] = i7;
                    qjdArr[i11] = qjd3;
                    aVar.c = i11 + 1;
                    qjd2 = null;
                }
                qjd qjd4 = qjd2;
                if (qjd4 != null) {
                    qjd4.a(gLCanvas);
                }
            }
            if (qjd3.d == 0) {
                qjd3.d = ((pe8) gLCanvas).d0(qjd3.f9024a);
            }
            if (qjd3.e == 0) {
                qjd3.e = ((pe8) gLCanvas).d0(qjd3.b);
            }
            if (qjd3.f == 0) {
                qjd3.f = ((pe8) gLCanvas).e0(qjd3.c);
            }
            qjd3.f9024a = null;
            qjd3.b = null;
            qjd3.c = null;
            ((pe8) gLCanvas).C(this, i, i2, qjd3.d, qjd3.e, qjd3.f, qjd3.g);
        }
    }

    @Override // com.oplus.aiunit.vision.w6n, com.oplus.aiunit.vision.zy1
    public final void o() {
        qjd[] qjdArr;
        GLCanvas gLCanvas = this.i;
        if (gLCanvas != null) {
            a<qjd> aVar = this.y;
            int i = aVar.c;
            int i2 = 0;
            while (true) {
                qjdArr = aVar.b;
                if (i2 >= i) {
                    break;
                }
                qjdArr[i2].a(gLCanvas);
                i2++;
            }
            for (int i3 = 0; i3 < aVar.c; i3++) {
                qjdArr[i3] = null;
            }
            aVar.c = 0;
            super.o();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cc  */
    @Override // com.oplus.aiunit.vision.cyi, com.oplus.aiunit.vision.w6n
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap w() {
        /*
        // Method dump skipped, instructions count: 237
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rjd.w():android.graphics.Bitmap");
    }
}
