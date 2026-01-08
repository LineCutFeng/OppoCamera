package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: PointFParser.java */
/* loaded from: classes.dex */
public final class dhh implements oan<PointF> {

    /* renamed from: a  reason: collision with root package name */
    public static final dhh f3276a = new dhh();

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.oan
    public final PointF a(JsonReader jsonReader, float f) {
        JsonReader.Token t0 = jsonReader.t0();
        if (t0 == JsonReader.Token.BEGIN_ARRAY) {
            return beb.b(jsonReader, f);
        }
        if (t0 == JsonReader.Token.BEGIN_OBJECT) {
            return beb.b(jsonReader, f);
        }
        if (t0 == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.Q()) * f, ((float) jsonReader.Q()) * f);
            while (jsonReader.n()) {
                jsonReader.a1();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + t0);
    }
}
