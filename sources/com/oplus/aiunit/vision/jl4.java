package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: ColorSupportUtil.java */
/* loaded from: classes11.dex */
public final class jl4 {

    /* renamed from: a  reason: collision with root package name */
    public static final float[] f5939a = {0.9f, 1.0f, 1.1f, 1.25f, 1.45f, 1.65f};

    public static Path a(RectF rectF, float f) {
        float f2;
        Path path = new Path();
        path.reset();
        float f3 = rectF.left;
        float f4 = rectF.right;
        float f5 = rectF.top;
        float f6 = rectF.bottom;
        float max = Math.max(f, 0.0f);
        float f7 = f4 - f3;
        float f8 = f6 - f5;
        float f9 = f7 / 2.0f;
        float f10 = f8 / 2.0f;
        float min = Math.min(f9, f10);
        if (min <= 0.0f) {
            kg8.j(3, "ColorSupportUtil", "getPath: width or height is zero");
            path.close();
            return path;
        }
        float f11 = max / min;
        float f12 = max / 100.0f;
        float f13 = 1.0f;
        if (((double) f11) > 0.5d) {
            f2 = 1.0f - (Math.min(1.0f, (f11 - 0.5f) / 0.4f) * 0.13877845f);
        } else {
            f2 = 1.0f;
        }
        if (f11 > 0.6f) {
            f13 = 1.0f + (Math.min(1.0f, (f11 - 0.6f) / 0.3f) * 0.042454004f);
        }
        float f14 = f12 * 4.64f;
        float f15 = f12 * 13.36f;
        float f16 = f12 * 22.07f;
        float f17 = f12 * 34.86f;
        float f18 = f12 * 51.16f;
        float f19 = f12 * 67.45f;
        float f20 = f2 * 128.19f * f12;
        float f21 = f13 * 83.62f * f12;
        path.moveTo(f3 + f9, f5);
        float max2 = Math.max(f9, f7 - f20) + f3;
        path.lineTo(max2, f5);
        float f22 = f3 + f7;
        float f23 = f22 - f21;
        float f24 = f22 - f19;
        float f25 = f5 + f14;
        float f26 = f22 - f18;
        float f27 = f5 + f15;
        path.cubicTo(f23, f5, f24, f25, f26, f27);
        float f28 = f22 - f17;
        float f29 = f5 + f16;
        float f30 = f22 - f16;
        float f31 = f5 + f17;
        float f32 = f22 - f15;
        float f33 = f5 + f18;
        path.cubicTo(f28, f29, f30, f31, f32, f33);
        float f34 = f22 - f14;
        float f35 = f5 + f19;
        float f36 = f5 + f21;
        path.cubicTo(f34, f35, f22, f36, f22, Math.min(f10, f20) + f5);
        path.lineTo(f22, Math.max(f10, f8 - f20) + f5);
        float f37 = f8 + f5;
        float f38 = f37 - f21;
        float f39 = f37 - f19;
        float f40 = f37 - f18;
        path.cubicTo(f22, f38, f34, f39, f32, f40);
        float f41 = f37 - f17;
        float f42 = f37 - f16;
        float f43 = f37 - f15;
        path.cubicTo(f30, f41, f28, f42, f26, f43);
        float f44 = f37 - f14;
        path.cubicTo(f24, f44, f23, f37, max2, f37);
        path.lineTo(Math.min(f9, f20) + f3, f37);
        float f45 = f3 + f21;
        float f46 = f19 + f3;
        float f47 = f18 + f3;
        path.cubicTo(f45, f37, f46, f44, f47, f43);
        float f48 = f17 + f3;
        float f49 = f16 + f3;
        float f50 = f15 + f3;
        path.cubicTo(f48, f42, f49, f41, f50, f40);
        float f51 = f3 + f14;
        path.cubicTo(f51, f39, f3, f38, f3, Math.max(f10, f20) + f5);
        path.lineTo(f3, Math.min(f10, f20) + f5);
        path.cubicTo(f3, f36, f51, f35, f50, f33);
        path.cubicTo(f49, f31, f48, f29, f47, f27);
        path.cubicTo(f46, f25, f45, f5, Math.min(f9, f20) + f3, f5);
        path.close();
        return path;
    }

    public static float b(float f, float f2, int i) {
        if (i < 2) {
            return f;
        }
        if (i > 6) {
            i = 6;
        }
        float f3 = f / f2;
        if (i != 2) {
            if (i != 3) {
                float f4 = f5939a[i - 1];
                if (f2 > f4) {
                    return f3 * f4;
                }
                return f3 * f2;
            } else if (f2 < 1.1f) {
                return f3 * 1.0f;
            } else {
                if (f2 < 1.45f) {
                    return f3 * 1.1f;
                }
                return f3 * 1.25f;
            }
        } else if (f2 < 1.1f) {
            return f3 * 1.0f;
        } else {
            return f3 * 1.1f;
        }
    }
}
