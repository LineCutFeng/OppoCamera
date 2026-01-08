package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: ScaleXYParser.java */
/* loaded from: classes.dex */
public final class sdj implements oan<qdj> {

    /* renamed from: a  reason: collision with root package name */
    public static final sdj f9861a = new sdj();

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.oan
    public final qdj a(JsonReader jsonReader, float f) {
        boolean z;
        if (jsonReader.t0() == JsonReader.Token.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.a();
        }
        float Q = (float) jsonReader.Q();
        float Q2 = (float) jsonReader.Q();
        while (jsonReader.n()) {
            jsonReader.a1();
        }
        if (z) {
            jsonReader.k();
        }
        return new qdj((Q / 100.0f) * f, (Q2 / 100.0f) * f);
    }
}
