package com.oplus.aiunit.vision;

import java.util.Arrays;

/* compiled from: GradientColor.java */
/* loaded from: classes7.dex */
public final class r89 {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f9328a;
    public final int[] b;

    public r89(float[] fArr, int[] iArr) {
        this.f9328a = fArr;
        this.b = iArr;
    }

    public final r89 a(float[] fArr) {
        int i;
        int[] iArr = new int[fArr.length];
        for (int i2 = 0; i2 < fArr.length; i2++) {
            float f = fArr[i2];
            float[] fArr2 = this.f9328a;
            int binarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (binarySearch >= 0) {
                i = iArr2[binarySearch];
            } else {
                int i3 = -(binarySearch + 1);
                if (i3 == 0) {
                    i = iArr2[0];
                } else if (i3 == iArr2.length - 1) {
                    i = iArr2[iArr2.length - 1];
                } else {
                    int i4 = i3 - 1;
                    float f2 = fArr2[i4];
                    i = pu8.d((f - f2) / (fArr2[i3] - f2), iArr2[i4], iArr2[i3]);
                }
            }
            iArr[i2] = i;
        }
        return new r89(fArr, iArr);
    }
}
