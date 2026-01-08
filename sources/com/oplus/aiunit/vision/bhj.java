package com.oplus.aiunit.vision;

/* compiled from: Scroller2.java */
/* loaded from: classes10.dex */
public final class bhj {

    /* renamed from: a  reason: collision with root package name */
    public static final float[] f2373a = new float[101];
    public static final float[] b = new float[101];
    public static final float c;
    public static final float d;

    static {
        float f;
        float a2;
        float f2;
        float f3;
        float f4;
        float f5;
        float a3;
        float f6;
        float f7;
        float f8;
        Math.log(0.78d);
        Math.log(0.9d);
        float f9 = 0.0f;
        c = 0.0f;
        d = 0.0f;
        float f10 = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f11 = ((float) i) / 100.0f;
            float f12 = 1.0f;
            while (true) {
                f = 2.0f;
                a2 = vp1.a(f12, f9, 2.0f, f9);
                f2 = 3.0f;
                f3 = 1.0f - a2;
                f4 = a2 * 3.0f * f3;
                f5 = a2 * a2 * a2;
                float f13 = (((0.35000002f * a2) + (f3 * 0.175f)) * f4) + f5;
                if (((double) Math.abs(f13 - f11)) < 1.0E-5d) {
                    break;
                } else if (f13 > f11) {
                    f12 = a2;
                } else {
                    f9 = a2;
                }
            }
            f2373a[i] = (((f3 * 0.5f) + a2) * f4) + f5;
            float f14 = 1.0f;
            while (true) {
                a3 = vp1.a(f14, f10, f, f10);
                f6 = 1.0f - a3;
                f7 = f2 * a3 * f6;
                f8 = a3 * a3 * a3;
                float f15 = (((f6 * 0.5f) + a3) * f7) + f8;
                if (((double) Math.abs(f15 - f11)) < 1.0E-5d) {
                    break;
                }
                if (f15 > f11) {
                    f14 = a3;
                } else {
                    f10 = a3;
                }
                f = 2.0f;
                f2 = 3.0f;
            }
            b[i] = (((a3 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
        }
        f2373a[100] = 1.0f;
        b[100] = 1.0f;
        c = 8.0f;
        d = 1.0f;
        d = 1.0f / a(1.0f);
    }

    public static float a(float f) {
        float f2;
        float f3 = f * c;
        if (f3 < 1.0f) {
            f2 = f3 - (1.0f - ((float) Math.exp((double) (-f3))));
        } else {
            f2 = kw5.a(1.0f, (float) Math.exp((double) (1.0f - f3)), 0.63212055f, 0.36787945f);
        }
        return f2 * d;
    }
}
