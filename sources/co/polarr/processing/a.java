package co.polarr.processing;

import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.nl;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static int f386a = 5;
    private static int b = 2;
    private static float c = 0.6f;
    private static float d = 0.8f;
    private static float e = 0.3f;
    private static float f = 0.7f;
    private static float g = 0.8f;
    private static float h = 0.6f;

    public static Map<String, Object> a(int[] iArr, int i, int i2) {
        float f2;
        float f3;
        int i3;
        float[] fArr = new float[21];
        float[] fArr2 = new float[21];
        float[] fArr3 = new float[21];
        float[] fArr4 = new float[21];
        int i4 = f386a;
        float f4 = 1.0f / ((float) (((i2 * i) / i4) / i4));
        int i5 = b;
        while (true) {
            int i6 = b;
            if (i5 >= i2 - i6) {
                break;
            }
            while (i6 < i - b) {
                int a2 = nl.a(i6, 4, i5 * 4 * i, 1);
                float f5 = ((float) iArr[a2]) / 255.0f;
                float f6 = ((float) iArr[a2 + 1]) / 255.0f;
                float f7 = ((float) iArr[a2 + 2]) / 255.0f;
                float min = Math.min(f5, Math.min(f6, f7));
                float max = Math.max(f5, Math.max(f6, f7));
                float f8 = max - min;
                float f9 = max + min;
                float f10 = f9 / 2.0f;
                float min2 = f8 / (Math.min(f9, (2.0f - max) - min) + 1.0E-6f);
                if (((double) Math.abs(f8)) <= 1.0E-6d) {
                    f2 = 0.0f;
                } else if (f5 == max) {
                    float f11 = ((f6 - f7) / f8) / 6.0f;
                    if (f6 < f7) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f2 = f11 + ((float) i3);
                } else {
                    if (f6 == max) {
                        f3 = ((f7 - f5) / f8) + 2.0f;
                    } else {
                        f3 = ((f5 - f6) / f8) + 4.0f;
                    }
                    f2 = f3 / 6.0f;
                }
                int floor = (int) Math.floor((double) (f10 * 20.0f));
                fArr[floor] = fArr[floor] + f4;
                int floor2 = (int) Math.floor((double) (min2 * 20.0f));
                fArr3[floor2] = fArr3[floor2] + f4;
                int floor3 = (int) Math.floor((double) (f2 * 20.0f));
                fArr2[floor3] = fArr2[floor3] + f4;
                i6 += f386a;
            }
            i5 += f386a;
        }
        float f12 = 20.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        int i7 = 0;
        float f18 = 0.0f;
        while (i7 <= 20) {
            float min3 = Math.min(1.0f, (((float) i7) + 0.5f) / f12);
            f17 += fArr[i7] * min3;
            float f19 = min3 - 1.0f;
            float exp = (float) Math.exp((double) (f19 * -4.0f * f19));
            float f20 = fArr[i7];
            f15 = hx2.a(exp, f20, min3, f15);
            f16 += exp * f20;
            float exp2 = (float) Math.exp((double) (-4.0f * min3 * min3));
            float f21 = fArr[i7];
            f13 = hx2.a(exp2, f21, min3, f13);
            f14 += exp2 * f21;
            f18 += min3 * fArr3[i7];
            fArr4[i7] = fArr2[i7];
            i7++;
            f12 = 20.0f;
        }
        float f22 = (float) (((double) f13) / (((double) f14) + 1.0E-5d));
        float f23 = (float) (((double) f15) / (((double) f16) + 1.0E-5d));
        float a3 = b.a(f17, c);
        float a4 = b.a(f23, d);
        float a5 = b.a(f22, e);
        float a6 = b.a(f18, f);
        float min4 = Math.min(0.3f, a4);
        float min5 = Math.min((0.4f * a3) + (0.9f * a4), 1.0f);
        float f24 = 0.0f;
        float max2 = Math.max(0.0f, min5);
        if (((double) (a3 + a4)) >= 0.1d) {
            f24 = -0.35f * a3;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("exposure", Float.valueOf(a3));
        hashMap.put("highlights", Float.valueOf(a4));
        hashMap.put("shadows", Float.valueOf(a5));
        hashMap.put("vibrance", Float.valueOf(a6));
        hashMap.put("clarity", Float.valueOf(min4));
        hashMap.put("dehaze", Float.valueOf(max2));
        hashMap.put("gamma", Float.valueOf(f24));
        hashMap.put("exposure_mean", Float.valueOf(f17));
        hashMap.put("highlights_mean", Float.valueOf(f23));
        hashMap.put("shadows_mean", Float.valueOf(f22));
        hashMap.put("saturation_mean", Float.valueOf(f18));
        hashMap.put("hue_histogram", fArr4);
        return hashMap;
    }
}
