package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;

/* compiled from: ScaleXYParser.java */
/* loaded from: classes7.dex */
public final class rdj implements nan<pdj> {

    /* renamed from: a  reason: collision with root package name */
    public static final rdj f9388a = new rdj();

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.nan
    public final pdj b(JsonReader jsonReader, float f) {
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
        return new pdj((Q / 100.0f) * f, (Q2 / 100.0f) * f);
    }
}
