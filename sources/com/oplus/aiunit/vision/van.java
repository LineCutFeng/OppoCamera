package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* compiled from: Vector.java */
/* loaded from: classes9.dex */
public final class van implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final int f11170a;
    public final float[] b;

    static {
        new van(0.0f, 1.0f, 0.0f, 0);
    }

    public van() {
        this.f11170a = 1;
        this.b = r1;
        float f = (float) 1;
        float[] fArr = {0.0f, f, 0.0f, f};
    }

    public final void a() {
        int i = this.f11170a;
        if (i == 0) {
            float[] fArr = this.b;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = f3 * f3;
            float sqrt = (float) Math.sqrt((double) (f4 + (f2 * f2) + (f * f)));
            if (sqrt > 0.0f) {
                float f5 = 1.0f / sqrt;
                fArr[0] = fArr[0] * f5;
                fArr[1] = fArr[1] * f5;
                fArr[2] = fArr[2] * f5;
                fArr[3] = (float) i;
            }
        }
    }

    @Override // java.lang.Object
    public final Object clone() {
        van van = new van();
        for (int i = 0; i < 4; i++) {
            van.b[i] = this.b[i];
        }
        van.a();
        return van;
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof van)) {
            return super.equals(obj);
        }
        float[] fArr = ((van) obj).b;
        float[] fArr2 = this.b;
        int length = fArr2.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (Math.abs(fArr2[i] - fArr[i]) < 1.0E-6f) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        int i = this.f11170a + 31;
        float[] fArr = this.b;
        if (fArr == null || fArr.length <= 0) {
            return i * 31;
        }
        for (float f : fArr) {
            i = (i * 31) + Float.floatToIntBits(Float.valueOf(f).floatValue());
        }
        return i;
    }

    @Override // java.lang.Object
    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("Vector[");
        float[] fArr = this.b;
        for (float f : fArr) {
            stringBuffer.append(f + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public van(float f, float f2, float f3, int i) {
        int i2 = 1;
        this.f11170a = 1;
        this.b = r1;
        float[] fArr = {f, f2, f3, (float) i};
        this.f11170a = i == 0 ? 0 : i2;
        a();
    }
}
