package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* compiled from: CloudShapePathUtil.java */
/* loaded from: classes6.dex */
public final class sq3 {
    public static void a(@NonNull Path path, RectF rectF, float f, boolean z, boolean z2) {
        float f2;
        float f3;
        float f4;
        if (f < 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = f;
        }
        path.reset();
        float f5 = rectF.left;
        float f6 = rectF.right;
        float f7 = rectF.bottom;
        float f8 = rectF.top;
        float f9 = f6 - f5;
        float f10 = f7 - f8;
        float f11 = f9 / 2.0f;
        float f12 = f10 / 2.0f;
        float f13 = 1.0f;
        if (((double) (f2 / Math.min(f11, f12))) > 0.5d) {
            f3 = 1.0f - (Math.min(1.0f, ((f2 / Math.min(f11, f12)) - 0.5f) / 0.4f) * 0.13877845f);
        } else {
            f3 = 1.0f;
        }
        if (f2 / Math.min(f11, f12) > 0.6f) {
            f13 = 1.0f + (Math.min(1.0f, ((f2 / Math.min(f11, f12)) - 0.6f) / 0.3f) * 0.042454004f);
        }
        path.moveTo(f5 + f11, f8);
        float f14 = f2 / 100.0f;
        float f15 = f14 * 128.19f * f3;
        path.lineTo(Math.max(f11, f9 - f15) + f5, f8);
        float f16 = f5 + f9;
        float f17 = f14 * 83.62f * f13;
        float f18 = f14 * 67.45f;
        float f19 = f14 * 4.64f;
        float f20 = f14 * 51.16f;
        float f21 = f14 * 13.36f;
        path.cubicTo(f16 - f17, f8, f16 - f18, f8 + f19, f16 - f20, f8 + f21);
        float f22 = f14 * 34.86f;
        float f23 = f14 * 22.07f;
        path.cubicTo(f16 - f22, f8 + f23, f16 - f23, f8 + f22, f16 - f21, f8 + f20);
        path.cubicTo(f16 - f19, f8 + f18, f16, f8 + f17, f16, Math.min(f12, f15) + f8);
        if (!z2) {
            path.lineTo(f9 + f5, f8 + f10);
            f4 = f11;
        } else {
            float f24 = f5 + f9;
            float f25 = f2 / 100.0f;
            float f26 = f25 * 128.19f * f3;
            path.lineTo(f24, Math.max(f12, f10 - f26) + f8);
            float f27 = f8 + f10;
            float f28 = f25 * 83.62f * f13;
            float f29 = f25 * 4.64f;
            float f30 = f25 * 67.45f;
            float f31 = f25 * 13.36f;
            float f32 = f25 * 51.16f;
            path.cubicTo(f24, f27 - f28, f24 - f29, f27 - f30, f24 - f31, f27 - f32);
            float f33 = f25 * 22.07f;
            float f34 = f25 * 34.86f;
            path.cubicTo(f24 - f33, f27 - f34, f24 - f34, f27 - f33, f24 - f32, f27 - f31);
            float f35 = f24 - f28;
            f4 = f11;
            path.cubicTo(f24 - f30, f27 - f29, f35, f27, Math.max(f4, f9 - f26) + f5, f27);
        }
        if (!z) {
            path.lineTo(f5, f10 + f8);
        } else {
            float f36 = f2 / 100.0f;
            float f37 = f36 * 128.19f * f3;
            float f38 = f8 + f10;
            path.lineTo(Math.min(f4, f37) + f5, f38);
            float f39 = f36 * 83.62f * f13;
            float f40 = f36 * 67.45f;
            float f41 = f36 * 4.64f;
            float f42 = f36 * 51.16f;
            float f43 = f36 * 13.36f;
            path.cubicTo(f5 + f39, f38, f5 + f40, f38 - f41, f5 + f42, f38 - f43);
            float f44 = f36 * 34.86f;
            float f45 = f36 * 22.07f;
            path.cubicTo(f5 + f44, f38 - f45, f5 + f45, f38 - f44, f5 + f43, f38 - f42);
            path.cubicTo(f5 + f41, f38 - f40, f5, f38 - f39, f5, Math.max(f12, f10 - f37) + f8);
        }
        float f46 = f2 / 100.0f;
        float f47 = 128.19f * f46 * f3;
        path.lineTo(f5, Math.min(f12, f47) + f8);
        float f48 = 83.62f * f46 * f13;
        float f49 = 4.64f * f46;
        float f50 = 67.45f * f46;
        float f51 = 13.36f * f46;
        float f52 = 51.16f * f46;
        path.cubicTo(f5, f8 + f48, f5 + f49, f8 + f50, f5 + f51, f8 + f52);
        float f53 = 22.07f * f46;
        float f54 = f46 * 34.86f;
        path.cubicTo(f5 + f53, f8 + f54, f5 + f54, f8 + f53, f5 + f52, f8 + f51);
        path.cubicTo(f5 + f50, f8 + f49, f5 + f48, f8, Math.min(f4, f47) + f5, f8);
        path.close();
    }
}
