package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes5.dex */
public final class QuantizerWsmeans {
    private static final int MAX_ITERATIONS = 10;
    private static final double MIN_MOVEMENT_DISTANCE = 3.0d;

    /* loaded from: classes5.dex */
    public static final class Distance implements Comparable<Distance> {
        int index = -1;
        double distance = -1.0d;

        public int compareTo(Distance distance) {
            return Double.valueOf(this.distance).compareTo(Double.valueOf(distance.distance));
        }
    }

    private QuantizerWsmeans() {
    }

    public static Map<Integer, Integer> quantize(int[] iArr, int[] iArr2, int i) {
        int[] iArr3;
        int i2;
        Random random = new Random(272008);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double[][] dArr = new double[iArr.length];
        int[] iArr4 = new int[iArr.length];
        PointProviderLab pointProviderLab = new PointProviderLab();
        int i3 = 0;
        for (int i4 : iArr) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i4));
            if (num == null) {
                dArr[i3] = pointProviderLab.fromInt(i4);
                iArr4[i3] = i4;
                i3++;
                linkedHashMap.put(Integer.valueOf(i4), 1);
            } else {
                linkedHashMap.put(Integer.valueOf(i4), Integer.valueOf(num.intValue() + 1));
            }
        }
        int[] iArr5 = new int[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            iArr5[i5] = ((Integer) linkedHashMap.get(Integer.valueOf(iArr4[i5]))).intValue();
        }
        int min = Math.min(i, i3);
        if (iArr2.length != 0) {
            min = Math.min(min, iArr2.length);
        }
        double[][] dArr2 = new double[min];
        int i6 = 0;
        for (int i7 = 0; i7 < iArr2.length; i7++) {
            dArr2[i7] = pointProviderLab.fromInt(iArr2[i7]);
            i6++;
        }
        int i8 = min - i6;
        if (i8 > 0) {
            for (int i9 = 0; i9 < i8; i9++) {
            }
        }
        int[] iArr6 = new int[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            iArr6[i10] = random.nextInt(min);
        }
        int[][] iArr7 = new int[min];
        for (int i11 = 0; i11 < min; i11++) {
            iArr7[i11] = new int[min];
        }
        Distance[][] distanceArr = new Distance[min];
        for (int i12 = 0; i12 < min; i12++) {
            distanceArr[i12] = new Distance[min];
            for (int i13 = 0; i13 < min; i13++) {
                distanceArr[i12][i13] = new Distance();
            }
        }
        int[] iArr8 = new int[min];
        int i14 = 0;
        while (true) {
            if (i14 >= 10) {
                iArr3 = iArr8;
                i2 = 0;
                break;
            }
            int i15 = 0;
            while (i15 < min) {
                int i16 = i15 + 1;
                int i17 = i16;
                while (i17 < min) {
                    double distance = pointProviderLab.distance(dArr2[i15], dArr2[i17]);
                    Distance distance2 = distanceArr[i17][i15];
                    distance2.distance = distance;
                    distance2.index = i15;
                    Distance distance3 = distanceArr[i15][i17];
                    distance3.distance = distance;
                    distance3.index = i17;
                    i17++;
                    iArr8 = iArr8;
                }
                Arrays.sort(distanceArr[i15]);
                for (int i18 = 0; i18 < min; i18++) {
                    iArr7[i15][i18] = distanceArr[i15][i18].index;
                }
                iArr8 = iArr8;
                i15 = i16;
            }
            int i19 = 0;
            int i20 = 0;
            while (i19 < i3) {
                double[] dArr3 = dArr[i19];
                int i21 = iArr6[i19];
                double distance4 = pointProviderLab.distance(dArr3, dArr2[i21]);
                double d = distance4;
                int i22 = -1;
                int i23 = 0;
                while (i23 < min) {
                    if (distanceArr[i21][i23].distance < 4.0d * distance4) {
                        double distance5 = pointProviderLab.distance(dArr3, dArr2[i23]);
                        if (distance5 < d) {
                            i22 = i23;
                            d = distance5;
                        }
                    }
                    i23++;
                    i3 = i3;
                    distanceArr = distanceArr;
                }
                if (i22 != -1 && Math.abs(Math.sqrt(d) - Math.sqrt(distance4)) > 3.0d) {
                    i20++;
                    iArr6[i19] = i22;
                }
                i19++;
                iArr7 = iArr7;
                iArr5 = iArr5;
                i3 = i3;
                distanceArr = distanceArr;
            }
            int i24 = i3;
            if (i20 == 0 && i14 != 0) {
                i2 = 0;
                iArr3 = iArr8;
                break;
            }
            double[] dArr4 = new double[min];
            double[] dArr5 = new double[min];
            double[] dArr6 = new double[min];
            char c = 0;
            Arrays.fill(iArr8, 0);
            int i25 = 0;
            while (i25 < i24) {
                int i26 = iArr6[i25];
                double[] dArr7 = dArr[i25];
                int i27 = iArr5[i25];
                iArr8[i26] = iArr8[i26] + i27;
                double d2 = (double) i27;
                dArr4[i26] = (dArr7[c] * d2) + dArr4[i26];
                dArr5[i26] = (dArr7[1] * d2) + dArr5[i26];
                dArr6[i26] = (dArr7[2] * d2) + dArr6[i26];
                i25++;
                i14 = i14;
                i24 = i24;
                c = 0;
            }
            for (int i28 = 0; i28 < min; i28++) {
                int i29 = iArr8[i28];
                if (i29 == 0) {
                    dArr2[i28] = new double[]{0.0d, 0.0d, 0.0d};
                } else {
                    double d3 = (double) i29;
                    double d4 = dArr4[i28] / d3;
                    double d5 = dArr5[i28] / d3;
                    double d6 = dArr6[i28] / d3;
                    double[] dArr8 = dArr2[i28];
                    dArr8[0] = d4;
                    dArr8[1] = d5;
                    dArr8[2] = d6;
                }
            }
            iArr7 = iArr7;
            i14++;
            iArr8 = iArr8;
            i3 = i24;
            iArr5 = iArr5;
            distanceArr = distanceArr;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i30 = i2; i30 < min; i30++) {
            int i31 = iArr3[i30];
            if (i31 != 0) {
                int i32 = pointProviderLab.toInt(dArr2[i30]);
                if (!linkedHashMap2.containsKey(Integer.valueOf(i32))) {
                    linkedHashMap2.put(Integer.valueOf(i32), Integer.valueOf(i31));
                }
            }
        }
        return linkedHashMap2;
    }
}
