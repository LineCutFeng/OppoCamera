package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.iu4;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* compiled from: GsonConverterFactory.java */
/* loaded from: classes3.dex */
public final class mg9 extends iu4.a {

    /* renamed from: a  reason: collision with root package name */
    public final Gson f7174a;

    public mg9(Gson gson) {
        this.f7174a = gson;
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public final iu4<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, u4j u4j) {
        TypeToken<?> typeToken = TypeToken.get(type);
        Gson gson = this.f7174a;
        return new ng9(gson, gson.getAdapter(typeToken));
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public final iu4<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, u4j u4j) {
        TypeToken<?> typeToken = TypeToken.get(type);
        Gson gson = this.f7174a;
        return new og9(gson, gson.getAdapter(typeToken));
    }
}
