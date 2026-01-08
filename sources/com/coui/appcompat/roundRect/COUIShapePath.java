package com.coui.appcompat.roundRect;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;

/* loaded from: classes5.dex */
public class COUIShapePath {
    @NonNull
    public static Path getRoundRectPath(@NonNull Path path, RectF rectF, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        float f2;
        float f3;
        float f4 = f < 0.0f ? 0.0f : f;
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
        float min = ((double) (f4 / Math.min(f11, f12))) > 0.5d ? 1.0f - (Math.min(1.0f, ((f4 / Math.min(f11, f12)) - 0.5f) / 0.4f) * 0.13877845f) : 1.0f;
        if (f4 / Math.min(f11, f12) > 0.6f) {
            f13 = 1.0f + (Math.min(1.0f, ((f4 / Math.min(f11, f12)) - 0.6f) / 0.3f) * 0.042454004f);
        }
        path.moveTo(f5 + f11, f8);
        if (!z2) {
            path.lineTo(f5 + f9, f8);
            f2 = f11;
        } else {
            float f14 = f4 / 100.0f;
            float f15 = f14 * 128.19f * min;
            path.lineTo(Math.max(f11, f9 - f15) + f5, f8);
            float f16 = f5 + f9;
            float f17 = f14 * 83.62f * f13;
            float f18 = f14 * 67.45f;
            float f19 = f14 * 4.64f;
            float f20 = f14 * 51.16f;
            float f21 = f14 * 13.36f;
            f2 = f11;
            path.cubicTo(f16 - f17, f8, f16 - f18, f8 + f19, f16 - f20, f8 + f21);
            float f22 = f14 * 34.86f;
            float f23 = f14 * 22.07f;
            path.cubicTo(f16 - f22, f8 + f23, f16 - f23, f8 + f22, f16 - f21, f8 + f20);
            path.cubicTo(f16 - f19, f8 + f18, f16, f8 + f17, f16, Math.min(f12, f15) + f8);
        }
        if (!z4) {
            path.lineTo(f9 + f5, f8 + f10);
            f3 = f2;
        } else {
            float f24 = f5 + f9;
            float f25 = f4 / 100.0f;
            float f26 = f25 * 128.19f * min;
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
            f3 = f2;
            path.cubicTo(f24 - f30, f27 - f29, f35, f27, Math.max(f3, f9 - f26) + f5, f27);
        }
        if (!z3) {
            path.lineTo(f5, f10 + f8);
        } else {
            float f36 = f4 / 100.0f;
            float f37 = f36 * 128.19f * min;
            float f38 = f8 + f10;
            path.lineTo(Math.min(f3, f37) + f5, f38);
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
        if (!z) {
            path.lineTo(f5, f8);
        } else {
            float f46 = f4 / 100.0f;
            float f47 = 128.19f * f46 * min;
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
            path.cubicTo(f5 + f50, f8 + f49, f5 + f48, f8, Math.min(f3, f47) + f5, f8);
        }
        path.close();
        return path;
    }

    public static Path getSmoothRoundRectPath(Path path, RectF rectF, float f, float f2, boolean z, boolean z2, boolean z3, boolean z4) {
        if (!(path == null || rectF == null)) {
            float[] fArr = new float[8];
            path.reset();
            float f3 = z ? f : 0.0f;
            float f4 = z2 ? f : 0.0f;
            float f5 = z3 ? f : 0.0f;
            if (!z4) {
                f = 0.0f;
            }
            fArr[1] = f3;
            fArr[0] = f3;
            fArr[3] = f4;
            fArr[2] = f4;
            fArr[5] = f5;
            fArr[4] = f5;
            fArr[7] = f;
            fArr[6] = f;
            if (!isWeightValid(f2)) {
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
            } else if (RoundCornerUtil.getSmoothStyleType() == 1) {
                new OplusPathAdapter(path, 1).addSmoothRoundRect(rectF, fArr, Path.Direction.CW);
            } else {
                new OplusPath(path).addSmoothRoundRect(rectF, fArr, Path.Direction.CW, f2);
            }
        }
        return path;
    }

    private static boolean isWeightValid(float f) {
        if (f != 0.0f) {
            return true;
        }
        return false;
    }

    public static Path getSmoothRoundRectPath(@NonNull Path path, RectF rectF, float f, float f2) {
        return getSmoothRoundRectPath(path, rectF, f, f2, true, true, true, true);
    }

    public static Path getRoundRectPath(@NonNull Path path, RectF rectF, float f, float f2) {
        float f3 = f < 0.0f ? 0.0f : f;
        float f4 = f2 < 0.0f ? 0.0f : f2;
        path.reset();
        float f5 = rectF.left;
        float f6 = rectF.right;
        float f7 = rectF.bottom;
        float f8 = rectF.top;
        float f9 = f6 - f5;
        float f10 = f7 - f8;
        float f11 = f9 / 2.0f;
        float f12 = f10 / 2.0f;
        float min = f3 / Math.min(f11, f12);
        float f13 = 1.0f;
        float min2 = ((double) min) > 0.5d ? 1.0f - (Math.min(1.0f, (min - 0.5f) / 0.4f) * 0.13877845f) : 1.0f;
        float min3 = f4 / Math.min(f11, f12);
        float min4 = ((double) min3) > 0.5d ? 1.0f - (Math.min(1.0f, (min3 - 0.5f) / 0.4f) * 0.13877845f) : 1.0f;
        float min5 = min > 0.6f ? (Math.min(1.0f, (min - 0.6f) / 0.3f) * 0.042454004f) + 1.0f : 1.0f;
        if (min3 > 0.6f) {
            f13 = 1.0f + (Math.min(1.0f, (min3 - 0.6f) / 0.3f) * 0.042454004f);
        }
        path.moveTo(f5 + f11, f8);
        float f14 = f3 / 100.0f;
        float f15 = f14 * 128.19f * min2;
        path.lineTo(Math.max(f11, f9 - f15) + f5, f8);
        float f16 = f5 + f9;
        float f17 = f14 * 83.62f * min5;
        float f18 = f14 * 67.45f;
        float f19 = f14 * 4.64f;
        float f20 = f8 + f19;
        float f21 = f14 * 51.16f;
        float f22 = f14 * 13.36f;
        float f23 = f8 + f22;
        path.cubicTo(f16 - f17, f8, f16 - f18, f20, f16 - f21, f23);
        float f24 = f14 * 34.86f;
        float f25 = f14 * 22.07f;
        float f26 = f8 + f25;
        float f27 = f8 + f24;
        float f28 = f8 + f21;
        path.cubicTo(f16 - f24, f26, f16 - f25, f27, f16 - f22, f28);
        float f29 = f8 + f18;
        float f30 = f8 + f17;
        path.cubicTo(f16 - f19, f29, f16, f30, f16, Math.min(f12, f15) + f8);
        float f31 = f4 / 100.0f;
        float f32 = min4 * 128.19f * f31;
        float f33 = f10 - f32;
        path.lineTo(f16, Math.max(f12, f33) + f8);
        float f34 = f10 + f8;
        float f35 = 83.62f * f31 * f13;
        float f36 = f34 - f35;
        float f37 = 4.64f * f31;
        float f38 = 67.45f * f31;
        float f39 = f34 - f38;
        float f40 = 13.36f * f31;
        float f41 = 51.16f * f31;
        float f42 = f34 - f41;
        path.cubicTo(f16, f36, f16 - f37, f39, f16 - f40, f42);
        float f43 = 22.07f * f31;
        float f44 = f31 * 34.86f;
        float f45 = f34 - f44;
        float f46 = f34 - f43;
        float f47 = f34 - f40;
        path.cubicTo(f16 - f43, f45, f16 - f44, f46, f16 - f41, f47);
        float f48 = f34 - f37;
        path.cubicTo(f16 - f38, f48, f16 - f35, f34, Math.max(f11, f9 - f32) + f5, f34);
        path.lineTo(Math.min(f11, f32) + f5, f34);
        path.cubicTo(f5 + f35, f34, f5 + f38, f48, f5 + f41, f47);
        path.cubicTo(f5 + f44, f46, f5 + f43, f45, f5 + f40, f42);
        path.cubicTo(f5 + f37, f39, f5, f36, f5, Math.max(f12, f33) + f8);
        path.lineTo(f5, Math.min(f12, f15) + f8);
        path.cubicTo(f5, f30, f5 + f19, f29, f5 + f22, f28);
        path.cubicTo(f5 + f25, f27, f5 + f24, f26, f5 + f21, f23);
        path.cubicTo(f5 + f18, f20, f5 + f17, f8, Math.min(f11, f15) + f5, f8);
        path.close();
        return path;
    }

    @NonNull
    public static Path getRoundRectPath(@NonNull Path path, RectF rectF, float f) {
        return getRoundRectPath(path, rectF, f, true, true, true, true);
    }
}
