package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: TextLayoutUtils.java */
/* loaded from: classes5.dex */
public final class lwl {

    /* compiled from: TextLayoutUtils.java */
    /* loaded from: classes5.dex */
    public class a extends HashMap<Integer, Integer> {
        final /* synthetic */ int[] val$box1;

        public a(int[] iArr) {
            this.val$box1 = iArr;
            put(0, Integer.valueOf(iArr[0]));
            put(2, Integer.valueOf(iArr[2]));
            put(4, Integer.valueOf(iArr[4]));
            put(6, Integer.valueOf(iArr[6]));
        }
    }

    public static double a(double[] dArr, double[] dArr2) {
        double d;
        double d2 = dArr[0];
        double d3 = dArr2[0];
        if (d2 == d3) {
            return 90.0d;
        }
        if (d2 < d3) {
            d = (dArr2[1] - dArr[1]) / (d3 - d2);
        } else {
            d = (dArr[1] - dArr2[1]) / (d2 - d3);
        }
        double atan = Math.atan(d);
        if (atan < 0.0d) {
            return Math.toDegrees(Math.abs(atan));
        }
        return -Math.toDegrees(atan);
    }

    public static double b(double[] dArr, double[] dArr2) {
        boolean z;
        boolean z2;
        if (dArr.length != 2) {
            z = true;
        } else {
            z = false;
        }
        if (dArr2.length != 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return -1.0d;
        }
        return Math.sqrt(Math.pow(dArr[1] - dArr2[1], 2.0d) + Math.pow(dArr[0] - dArr2[0], 2.0d));
    }

    public static int[] c(int[] iArr) {
        if (iArr == null || iArr.length != 8) {
            return null;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        int[] iArr2 = {i, i2, i, i2};
        for (int i3 = 2; i3 < 8; i3 += 2) {
            int i4 = iArr2[0];
            int i5 = iArr[i3];
            if (i4 > i5) {
                iArr2[0] = i5;
            }
            int i6 = iArr2[2];
            int i7 = iArr[i3];
            if (i6 < i7) {
                iArr2[2] = i7;
            }
            int i8 = iArr2[1];
            int i9 = i3 + 1;
            int i10 = iArr[i9];
            if (i8 > i10) {
                iArr2[1] = i10;
            }
            int i11 = iArr2[3];
            int i12 = iArr[i9];
            if (i11 < i12) {
                iArr2[3] = i12;
            }
        }
        return iArr2;
    }

    public static double d(int[] iArr) {
        return Math.min(Math.sqrt(Math.pow((double) (iArr[1] - iArr[3]), 2.0d) + Math.pow((double) (iArr[0] - iArr[2]), 2.0d)), Math.sqrt(Math.pow((double) (iArr[1] - iArr[7]), 2.0d) + Math.pow((double) (iArr[0] - iArr[6]), 2.0d)));
    }

    public static int[][] e(int[] iArr, int[] iArr2) {
        int[] iArr3 = {iArr2[0], iArr2[2], iArr2[4], iArr2[6]};
        Arrays.sort(iArr3);
        Arrays.sort(new int[]{iArr2[1], iArr2[3], iArr2[5], iArr2[7]});
        ArrayList arrayList = new ArrayList(new a(iArr).entrySet());
        arrayList.sort(Map.Entry.comparingByValue());
        int intValue = ((Integer) ((Map.Entry) arrayList.get(3)).getKey()).intValue();
        int intValue2 = ((Integer) ((Map.Entry) arrayList.get(2)).getKey()).intValue();
        int[] iArr4 = new int[8];
        int i = intValue + 1;
        int i2 = intValue2 + 1;
        if (iArr[i] > iArr[i2]) {
            iArr4[0] = iArr[intValue2];
            int i3 = iArr[i2];
            iArr4[3] = i3;
            iArr4[1] = i3;
            iArr4[6] = iArr[intValue];
            int i4 = iArr[i];
            iArr4[5] = i4;
            iArr4[7] = i4;
        } else {
            iArr4[0] = iArr[intValue];
            int i5 = iArr[i];
            iArr4[3] = i5;
            iArr4[1] = i5;
            iArr4[6] = iArr[intValue2];
            int i6 = iArr[i2];
            iArr4[5] = i6;
            iArr4[7] = i6;
        }
        int i7 = iArr3[1];
        iArr4[4] = i7;
        iArr4[2] = i7;
        iArr[intValue2] = i7;
        iArr[intValue] = i7;
        return new int[][]{iArr, iArr4};
    }

    public static int[] f(int[] iArr, int[] iArr2) {
        int[] iArr3 = {iArr[1], iArr[3], iArr[5], iArr[7]};
        int[] iArr4 = {iArr2[1], iArr2[3], iArr2[5], iArr2[7]};
        Arrays.sort(iArr3);
        Arrays.sort(iArr4);
        int i = iArr3[0];
        int i2 = iArr3[3];
        int i3 = iArr4[0];
        int i4 = iArr4[3];
        int[] iArr5 = {iArr[0], iArr[2], iArr[4], iArr[6]};
        int[] iArr6 = {iArr2[0], iArr2[2], iArr2[4], iArr2[6]};
        Arrays.sort(iArr5);
        Arrays.sort(iArr6);
        int i5 = iArr5[0];
        int i6 = iArr5[3];
        int i7 = iArr6[0];
        int i8 = iArr6[3];
        int min = Math.min(i5, i7);
        int max = Math.max(i6, i8);
        int min2 = Math.min(i, i3);
        int max2 = Math.max(i2, i4);
        return new int[]{min, min2, max, min2, max, max2, min, max2};
    }

    public static int[] g(ArrayList arrayList, HashSet hashSet) {
        int[] iArr = new int[8];
        int size = hashSet.size() * 4;
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        Iterator it = hashSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            int[] iArr4 = (int[]) arrayList.get(((Integer) it.next()).intValue());
            for (int i2 = 0; i2 < iArr4.length; i2++) {
                if (i2 % 2 == 0) {
                    iArr2[(i2 / 2) + (i * 4)] = iArr4[i2];
                } else {
                    iArr3[(i2 / 2) + (i * 4)] = iArr4[i2];
                }
            }
            i++;
        }
        Arrays.sort(iArr2);
        Arrays.sort(iArr3);
        int i3 = iArr2[0];
        iArr[6] = i3;
        iArr[0] = i3;
        int i4 = size - 1;
        int i5 = iArr2[i4];
        iArr[4] = i5;
        iArr[2] = i5;
        int i6 = iArr3[0];
        iArr[3] = i6;
        iArr[1] = i6;
        int i7 = iArr3[i4];
        iArr[7] = i7;
        iArr[5] = i7;
        return iArr;
    }

