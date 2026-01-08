package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* compiled from: Vector.java */
/* loaded from: classes10.dex */
public final class tan implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final int f10267a;
    public final float[] b;

    static {
        new tan(0.0f, 1.0f, 0.0f, 0);
    }

    public tan() {
        this.f10267a = 1;
        this.b = new float[4];
        a();
    }

    public final void a() {
        float[] fArr = this.b;
        fArr[0] = 0.0f;
        int i = this.f10267a;
        fArr[1] = (float) i;
        fArr[2] = 0.0f;
        fArr[3] = (float) i;
    }

    public final void b(float f, float f2, float f3) {
        float[] fArr = this.b;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        d();
    }

    @Override // java.lang.Object
    public final Object clone() {
        tan tan = new tan();
        for (int i = 0; i < 4; i++) {
            tan.b[i] = this.b[i];
        }
        tan.d();
        return tan;
    }

    public final void d() {
        int i = this.f10267a;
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
    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof tan)) {
            return super.equals(obj);
        }
        float[] fArr = ((tan) obj).b;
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
        int i = this.f10267a + 31;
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

    public tan(float f, float f2, float f3, int i) {
        int i2 = 1;
        this.f10267a = 1;
        this.b = r1;
        float[] fArr = {f, f2, f3, (float) i};
        this.f10267a = i == 0 ? 0 : i2;
        d();
    }
}
