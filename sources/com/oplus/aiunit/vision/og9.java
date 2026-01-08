package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import okhttp3.ResponseBody;

/* compiled from: GsonResponseBodyConverter.java */
/* loaded from: classes3.dex */
public final class og9<T> implements iu4<ResponseBody, T> {

    /* renamed from: a  reason: collision with root package name */
    public final Gson f8035a;
    public final TypeAdapter<T> b;

    public og9(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f8035a = gson;
        this.b = typeAdapter;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.iu4
    public final Object convert(ResponseBody responseBody) {
        ResponseBody responseBody2 = responseBody;
        JsonReader newJsonReader = this.f8035a.newJsonReader(responseBody2.charStream());
        try {
            T read = this.b.read(newJsonReader);
            if (newJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody2.close();
        }
    }
}