    public static boolean h(int[] iArr, int[] iArr2) {
        int[] iArr3 = {iArr[0], iArr[2], iArr[4], iArr[6]};
        int[] iArr4 = {iArr2[0], iArr2[2], iArr2[4], iArr2[6]};
        Arrays.sort(iArr3);
        Arrays.sort(iArr4);
        int i = iArr3[0];
        int i2 = iArr3[3];
        if (((double) (Math.max(i, iArr4[0]) - Math.min(i2, iArr4[3]))) <= Math.max(d(iArr), d(iArr2))) {
            return true;
        }
        return false;
    }

    public static boolean i(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int[] c = c(iArr);
        int[] c2 = c(iArr2);
        if (c == null || c2 == null) {
            return false;
        }
        int i = c[0];
        int i2 = c[2];
        int i3 = c[1];
        int i4 = c[3];
        int i5 = c2[0];
        int i6 = c2[2];
        int i7 = c2[1];
        int i8 = c2[3];
        double d = d(iArr);
        double d2 = d(iArr2);
        if (Math.min(d, d2) >= (Math.max(d, d2) + 1.0E-7d) * 0.65d) {
            z = true;
        } else {
            z = false;
        }
        int min = Math.min(i4, i8);
        if (i4 <= i8) {
            i3 = i7;
        }
        double max = (double) Math.max(i3 - min, 0);
        if (max < Math.min(d, d2) * 0.5d) {
            z2 = true;
        } else {
            z2 = false;
        }
        double d3 = (d + d2) * 0.5d;
        if (((double) Math.abs(i - i5)) < d3 || ((double) Math.abs(i2 - i6)) < d3) {
            z3 = true;
        } else {
            z3 = false;
        }
        double min2 = (double) (Math.min(i2, i6) - Math.max(i, i5));
        if (min2 > (((double) (i2 - i)) + 1.0E-7d) * 0.5d || min2 > (((double) (i6 - i5)) + 1.0E-7d) * 0.5d) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (max >= d3 * 0.3d || !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if ((!z || !z2 || !z3) && !z5) {
            return false;
        }
        return true;
    }

    public static boolean j(int[] iArr, int[] iArr2) {
        int[] iArr3 = {iArr[1], iArr[3], iArr[5], iArr[7]};
        int[] iArr4 = {iArr2[1], iArr2[3], iArr2[5], iArr2[7]};
        Arrays.sort(iArr3);
        Arrays.sort(iArr4);
        int i = iArr3[0];
        int i2 = iArr3[3];
        int i3 = iArr4[0];
        int i4 = iArr4[3];
        double min = (double) (Math.min(i2, i4) - Math.max(i, i3));
        if (min / (((double) (i2 - i)) + 1.0E-7d) <= 0.6d || min / (((double) (i4 - i3)) + 1.0E-7d) <= 0.6d) {
            return false;
        }
        return true;
    }

    public static double[] k(double d, double d2, double d3) {
        double radians = Math.toRadians(d3);
        double d4 = d - 0.0d;
        double d5 = d2 - 0.0d;
        return new double[]{((Math.cos(radians) * d4) - (Math.sin(radians) * d5)) + 0.0d, (Math.cos(radians) * d5) + (Math.sin(radians) * d4) + 0.0d};
    }
}
