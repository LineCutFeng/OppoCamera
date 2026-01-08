package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: ColorParser.java */
/* loaded from: classes.dex */
public final class sk4 implements oan<Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final sk4 f9964a = new sk4();

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.oan
    public final Integer a(JsonReader jsonReader, float f) {
        boolean z;
        double d;
        if (jsonReader.t0() == JsonReader.Token.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.a();
        }
        double Q = jsonReader.Q();
        double Q2 = jsonReader.Q();
        double Q3 = jsonReader.Q();
        if (jsonReader.t0() == JsonReader.Token.NUMBER) {
            d = jsonReader.Q();
        } else {
            d = 1.0d;
        }
        if (z) {
            jsonReader.k();
        }
        if (Q <= 1.0d && Q2 <= 1.0d && Q3 <= 1.0d) {
            Q *= 255.0d;
            Q2 *= 255.0d;
            Q3 *= 255.0d;
            if (d <= 1.0d) {
                d *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) d, (int) Q, (int) Q2, (int) Q3));
    }
}
