package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import androidx.core.view.MotionEventCompat;

/* compiled from: ResizeBitmapUtils.java */
/* loaded from: classes9.dex */
public final class bwi {

    /* compiled from: ResizeBitmapUtils.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f2559a;
        public int b;
        public float c;
    }

    public static int a(int i, int i2, float f, a[] aVarArr) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            float f2 = ((float) i4) * f;
            float f3 = f2 + f;
            float min = Math.min(f, ((float) i) - f2);
            int min2 = Math.min((int) Math.floor((double) f3), i - 1);
            int min3 = Math.min((int) Math.ceil((double) f2), min2);
            float f4 = ((float) min3) - f2;
            if (((double) f4) > 0.001d) {
                a aVar = aVarArr[i3];
                aVar.b = i4;
                aVar.f2559a = min3 - 1;
                i3++;
                aVar.c = f4 / min;
            }
            while (min3 < min2) {
                a aVar2 = aVarArr[i3];
                aVar2.b = i4;
                aVar2.f2559a = min3;
                i3++;
                aVar2.c = 1.0f / min;
                min3++;
            }
            float f5 = f3 - ((float) min2);
            if (((double) f5) > 0.001d) {
                a aVar3 = aVarArr[i3];
                aVar3.b = i4;
                aVar3.f2559a = min2;
                i3++;
                aVar3.c = Math.min(Math.min(f5, 1.0f), min) / min;
            }
        }
        return i3;
    }

    public static Bitmap b(int i, int i2, Bitmap bitmap) {
        int i3;
        Bitmap bitmap2 = bitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        StringBuilder a2 = bl2.a("resizeBitmapInterArea:bitmap.width=", width, ", bitmap.height", height, "resizeWidth=");
        a2.append(i);
        a2.append(", resizeHeight=");
        a2.append(i2);
        kg8.d("ResizeUtils", a2.toString());
        if (width <= i || height <= i2) {
            StringBuilder a3 = bl2.a("enlarge image by bitmap.createScaledBitmap. bitmap.width=", width, ", bitmap.height=", height, ", resizeWidth=");
            a3.append(i);
            a3.append(", resizeHeight=");
            a3.append(i2);
            kg8.d("ResizeUtils", a3.toString());
            return Bitmap.createScaledBitmap(bitmap2, i, i2, true);
        } else if (i <= 0) {
            kg8.I("ResizeUtils", "return originBitmap, resizeWidth=" + i);
            return bitmap2;
        } else {
            float f = (float) i;
            float f2 = ((float) width) / f;
            if (((double) (f2 - 1.0f)) < 0.001d) {
                kg8.I("ResizeUtils", "return originBitmap, scale=" + f2);
                return bitmap2;
            } else if (((int) f2) == 1) {
                kg8.d("ResizeUtils", "resizeBitmapInterAreaInternal resizeWidth=" + i + ", resizeHeight=" + i2);
                if (i <= 0 || i2 <= 0) {
                    kg8.n("ResizeUtils", "resizeBitmapInterAreaInternal failed! resizeWidth or resizeHeight is 0");
                    return bitmap2;
                }
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                int[] iArr = new int[width2 * height2];
                int i4 = 0;
                bitmap.getPixels(iArr, 0, width2, 0, 0, width2, height2);
                float f3 = ((float) width2) / f;
                float f4 = ((float) height2) / ((float) i2);
                int i5 = width2 * 2;
                a[] aVarArr = new a[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    aVarArr[i6] = new a();
                }
                int i7 = height2 * 2;
                a[] aVarArr2 = new a[i7];
                for (int i8 = 0; i8 < i7; i8++) {
                    aVarArr2[i8] = new a();
                }
                int a4 = a(width2, i, f3, aVarArr);
                int a5 = a(height2, i2, f4, aVarArr2);
                int[] iArr2 = new int[i2 * i];
                int i9 = aVarArr2[0].b;
                int i10 = i * 3;
                float[] fArr = new float[i10];
                float[] fArr2 = new float[i10];
                while (i4 < a5) {
                    a aVar = aVarArr2[i4];
                    float f5 = aVar.c;
                    int i11 = aVar.b;
                    int i12 = aVar.f2559a;
                    for (int i13 = 0; i13 < i10; i13++) {
                        fArr[i13] = 0.0f;
                    }
                    int i14 = 0;
                    while (i14 < a4) {
                        a aVar2 = aVarArr[i14];
                        int i15 = aVar2.f2559a;
                        int i16 = aVar2.b;
                        float f6 = aVar2.c;
                        int i17 = iArr[(i12 * width2) + i15];
                        int i18 = i16 * 3;
                        int i19 = i18 + 0;
                        fArr[i19] = (((float) ((i17 & 16711680) >> 16)) * f6) + fArr[i19];
                        int i20 = i18 + 1;
                        fArr[i20] = (((float) ((i17 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8)) * f6) + fArr[i20];
                        int i21 = i18 + 2;
                        fArr[i21] = (((float) (i17 & 255)) * f6) + fArr[i21];
                        i14++;
                        a4 = a4;
                        aVarArr = aVarArr;
                        i10 = i10;
                        width2 = width2;
                        i12 = i12;
                    }
                    if (i11 != i9) {
                        for (int i22 = 0; i22 < i; i22++) {
                            int i23 = i22 * 3;
                            int i24 = i23 + 0;
                            int i25 = i23 + 1;
                            int i26 = i23 + 2;
                            float f7 = fArr2[i24];
                            float f8 = fArr2[i25];
                            float f9 = fArr2[i26];
                            fArr2[i24] = fArr[i24] * f5;
                            fArr2[i25] = fArr[i25] * f5;
                            fArr2[i26] = fArr[i26] * f5;
                            iArr2[(i9 * i) + i22] = Color.rgb(Math.round(f7), Math.round(f8), Math.round(f9));
                        }
                        i9 = i11;
                    } else {
                        for (int i27 = 0; i27 < i; i27++) {
                            int i28 = i27 * 3;
                            int i29 = i28 + 0;
                            int i30 = i28 + 1;
                            int i31 = i28 + 2;
                            fArr2[i29] = (fArr[i29] * f5) + fArr2[i29];
                            fArr2[i30] = (fArr[i30] * f5) + fArr2[i30];
                            fArr2[i31] = (fArr[i31] * f5) + fArr2[i31];
                        }
                    }
                    i4++;
                    a5 = a5;
                    a4 = a4;
                    aVarArr2 = aVarArr2;
                    aVarArr = aVarArr;
                    i10 = i10;
                    width2 = width2;
                }
                for (int i32 = 0; i32 < i; i32++) {
                    int i33 = i32 * 3;
                    iArr2[(i9 * i) + i32] = Color.rgb(Math.round(fArr2[i33 + 0]), Math.round(fArr2[i33 + 1]), Math.round(fArr2[i33 + 2]));
                }
                return Bitmap.createBitmap(iArr2, 0, i, i, i2, Bitmap.Config.ARGB_8888);
            } else {
                int width3 = bitmap.getWidth();
                int height3 = bitmap.getHeight();
                int i34 = width3 % 2;
                int i35 = height3 % 2;
                int i36 = (width3 - i34) / 2;
                int i37 = (height3 - i35) / 2;
                StringBuilder a6 = bl2.a("scaleHalfBitmap scaleWidth=", i36, ", scaleHeight=", i37, ", offsetX=");
                a6.append(i34);
                a6.append(", offsetY=");
                a6.append(i35);
                kg8.d("ResizeUtils", a6.toString());
                Matrix matrix = new Matrix();
                int width4 = bitmap.getWidth();
                int height4 = bitmap.getHeight();
                if (!(width4 == i36 && height4 == i37)) {
                    matrix.setScale(((float) i36) / ((float) width4), ((float) i37) / ((float) height4));
                }
                int i38 = width4 - i34;
                if (i38 <= 0 || (i3 = height4 - i35) <= 0) {
                    kg8.n("ResizeUtils", "createScaledBitmap failed! width or height is 0");
                } else {
                    bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, i38, i3, matrix, true);
                }
                Bitmap b = b(i, i2, bitmap2);
                if (bitmap2 != b) {
                    bitmap2.recycle();
                }
                return b;
            }
        }
    }
}
