package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: GradientColorParser.java */
/* loaded from: classes.dex */
public final class w89 implements oan<s89> {

    /* renamed from: a  reason: collision with root package name */
    public int f11600a;

    public w89(int i) {
        this.f11600a = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.oan
    public final s89 a(JsonReader jsonReader, float f) {
        boolean z;
        int i;
        double d;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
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
        if (z) {
            jsonReader.k();
        }
        if (this.f11600a == -1) {
            this.f11600a = arrayList.size() / 4;
        }
        int i3 = this.f11600a;
        float[] fArr = new float[i3];
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = this.f11600a * 4;
            if (i4 >= i) {
                break;
            }
            int i7 = i4 / 4;
            double floatValue = (double) ((Float) arrayList.get(i4)).floatValue();
            int i8 = i4 % 4;
            if (i8 == 0) {
                fArr[i7] = (float) floatValue;
            } else if (i8 == 1) {
                i5 = (int) (floatValue * 255.0d);
            } else if (i8 == 2) {
                i6 = (int) (floatValue * 255.0d);
            } else if (i8 == 3) {
                iArr[i7] = Color.argb(255, i5, i6, (int) (floatValue * 255.0d));
            }
            i4++;
        }
        s89 s89 = new s89(fArr, iArr);
        if (arrayList.size() > i) {
            int size = (arrayList.size() - i) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i9 = 0;
            while (i < arrayList.size()) {
                if (i % 2 == 0) {
                    dArr[i9] = (double) ((Float) arrayList.get(i)).floatValue();
                } else {
                    dArr2[i9] = (double) ((Float) arrayList.get(i)).floatValue();
                    i9++;
                }
                i++;
            }
            while (true) {
                int[] iArr2 = s89.b;
                if (i2 >= iArr2.length) {
                    break;
                }
                int i10 = iArr2[i2];
                double d2 = (double) s89.f9796a[i2];
                int i11 = 1;
                while (true) {
                    if (i11 >= size) {
                        d = dArr2[size - 1] * 255.0d;
                        break;
                    }
                    int i12 = i11 - 1;
                    double d3 = dArr[i12];
                    double d4 = dArr[i11];
                    if (d4 >= d2) {
                        PointF pointF = x0d.f11925a;
                        double max = Math.max(0.0d, Math.min(1.0d, (d2 - d3) / (d4 - d3)));
                        double d5 = dArr2[i12];
                        d = (((dArr2[i11] - d5) * max) + d5) * 255.0d;
                        break;
                    }
                    i11++;
                }
                iArr2[i2] = Color.argb((int) d, Color.red(i10), Color.green(i10), Color.blue(i10));
                i2++;
            }
        }
        return s89;
    }
}
