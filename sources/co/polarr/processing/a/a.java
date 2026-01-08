package co.polarr.processing.a;

import android.graphics.Color;
import java.lang.reflect.Array;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a {
    public static final int SIZE = 3;

    /* renamed from: a  reason: collision with root package name */
    public double[][] f387a;
    public double b = 1.0d;
    public double c = 1.0d;

    public a(int i) {
        this.f387a = (double[][]) Array.newInstance(Double.TYPE, i, i);
    }

    public void a(double[][] dArr) {
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                this.f387a[i][i2] = dArr[i][i2];
            }
        }
    }

    public static int[] a(int i, int i2, int[] iArr, a aVar) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        int i3 = 3;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, 3, 3);
        int i4 = 0;
        while (i4 < i2 - 2) {
            int i5 = 0;
            while (i5 < i - 2) {
                for (int i6 = 0; i6 < i3; i6++) {
                    for (int i7 = 0; i7 < i3; i7++) {
                        int i8 = ((i5 + i6) * 4) + ((i4 + i7) * i * 4);
                        iArr2[i6][i7] = Color.argb(iArr[i8 + 3], iArr[i8], iArr[i8 + 1], iArr[i8 + 2]);
                    }
                }
                int alpha = Color.alpha(iArr2[1][1]);
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < i3; i12++) {
                    int i13 = 0;
                    while (i13 < i3) {
                        i9 = (int) ((((double) Color.red(iArr2[i12][i13])) * aVar.f387a[i12][i13]) + ((double) i9));
                        i10 = (int) ((((double) Color.green(iArr2[i12][i13])) * aVar.f387a[i12][i13]) + ((double) i10));
                        i11 = (int) ((((double) Color.blue(iArr2[i12][i13])) * aVar.f387a[i12][i13]) + ((double) i11));
                        i13++;
                        i4 = i4;
                    }
                }
                double d = aVar.b;
                double d2 = aVar.c;
                int i14 = (int) ((((double) i9) / d) + d2);
                int i15 = 255;
                if (i14 < 0) {
                    i14 = 0;
                } else if (i14 > 255) {
                    i14 = 255;
                }
                int i16 = (int) ((((double) i10) / d) + d2);
                if (i16 < 0) {
                    i16 = 0;
                } else if (i16 > 255) {
                    i16 = 255;
                }
                int i17 = (int) ((((double) i11) / d) + d2);
                if (i17 < 0) {
                    i15 = 0;
                } else if (i17 <= 255) {
                    i15 = i17;
                }
                i5++;
                int i18 = (i5 * 4) + ((i4 + 1) * i * 4);
                copyOf[i18] = i14;
                copyOf[i18 + 1] = i16;
                copyOf[i18 + 2] = i15;
                i3 = 3;
                copyOf[i18 + 3] = alpha;
                i4 = i4;
                iArr2 = iArr2;
            }
            i4++;
        }
        return copyOf;
    }
}
