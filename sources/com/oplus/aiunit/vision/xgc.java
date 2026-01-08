package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.Locale;

/* compiled from: Matrix.java */
/* loaded from: classes9.dex */
public class xgc implements Closeable {
    public static final float[] c = new float[4];
    public static final ArrayDeque d = new ArrayDeque();

    /* renamed from: a  reason: collision with root package name */
    public boolean f12110a = false;
    public final float[] b = new float[32];

    static {
        new a(0);
    }

    public xgc() {
        n0();
    }

    public static xgc c() {
        xgc xgc;
        ArrayDeque arrayDeque = d;
        synchronized (arrayDeque) {
            xgc = (xgc) arrayDeque.poll();
            if (xgc == null) {
                xgc = new xgc();
            }
            xgc.f12110a = false;
            xgc.reset();
        }
        return xgc;
    }

    public void Q(xgc xgc) {
        System.arraycopy(xgc.b, 0, this.b, 0, 16);
    }

    public void X(float f, float f2) {
        Matrix.translateM(this.b, 0, f, f2, 0.0f);
    }

    public final void a(van van) {
        float[] fArr = c;
        Matrix.multiplyMV(fArr, 0, this.b, 0, van.b, 0);
        for (int i = 0; i < 4; i++) {
            van.b[i] = fArr[i];
        }
        van.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m();
    }

    public void k(xgc xgc) {
        float[] fArr = this.b;
        Matrix.multiplyMM(fArr, 16, fArr, 0, xgc.b, 0);
        int i = 16;
        int i2 = 0;
        while (i < 32) {
            float[] fArr2 = this.b;
            fArr2[i2] = fArr2[i];
            i++;
            i2++;
        }
    }

    public void m() {
        if (!this.f12110a) {
            this.f12110a = true;
            reset();
            ArrayDeque arrayDeque = d;
            synchronized (arrayDeque) {
                arrayDeque.offer(this);
            }
        }
    }

    public void n(float f) {
        float[] fArr = this.b;
        Matrix.translateM(fArr, 0, 0.0f, 0.0f, 0.0f);
        Matrix.rotateM(this.b, 0, f, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.0f, 0.0f);
    }

    public void n0() {
        Matrix.setIdentityM(this.b, 0);
    }

    public void reset() {
        n0();
    }

    public void s(float f, float f2) {
        Matrix.scaleM(this.b, 0, f, f2, 1.0f);
    }

    @Override // java.lang.Object
    public final String toString() {
        Locale locale = Locale.ENGLISH;
        float[] fArr = this.b;
        return String.format(locale, "Matrix[%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f];", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]), Float.valueOf(fArr[3]), Float.valueOf(fArr[4]), Float.valueOf(fArr[5]), Float.valueOf(fArr[6]), Float.valueOf(fArr[7]), Float.valueOf(fArr[8]), Float.valueOf(fArr[9]), Float.valueOf(fArr[10]), Float.valueOf(fArr[11]), Float.valueOf(fArr[12]), Float.valueOf(fArr[13]), Float.valueOf(fArr[14]), Float.valueOf(fArr[15]));
    }

    /* compiled from: Matrix.java */
    /* loaded from: classes9.dex */
    public static final class a extends xgc {
        public a(int i) {
        }

        @Override // com.oplus.aiunit.vision.xgc, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void m() {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void n0() {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void reset() {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void Q(xgc xgc) {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void k(xgc xgc) {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void n(float f) {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void X(float f, float f2) {
        }

        @Override // com.oplus.aiunit.vision.xgc
        public final void s(float f, float f2) {
        }
    }
}
