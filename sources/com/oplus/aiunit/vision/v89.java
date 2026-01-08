package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.PointF;
import com.oplus.anim.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: GradientColorParser.java */
/* loaded from: classes7.dex */
public final class v89 implements nan<r89> {

    /* renamed from: a  reason: collision with root package name */
    public int f11135a;

    public v89(int i) {
        this.f11135a = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.nan
    public final r89 b(JsonReader jsonReader, float f) {
        boolean z;
        int i;
        r89 r89;
        boolean z2;
        int i2;
        int i3;
        int i4;
        float f2;
        ArrayList arrayList = new ArrayList();
        int i5 = 1;
        if (jsonReader.t0() == JsonReader.Token.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.a();
        }
        while (jsonReader.n()) {
            arrayList.add(Float.valueOf((float) jsonReader.Q()));
        }
        int i6 = 4;
        int i7 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f11135a = 2;
        }
        if (z) {
            jsonReader.k();
        }
        if (this.f11135a == -1) {
            this.f11135a = arrayList.size() / 4;
        }
        int i8 = this.f11135a;
        float[] fArr = new float[i8];
        int[] iArr = new int[i8];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i = this.f11135a * i6;
            if (i9 >= i) {
                break;
            }
            int i12 = i9 / 4;
            double floatValue = (double) ((Float) arrayList.get(i9)).floatValue();
            int i13 = i9 % 4;
            if (i13 == 0) {
                if (i12 > 0) {
                    float f3 = (float) floatValue;
                    if (fArr[i12 - 1] >= f3) {
                        fArr[i12] = f3 + 0.01f;
                    }
                }
                fArr[i12] = (float) floatValue;
            } else if (i13 == i5) {
                i10 = (int) (floatValue * 255.0d);
            } else if (i13 == 2) {
                i11 = (int) (floatValue * 255.0d);
            } else if (i13 == 3) {
                iArr[i12] = Color.argb(255, i10, i11, (int) (floatValue * 255.0d));
            }
            i9++;
            i5 = 1;
            i6 = 4;
        }
        r89 r892 = new r89(fArr, iArr);
        if (arrayList.size() <= i) {
            return r892;
        }
        int size = (arrayList.size() - i) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i14 = 0;
        while (i < arrayList.size()) {
            if (i % 2 == 0) {
                fArr2[i14] = ((Float) arrayList.get(i)).floatValue();
            } else {
                fArr3[i14] = ((Float) arrayList.get(i)).floatValue();
                i14++;
            }
            i++;
        }
        float[] fArr4 = r892.f9328a;
        if (fArr4.length == 0) {
            fArr4 = fArr2;
        } else if (size != 0) {
            int length = fArr4.length + size;
            float[] fArr5 = new float[length];
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            for (int i18 = 0; i18 < length; i18++) {
                float f4 = Float.NaN;
                if (i16 < fArr4.length) {
                    f2 = fArr4[i16];
                } else {
                    f2 = Float.NaN;
                }
                if (i17 < size) {
                    f4 = fArr2[i17];
                }
                if (Float.isNaN(f4) || f2 < f4) {
                    fArr5[i18] = f2;
                    i16++;
                } else if (Float.isNaN(f2) || f4 < f2) {
                    fArr5[i18] = f4;
                    i17++;
                } else {
                    fArr5[i18] = f2;
                    i16++;
                    i17++;
                    i15++;
                }
            }
            if (i15 == 0) {
                fArr4 = fArr5;
            } else {
                fArr4 = Arrays.copyOf(fArr5, length - i15);
            }
        }
        int length2 = fArr4.length;
        int[] iArr2 = new int[length2];
        int i19 = 0;
        while (i19 < length2) {
            float f5 = fArr4[i19];
            int binarySearch = Arrays.binarySearch(fArr, f5);
            int binarySearch2 = Arrays.binarySearch(fArr2, f5);
            int[] iArr3 = r892.b;
            if (binarySearch < 0 || binarySearch2 > 0) {
                if (binarySearch2 < 0) {
                    binarySearch2 = -(binarySearch2 + 1);
                }
                float f6 = fArr3[binarySearch2];
                if (iArr3.length < 2 || f5 == fArr[0]) {
                    r89 = r892;
                    z2 = false;
                    i2 = iArr3[0];
                } else {
                    for (int i20 = 1; i20 < i8; i20++) {
                        float f7 = fArr[i20];
                        if (f7 >= f5 || i20 == i8 - 1) {
                            int i21 = i20 - 1;
                            float f8 = fArr[i21];
                            float f9 = (f5 - f8) / (f7 - f8);
                            int i22 = iArr3[i20];
                            int i23 = iArr3[i21];
                            r89 = r892;
                            i2 = Color.argb((int) (f6 * 255.0f), pu8.d(f9, Color.red(i23), Color.red(i22)), pu8.d(f9, Color.green(i23), Color.green(i22)), pu8.d(f9, Color.blue(i23), Color.blue(i22)));
                            z2 = false;
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArr2[i19] = i2;
            } else {
                int i24 = iArr3[binarySearch];
                if (size < i7 || f5 <= fArr2[0]) {
                    i3 = Color.argb((int) (fArr3[0] * 255.0f), Color.red(i24), Color.green(i24), Color.blue(i24));
                } else {
                    for (int i25 = 1; i25 < size; i25++) {
                        float f10 = fArr2[i25];
                        int i26 = (f10 > f5 ? 1 : (f10 == f5 ? 0 : -1));
                        if (i26 >= 0 || i25 == size - 1) {
                            if (i26 <= 0) {
                                i4 = (int) (fArr3[i25] * 255.0f);
                            } else {
                                int i27 = i25 - 1;
                                float f11 = fArr2[i27];
                                float f12 = (f5 - f11) / (f10 - f11);
                                float f13 = fArr3[i27];
                                float f14 = fArr3[i25];
                                PointF pointF = w0d.f11513a;
                                i4 = (int) ((((f14 - f13) * f12) + f13) * 255.0f);
                            }
                            i3 = Color.argb(i4, Color.red(i24), Color.green(i24), Color.blue(i24));
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArr2[i19] = i3;
                r89 = r892;
                z2 = false;
            }
            i19++;
            i7 = 2;
            r892 = r89;
        }
        return new r89(fArr4, iArr2);
    }
}
