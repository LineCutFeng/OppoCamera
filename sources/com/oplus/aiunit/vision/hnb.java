package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import java.math.RoundingMode;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LightweightOcrItem.kt */
/* loaded from: classes8.dex */
public final class hnb {
    @SerializedName("angle")

    /* renamed from: a  reason: collision with root package name */
    private int f5145a;
    @SerializedName("text")
    private String b;
    @SerializedName("rect")
    private double[] c;
    @SerializedName("char_boxes_rect")
    private double[][] d;

    public hnb(OCRItem oCRItem) {
        Intrinsics.checkNotNullParameter(oCRItem, "ocrItem");
        this.b = "";
        this.f5145a = oCRItem.angle;
        String str = oCRItem.text;
        Intrinsics.checkNotNullExpressionValue(str, "text");
        this.b = str;
        this.c = a(oCRItem.rect);
        double[][] dArr = oCRItem.charBoxesRect;
        Intrinsics.checkNotNullExpressionValue(dArr, "charBoxesRect");
        double[][] dArr2 = new double[dArr.length];
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            dArr2[i] = a(dArr[i]);
        }
        this.d = dArr2;
    }

    @VisibleForTesting
    public static double[] a(double[] dArr) {
        if (dArr == null) {
            kg8.e("LightweightOcrItem", "compressRect, rect is null ,return null", null);
            return null;
        } else if (dArr.length != 8) {
            kg8.K("LightweightOcrItem", "compressRect, size is wrong,return default array", null);
            return new double[5];
        } else {
            double[] dArr2 = new double[5];
            double d = dArr[0];
            double d2 = (double) 2;
            double d3 = (dArr[4] + d) / d2;
            double d4 = (dArr[1] + dArr[5]) / d2;
            double sqrt = Math.sqrt(Math.pow(dArr[1] - dArr[3], 2.0d) + Math.pow(d - dArr[2], 2.0d));
            double sqrt2 = Math.sqrt(Math.pow(dArr[1] - dArr[7], 2.0d) + Math.pow(dArr[0] - dArr[6], 2.0d));
            double d5 = 0.01d;
            if (Double.compare(sqrt, 0.0d) == 0) {
                kg8.e("LightweightOcrItem", "compressRect，width is zero , fix to MIN_PRECISION", null);
                sqrt = 0.01d;
            }
            if (Double.compare(sqrt2, 0.0d) == 0) {
                kg8.e("LightweightOcrItem", "compressRect，height is zero , fix to MIN_PRECISION", null);
                sqrt2 = 0.01d;
            }
            dArr2[0] = tgc.y(d3, 2, RoundingMode.HALF_EVEN);
            dArr2[1] = tgc.y(d4, 2, RoundingMode.HALF_EVEN);
            dArr2[2] = tgc.y(sqrt, 2, RoundingMode.HALF_EVEN);
            dArr2[3] = tgc.y(sqrt2, 2, RoundingMode.HALF_EVEN);
            Intrinsics.checkNotNullParameter(dArr, "rect");
            Pair pair = new Pair(Double.valueOf(dArr[0]), Double.valueOf(dArr[1]));
            Pair pair2 = new Pair(Double.valueOf(dArr[2]), Double.valueOf(dArr[3]));
            double sqrt3 = Math.sqrt(Math.pow(((Number) pair.getSecond()).doubleValue() - ((Number) pair2.getSecond()).doubleValue(), 2.0d) + Math.pow(((Number) pair.getFirst()).doubleValue() - ((Number) pair2.getFirst()).doubleValue(), 2.0d));
            if (Double.compare(sqrt3, 0.0d) == 0) {
                kg8.K("LightweightOcrItem", "calculateAngle, width is zero, fix to MIN_PRECISION", null);
            } else {
                d5 = sqrt3;
            }
            double acos = (Math.acos((((Number) pair2.getFirst()).doubleValue() - ((Number) pair.getFirst()).doubleValue()) / d5) * ((double) 180)) / 3.141592653589793d;
            if (((Number) pair.getSecond()).doubleValue() > ((Number) pair2.getSecond()).doubleValue()) {
                acos = ((double) 360) - acos;
            }
            dArr2[4] = tgc.y(acos, 2, RoundingMode.HALF_EVEN);
            return dArr2;
        }
    }

    @VisibleForTesting
    public static double[] b(double[] dArr) {
        if (dArr == null) {
            kg8.K("LightweightOcrItem", "decompressRect, compressedRect is null, return default array", null);
            return new double[8];
        } else if (dArr.length != 5) {
            kg8.K("LightweightOcrItem", "decompressRect, pointArray.size is not correct, return default array", null);
            return new double[8];
        } else {
            double d = dArr[4];
            double d2 = dArr[0];
            double d3 = dArr[1];
            double d4 = dArr[2];
            double d5 = dArr[3];
            double d6 = (double) 0.0f;
            if (Double.compare(d4, d6) == 0 || Double.compare(d5, d6) == 0) {
                kg8.K("LightweightOcrItem", "decompressRect, width or height is zero, return default array", null);
                return new double[8];
            }
            double atan = Math.atan(d5 / d4);
            double d7 = (d / ((double) 180)) * 3.141592653589793d;
            double d8 = (double) 2;
            double sqrt = Math.sqrt(Math.pow(d5, d8) + Math.pow(d4, d8));
            double d9 = d7 + atan;
            double cos = (Math.cos(d9) * sqrt) / d8;
            double sin = (Math.sin(d9) * sqrt) / d8;
            Pair pair = new Pair(Double.valueOf(d2 - cos), Double.valueOf(d3 - sin));
            Pair pair2 = new Pair(Double.valueOf(d2 + cos), Double.valueOf(d3 + sin));
            double d10 = d7 - atan;
            double cos2 = (Math.cos(d10) * sqrt) / d8;
            double sin2 = (Math.sin(d10) * sqrt) / d8;
            Pair pair3 = new Pair(Double.valueOf(d2 + cos2), Double.valueOf(d3 + sin2));
            Pair pair4 = new Pair(Double.valueOf(d2 - cos2), Double.valueOf(d3 - sin2));
            return new double[]{((Number) pair.getFirst()).doubleValue(), ((Number) pair.getSecond()).doubleValue(), ((Number) pair3.getFirst()).doubleValue(), ((Number) pair3.getSecond()).doubleValue(), ((Number) pair2.getFirst()).doubleValue(), ((Number) pair2.getSecond()).doubleValue(), ((Number) pair4.getFirst()).doubleValue(), ((Number) pair4.getSecond()).doubleValue()};
        }
    }

    public final OCRItem c() {
        double[][] dArr;
        OCRItem oCRItem = new OCRItem();
        oCRItem.angle = this.f5145a;
        oCRItem.text = this.b;
        oCRItem.rect = b(this.c);
        double[][] dArr2 = this.d;
        if (dArr2 != null) {
            dArr = new double[dArr2.length];
            int length = dArr2.length;
            for (int i = 0; i < length; i++) {
                dArr[i] = b(dArr2[i]);
            }
        } else {
            dArr = null;
        }
        oCRItem.charBoxesRect = dArr;
        return oCRItem;
    }
}
