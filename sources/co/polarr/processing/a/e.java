package co.polarr.processing.a;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final float[] f389a = {-1.0f, 0.0f, 1.0f, -2.0f, 0.0f, 2.0f, -1.0f, 0.0f, 1.0f};
    private static final int templateSize = 3;

    public static int[] a(int[] iArr, int i, int i2) {
        int i3 = i * i2;
        int[] iArr2 = new int[i3];
        float[] fArr = new float[i3];
        float[] fArr2 = new float[i3];
        int[] iArr3 = new int[i3];
        for (int i4 = 1; i4 < i - 2; i4++) {
            for (int i5 = 1; i5 < i2 - 2; i5++) {
                int i6 = 0;
                for (int i7 = 0; i7 < 3; i7++) {
                    for (int i8 = 0; i8 < 3; i8++) {
                        i6 = (int) (((float) i6) + (((float) (iArr[(((i5 - 1) + i8) * i) + (i4 - 1) + i7] & 255)) * f389a[(i8 * 3) + i7]));
                    }
                }
                int i9 = (i5 * i) + i4;
                fArr[i9] = (float) i6;
                for (int i10 = 0; i10 < 3; i10++) {
                    for (int i11 = 0; i11 < 3; i11++) {
                        i6 = (int) (((float) i6) + (((float) (iArr[(((i5 - 1) + i11) * i) + (i4 - 1) + i10] & 255)) * f389a[(i10 * 3) + i11]));
                    }
                }
                fArr2[i9] = (float) i6;
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i; i13++) {
            for (int i14 = 0; i14 < i2; i14++) {
                int i15 = (i14 * i) + i13;
                float f = fArr2[i15];
                float f2 = fArr[i15];
                int sqrt = (int) Math.sqrt((double) ((f2 * f2) + (f * f)));
                iArr3[i15] = sqrt;
                if (i12 < sqrt) {
                    i12 = sqrt;
                }
            }
        }
        float f3 = ((float) i12) / 255.0f;
        for (int i16 = 0; i16 < i; i16++) {
            for (int i17 = 0; i17 < i2; i17++) {
                int i18 = (i17 * i) + i16;
                iArr2[i18] = (int) (((float) iArr3[i18]) / f3);
            }
        }
        return iArr3;
    }
}
