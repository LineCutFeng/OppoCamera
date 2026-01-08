package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;

/* compiled from: AcGsonReqBodyConverter.java */
/* loaded from: classes6.dex */
public final class er<T> implements iu4<T, RequestBody> {
    public static final MediaType c = MediaType.parse("application/json; charset=UTF-8");
    public static final Charset d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final Gson f3808a;
    public final TypeAdapter<T> b;

    public er(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f3808a = gson;
        this.b = typeAdapter;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.iu4
    public final RequestBody convert(Object obj) {
        Buffer buffer = new Buffer();
        JsonWriter newJsonWriter = this.f3808a.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), d));
        this.b.write(newJsonWriter, obj);
        newJsonWriter.close();
        return RequestBody.create(c, buffer.readByteArray());
    }
}
