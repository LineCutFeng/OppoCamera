package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: FloatParser.java */
/* loaded from: classes.dex */
public final class h38 implements oan<Float> {

    /* renamed from: a  reason: collision with root package name */
    public static final h38 f4899a = new h38();

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.oan
    public final Float a(JsonReader jsonReader, float f) {
        return Float.valueOf(beb.d(jsonReader) * f);
    }
}
