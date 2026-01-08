package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: ColorUtils.kt */
/* loaded from: classes4.dex */
public final class ml4 {
    public static void a(float[] fArr) {
        float f;
        Intrinsics.checkNotNullParameter(fArr, "hsb");
        float[] fArr2 = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr2[i] = 0.0f;
        }
        float f2 = fArr[2];
        if (f2 > 1.0E-4f || f2 < -1.0E-4f) {
            float f3 = fArr[1];
            if (f3 >= 1.0E-4f || f3 <= -1.0E-4f) {
                if (f2 <= 0.5f) {
                    f = (f3 + 1.0f) * f2;
                } else {
                    f = (f2 + f3) - (f3 * f2);
                }
                float f4 = (f2 * 2.0f) - f;
                float[] fArr3 = new float[3];
                fArr3[0] = fArr[0] + 0.33333334f;
                float f5 = fArr[0];
                fArr3[1] = f5;
                fArr3[2] = f5 - 0.33333334f;
                for (int i2 = 0; i2 < 3; i2++) {
                    float f6 = fArr3[i2];
                    if (f6 < 1.0E-4f) {
                        f6 += 1.0f;
                    } else if (f6 > 1.0f) {
                        f6 -= 1.0f;
                    }
                    fArr3[i2] = f6;
                    if (f6 * 6.0f < 1.0f) {
                        fArr2[i2] = ((f - f4) * f6 * 6.0f) + f4;
                    } else if (f6 * 2.0f < 1.0f) {
                        fArr2[i2] = f;
                    } else if (3.0f * f6 < 2.0f) {
                        fArr2[i2] = ((0.6666667f - f6) * (f - f4) * 6.0f) + f4;
                    } else {
                        fArr2[i2] = f4;
                    }
                }
            } else {
                fArr2[0] = f2;
                fArr2[1] = f2;
                fArr2[2] = f2;
            }
        }
        fArr2[0] = RangesKt.coerceIn(fArr2[0], 0.0f, 1.0f);
        fArr2[1] = RangesKt.coerceIn(fArr2[1], 0.0f, 1.0f);
        float coerceIn = RangesKt.coerceIn(fArr2[2], 0.0f, 1.0f);
        fArr2[2] = coerceIn;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = coerceIn;
    }

    public static void b(float[] fArr) {
        boolean z;
        float f;
        boolean z2;
        float f2;
        boolean z3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(fArr, "color");
        float coerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(fArr[0], fArr[1]), fArr[2]);
        float coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtMost(fArr[0], fArr[1]), fArr[2]);
        float f3 = coerceAtLeast + coerceAtMost;
        float f4 = coerceAtLeast - coerceAtMost;
        float f5 = f3 / 2.0f;
        int i = (coerceAtLeast > coerceAtMost ? 1 : (coerceAtLeast == coerceAtMost ? 0 : -1));
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (f3 > 1.0f) {
                f3 = 2.0f - f3;
            }
            f = f4 / f3;
        } else {
            f = 0.0f;
        }
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            float f6 = fArr[0];
            float f7 = (coerceAtLeast - f6) / f4;
            float f8 = fArr[1];
            float f9 = (coerceAtLeast - f8) / f4;
            float f10 = fArr[2];
            float f11 = (coerceAtLeast - f10) / f4;
            if (f6 == coerceAtLeast) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                f2 = ((f11 + 6.0f) - f9) * 60.0f;
            } else {
                if (f8 == coerceAtLeast) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    f2 = ((f7 + 2.0f) - f11) * 60.0f;
                } else {
                    if (f10 == coerceAtLeast) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        f2 = ((f9 + 4.0f) - f7) * 60.0f;
                    } else {
                        f2 = 0.0f;
                    }
                }
            }
            if (f2 > 360.0f) {
                f2 -= 360.0f;
            }
        } else {
            f2 = 0.0f;
        }
        float f12 = f2 / 360.0f;
        fArr[0] = f12;
        fArr[1] = f;
        fArr[2] = f5;
        fArr[0] = RangesKt.coerceIn(f12, 0.0f, 1.0f);
        fArr[1] = RangesKt.coerceIn(fArr[1], 0.0f, 1.0f);
        fArr[2] = RangesKt.coerceIn(fArr[2], 0.0f, 1.0f);
    }
}
