package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextExt.kt */
@SourceDebugExtension({"SMAP\nSuperTextExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextExt.kt\ncom/oplus/gallery/business_lib/supertext/SuperTextExtKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,249:1\n13309#2,2:250\n13309#2,2:252\n*S KotlinDebug\n*F\n+ 1 SuperTextExt.kt\ncom/oplus/gallery/business_lib/supertext/SuperTextExtKt\n*L\n110#1:250,2\n133#1:252,2\n*E\n"})
/* loaded from: classes8.dex */
public final class eil {
    @VisibleForTesting
    public static final double[] a(double[] dArr, Pair<Float, Float> pair, float f, Pair<Float, Float> pair2) {
        Intrinsics.checkNotNullParameter(pair, "basicPoint");
        Intrinsics.checkNotNullParameter(pair2, "newOriginPoint");
        if (dArr == null) {
            return null;
        }
        if (dArr.length != 8) {
            kg8.K("SuperTextExt", "rotateRect, size is wrong,return default array", null);
            return new double[8];
        }
        int i = 0;
        float[] fArr = {(float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dArr[3], (float) dArr[4], (float) dArr[5], (float) dArr[6], (float) dArr[7]};
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.postRotate(f, pair.getFirst().floatValue(), pair.getSecond().floatValue());
        matrix.postTranslate(pair2.getFirst().floatValue(), pair2.getSecond().floatValue());
        matrix.mapPoints(fArr);
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        double[] dArr2 = new double[8];
        int i2 = 0;
        while (i < 8) {
            dArr2[i2] = (double) fArr[i];
            i++;
            i2++;
        }
        return dArr2;
    }

    public static final void b(o90 o90, float f, float f2) {
        OCRItem[] oCRItemArr;
        Unit unit;
        Intrinsics.checkNotNullParameter(o90, "<this>");
        n90 n90 = o90.b;
        if (!(n90 == null || (oCRItemArr = n90.b) == null)) {
            for (OCRItem oCRItem : oCRItemArr) {
                if (oCRItem != null) {
                    oCRItem.rect = c(oCRItem.rect, f, f2);
                    double[][] dArr = oCRItem.charBoxesRect;
                    Intrinsics.checkNotNullExpressionValue(dArr, "charBoxesRect");
                    double[][] dArr2 = new double[dArr.length];
                    int length = dArr.length;
                    for (int i = 0; i < length; i++) {
                        dArr2[i] = c(dArr[i], f, f2);
                    }
                    oCRItem.charBoxesRect = dArr2;
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o("SuperTextExt", "ocrItem is null", null);
                }
            }
        }
    }

    @VisibleForTesting
    public static final double[] c(double[] dArr, float f, float f2) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length != 8) {
            kg8.K("SuperTextExt", "scaleRect, size is wrong,return default array", null);
            return new double[8];
        }
        int i = 0;
        float[] fArr = {(float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dArr[3], (float) dArr[4], (float) dArr[5], (float) dArr[6], (float) dArr[7]};
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.postScale(f, f2);
        matrix.mapPoints(fArr);
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        double[] dArr2 = new double[8];
        int i2 = 0;
        while (i < 8) {
            dArr2[i2] = (double) fArr[i];
            i++;
            i2++;
        }
        return dArr2;
    }
}
