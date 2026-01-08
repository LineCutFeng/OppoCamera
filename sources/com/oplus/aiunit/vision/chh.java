package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.anim.parser.moshi.JsonReader;

/* compiled from: PointFParser.java */
/* loaded from: classes7.dex */
public final class chh implements nan<PointF> {

    /* renamed from: a  reason: collision with root package name */
    public static final chh f2799a = new chh();

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.nan
    public final PointF b(JsonReader jsonReader, float f) {
        JsonReader.Token t0 = jsonReader.t0();
        if (t0 == JsonReader.Token.BEGIN_ARRAY) {
            return ceb.b(jsonReader, f);
        }
        if (t0 == JsonReader.Token.BEGIN_OBJECT) {
            return ceb.b(jsonReader, f);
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
