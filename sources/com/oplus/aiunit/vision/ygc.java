package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.Locale;

/* compiled from: Matrix.java */
/* loaded from: classes10.dex */
public class ygc implements Closeable {
    public static final float[] c = new float[4];
    public static final float[] d = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static final ArrayDeque e = new ArrayDeque();
    public static final a f = new a(0);

    /* renamed from: a  reason: collision with root package name */
    public boolean f12550a = false;
    public final float[] b = new float[32];

    public ygc() {
        G0();
    }

    public static ygc k() {
        ygc ygc;
        ArrayDeque arrayDeque = e;
        synchronized (arrayDeque) {
            ygc = (ygc) arrayDeque.poll();
            if (ygc == null) {
                ygc = new ygc();
            }
            ygc.f12550a = false;
            ygc.reset();
        }
        return ygc;
    }

    public void G0() {
        Matrix.setIdentityM(this.b, 0);
    }

    public void Q(float f2, float f3) {
        Matrix.scaleM(this.b, 0, f2, f3, 1.0f);
    }

    public void X(float f2, float f3, float f4, float f5) {
        float[] fArr = this.b;
        Matrix.translateM(fArr, 0, f4, f5, 0.0f);
        Matrix.scaleM(fArr, 0, f2, f3, 1.0f);
        Matrix.translateM(fArr, 0, -f4, -f5, 0.0f);
    }

    public final void a(float[] fArr, float[] fArr2, int i, int i2) {
        float[] fArr3 = d;
        if (i2 == 2) {
            int i3 = 0;
            while (i3 < i) {
                int i4 = i3 + 0;
                fArr3[0] = fArr[i4];
                int i5 = i3 + 1 + 0;
                fArr3[1] = fArr[i5];
                fArr3[2] = 0.0f;
                fArr3[3] = (float) 1;
                Matrix.multiplyMV(fArr3, 4, this.b, 0, fArr3, 0);
                fArr2[i4] = fArr3[4];
                fArr2[i5] = fArr3[5];
                i3 += i2;
            }
        } else if (i2 == 3) {
            int i6 = 0;
            while (i6 < i) {
                int i7 = i6 + 0;
                fArr3[0] = fArr[i7];
                int i8 = i6 + 1 + 0;
                fArr3[1] = fArr[i8];
                int i9 = i6 + 2 + 0;
                fArr3[2] = fArr[i9];
                fArr3[3] = (float) 1;
                Matrix.multiplyMV(fArr3, 4, this.b, 0, fArr3, 0);
                fArr2[i7] = fArr3[4];
                fArr2[i8] = fArr3[5];
                fArr2[i9] = fArr3[6];
                i6 += i2;
            }
        }
    }

    public final void c(tan tan) {
        float[] fArr = c;
        Matrix.multiplyMV(fArr, 0, this.b, 0, tan.b, 0);
        for (int i = 0; i < 4; i++) {
            tan.b[i] = fArr[i];
        }
        tan.d();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        n();
    }

    public void m(ygc ygc) {
        float[] fArr = this.b;
        Matrix.multiplyMM(fArr, 16, ygc.b, 0, fArr, 0);
        int i = 16;
        int i2 = 0;
        while (i < 32) {
            float[] fArr2 = this.b;
            fArr2[i2] = fArr2[i];
            i++;
            i2++;
        }
    }

    public void n() {
        if (!this.f12550a) {
            this.f12550a = true;
            reset();
            ArrayDeque arrayDeque = e;
            synchronized (arrayDeque) {
                arrayDeque.offer(this);
            }
        }
    }

    public void n0(ygc ygc) {
        System.arraycopy(ygc.b, 0, this.b, 0, 16);
    }

    public void reset() {
        G0();
    }

    public void s(float f2, float f3, float f4) {
        float[] fArr = this.b;
        Matrix.translateM(fArr, 0, f3, f4, 0.0f);
        Matrix.rotateM(this.b, 0, f2, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -f3, -f4, 0.0f);
    }

    public void t0(float f2, float f3) {
        Matrix.translateM(this.b, 0, f2, f3, 0.0f);
    }

    @Override // java.lang.Object
    public final String toString() {
        Locale locale = Locale.ENGLISH;
        float[] fArr = this.b;
        return String.format(locale, "Matrix[%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f];", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]), Float.valueOf(fArr[3]), Float.valueOf(fArr[4]), Float.valueOf(fArr[5]), Float.valueOf(fArr[6]), Float.valueOf(fArr[7]), Float.valueOf(fArr[8]), Float.valueOf(fArr[9]), Float.valueOf(fArr[10]), Float.valueOf(fArr[11]), Float.valueOf(fArr[12]), Float.valueOf(fArr[13]), Float.valueOf(fArr[14]), Float.valueOf(fArr[15]));
    }

    /* compiled from: Matrix.java */
    /* loaded from: classes10.dex */
    public static final class a extends ygc {
        public a(int i) {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void G0() {
        }

        @Override // com.oplus.aiunit.vision.ygc, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void n() {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void reset() {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void m(ygc ygc) {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void n0(ygc ygc) {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void Q(float f, float f2) {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void t0(float f, float f2) {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void s(float f, float f2, float f3) {
        }

        @Override // com.oplus.aiunit.vision.ygc
        public final void X(float f, float f2, float f3, float f4) {
        }
    }
}
