package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: WatermarkDisplayRectUtils.kt */
/* loaded from: classes9.dex */
public final class wpn {
    @JvmStatic
    public static final RectF a(RectF rectF, int i, Size size, Size size2, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(rectF, "srcDisplayRect");
        Intrinsics.checkNotNullParameter(size, "photoSize");
        Intrinsics.checkNotNullParameter(size2, "previewBitmapSize");
        rectF.right = Math.min(rectF.right, (float) size.getWidth());
        rectF.bottom = Math.min(rectF.bottom, (float) size.getHeight());
        RectF c = c(size, rectF, i);
        if (!z2) {
            return c;
        }
        float max = ((float) Math.max(size.getWidth(), size.getHeight())) / ((float) Math.max(size2.getWidth(), size2.getHeight()));
        boolean z4 = true;
        if (!tgc.o(size.getWidth()) || !tgc.o(size.getHeight())) {
            z3 = false;
        } else {
            z3 = true;
        }
        RectF rectF2 = new RectF();
        if (max != 1.0f) {
            z4 = false;
        }
        if (!z4 || !z3) {
            float f = c.left / max;
            float f2 = c.top / max;
            float f3 = c.right / max;
            float f4 = c.bottom / max;
            if (z) {
                rectF2.left = f;
                rectF2.top = f2;
                rectF2.right = f3 + 0.5f;
                rectF2.bottom = f4 + 0.5f;
            } else {
                float n = (float) tgc.n(MathKt.roundToInt(f));
                float n2 = (float) tgc.n(MathKt.roundToInt(f2));
                float m = (float) tgc.m(MathKt.roundToInt(f3));
                float m2 = (float) tgc.m(MathKt.roundToInt(f4));
                float f5 = f - n;
                if (f5 > 0.0f || (f5 < 0.0f && Math.abs(f5) < 1.0f)) {
                    n += (float) 4;
                }
                float f6 = f2 - n2;
                if (f6 > 0.0f || (f6 < 0.0f && Math.abs(f6) < 1.0f)) {
                    n2 += (float) 4;
                }
                float f7 = m - f3;
                if ((f7 > 0.0f || (f7 < 0.0f && Math.abs(f7) < 1.0f)) && m > 4.0f) {
                    m -= (float) 4;
                }
                if (m2 > 4.0f) {
                    m2 -= (float) 4;
                }
                rectF2.left = n;
                rectF2.top = n2;
                rectF2.right = m;
                rectF2.bottom = m2;
            }
        } else {
            rectF2.set(c);
        }
        kg8.b("WatermarkDisplayRectUtil", 3, "[calculateFinalScaleRect] rotation:" + i + ", rotatedRect:" + c + ",photoSize:" + size + ", srcDisplayRect:" + rectF + ", scaleRect:" + rectF2);
        return rectF2;
    }

    public static /* synthetic */ RectF b(RectF rectF, int i, Size size, Size size2, boolean z, int i2) {
        boolean z2;
        boolean z3 = false;
        if ((i2 & 16) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i2 & 32) != 0) {
            z3 = true;
        }
        return a(rectF, i, size, size2, z2, z3);
    }

    @JvmStatic
    public static final RectF c(Size size, RectF rectF, int i) {
        Intrinsics.checkNotNullParameter(rectF, "captureRect");
        Intrinsics.checkNotNullParameter(size, "photoSize");
        Matrix matrix = new Matrix();
        matrix.setRotate((float) i, ((float) size.getWidth()) / 2.0f, ((float) size.getHeight()) / 2.0f);
        RectF rectF2 = new RectF();
        matrix.mapRect(rectF2, rectF);
        if (i % 180 != 0) {
            rectF2.offset(((float) (size.getHeight() - size.getWidth())) / 2.0f, ((float) (-(size.getHeight() - size.getWidth()))) / 2.0f);
        }
        return rectF2;
    }
}
