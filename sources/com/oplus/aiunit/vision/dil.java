package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: SuperTextExt.kt */
/* loaded from: classes8.dex */
public final class dil {
    @JvmStatic
    public static final float[] a(float[] fArr) {
        boolean z;
        float f;
        Intrinsics.checkNotNullParameter(fArr, "correctVertex");
        if (fArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return cjl.o;
        }
        int length = fArr.length / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            float f2 = fArr[i2];
            float f3 = 0.0f;
            if (f2 < 0.0f) {
                f = 0.0f;
            } else {
                f = RangesKt.coerceAtMost(f2, 1.0f);
            }
            fArr[i2] = f;
            int i3 = i2 + 1;
            float f4 = fArr[i3];
            if (f4 >= 0.0f) {
                f3 = RangesKt.coerceAtMost(f4, 1.0f);
            }
            fArr[i3] = f3;
        }
        return fArr;
    }

    @JvmStatic
    public static final int[] b(float[] fArr, int i, int i2) {
        if (fArr == null) {
            return null;
        }
        float[] a2 = a(fArr);
        int length = a2.length / 2;
        int[] iArr = new int[a2.length];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 2;
            iArr[i4] = (int) (a2[i4] * ((float) i));
            int i5 = i4 + 1;
            iArr[i5] = (int) (a2[i5] * ((float) i2));
        }
        return iArr;
    }
}
