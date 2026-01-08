package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.iu4;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* compiled from: AcGsonConverterFactory.java */
/* loaded from: classes6.dex */
public final class dr extends iu4.a {

    /* renamed from: a  reason: collision with root package name */
    public final Gson f3382a;

    public dr(Gson gson) {
        this.f3382a = null;
        this.f3382a = gson;
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public final iu4<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, u4j u4j) {
        TypeToken<?> typeToken = TypeToken.get(type);
        Gson gson = this.f3382a;
        return new er(gson, gson.getAdapter(typeToken));
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public final iu4<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, u4j u4j) {
        return new fr(this.f3382a, type);
    }
}
