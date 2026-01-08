package com.oplus.tbl.exoplayer2.effect;

import android.graphics.Matrix;
import androidx.annotation.OptIn;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.kw5;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public final class MatrixUtils {
    private static final float[][] NDC_CUBE = {new float[]{1.0f, 0.0f, 0.0f, 1.0f}, new float[]{-1.0f, 0.0f, 0.0f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, -1.0f, 1.0f}};

    private MatrixUtils() {
    }

    public static ImmutableList<float[]> clipConvexPolygonToNdcRange(ImmutableList<float[]> immutableList) {
        boolean z;
        if (immutableList.size() >= 3) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "A polygon must have at least 3 vertices.");
        ImmutableList.Builder addAll = new ImmutableList.Builder().addAll((Iterable) immutableList);
        float[][] fArr = NDC_CUBE;
        int length = fArr.length;
        int i = 0;
        while (i < length) {
            float[] fArr2 = fArr[i];
            ImmutableList build = addAll.build();
            ImmutableList.Builder builder = new ImmutableList.Builder();
            for (int i2 = 0; i2 < build.size(); i2++) {
                float[] fArr3 = (float[]) build.get(i2);
                float[] fArr4 = (float[]) build.get(((build.size() + i2) - 1) % build.size());
                if (isInsideClippingHalfSpace(fArr3, fArr2)) {
                    if (!isInsideClippingHalfSpace(fArr4, fArr2)) {
                        float[] computeIntersectionPoint = computeIntersectionPoint(fArr2, fArr2, fArr4, fArr3);
                        if (!Arrays.equals(fArr3, computeIntersectionPoint)) {
                            builder.add((ImmutableList.Builder) computeIntersectionPoint);
                        }
                    }
                    builder.add((ImmutableList.Builder) fArr3);
                } else if (isInsideClippingHalfSpace(fArr4, fArr2)) {
                    float[] computeIntersectionPoint2 = computeIntersectionPoint(fArr2, fArr2, fArr4, fArr3);
                    if (!Arrays.equals(fArr4, computeIntersectionPoint2)) {
                        builder.add((ImmutableList.Builder) computeIntersectionPoint2);
                    }
                }
            }
            i++;
            addAll = builder;
        }
        return addAll.build();
    }

    private static float[] computeIntersectionPoint(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        boolean z;
        if (fArr2.length == 4) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "Expecting 4 plane parameters");
        float f = fArr[0];
        float f2 = fArr3[0];
        float f3 = fArr2[0];
        float f4 = fArr[1];
        float f5 = fArr3[1];
        float f6 = fArr2[1];
        float f7 = fArr[2];
        float f8 = fArr3[2];
        float f9 = fArr2[2];
        float f10 = ((f7 - f8) * f9) + ((f4 - f5) * f6) + ((f - f2) * f3);
        float f11 = fArr4[0];
        float f12 = (f11 - f2) * f3;
        float f13 = fArr4[1];
        float a2 = kw5.a(f13, f5, f6, f12);
        float f14 = fArr4[2];
        float f15 = f10 / (((f14 - f8) * f9) + a2);
        return new float[]{kw5.a(f11, f2, f15, f2), kw5.a(f13, f5, f15, f5), kw5.a(f14, f8, f15, f8), 1.0f};
    }

    @OptIn(markerClass = {UnstableApi.class})
    public static Size configureAndGetOutputSize(int i, int i2, List<GlMatrixTransformation> list) {
        boolean z;
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "inputWidth must be positive");
        if (i2 <= 0) {
            z2 = false;
        }
        Assertions.checkArgument(z2, "inputHeight must be positive");
        Size size = new Size(i, i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            size = list.get(i3).configure(size.getWidth(), size.getHeight());
        }
        return size;
    }

    public static float[] getGlMatrixArray(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] matrix4x4Array = getMatrix4x4Array(fArr);
        float[] fArr2 = new float[16];
        android.opengl.Matrix.transposeM(fArr2, 0, matrix4x4Array, 0);
        return fArr2;
    }

    private static float[] getMatrix4x4Array(float[] fArr) {
        int i;
        int i2;
        float[] fArr2 = new float[16];
        fArr2[10] = 1.0f;
        for (int i3 = 0; i3 < 3; i3++) {
            for (int i4 = 0; i4 < 3; i4++) {
                if (i3 == 2) {
                    i = 3;
                } else {
                    i = i3;
                }
                if (i4 == 2) {
                    i2 = 3;
                } else {
                    i2 = i4;
                }
                fArr2[(i * 4) + i2] = fArr[(i3 * 3) + i4];
            }
        }
        return fArr2;
    }

    private static boolean isInsideClippingHalfSpace(float[] fArr, float[] fArr2) {
        boolean z;
        if (fArr2.length == 4) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "Expecting 4 plane parameters");
        if ((fArr2[2] * fArr[2]) + (fArr2[1] * fArr[1]) + (fArr2[0] * fArr[0]) <= fArr2[3]) {
            return true;
        }
        return false;
    }

    public static ImmutableList<float[]> transformPoints(float[] fArr, ImmutableList<float[]> immutableList) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i = 0; i < immutableList.size(); i++) {
            android.opengl.Matrix.multiplyMV(r3, 0, fArr, 0, immutableList.get(i), 0);
            float f = r3[0];
            float f2 = r3[3];
            float[] fArr2 = {f / f2, fArr2[1] / f2, fArr2[2] / f2, 1.0f};
            builder.add((ImmutableList.Builder) fArr2);
        }
        return builder.build();
    }
}
