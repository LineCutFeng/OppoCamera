package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.oplus.anim.parser.moshi.JsonReader;

/* compiled from: ColorParser.java */
/* loaded from: classes7.dex */
public final class rk4 implements nan<Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final rk4 f9517a = new rk4();

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.nan
    public final Integer b(JsonReader jsonReader, float f) {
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
