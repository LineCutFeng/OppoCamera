package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;

/* compiled from: AcGsonRespBodyConverter.java */
/* loaded from: classes6.dex */
public final class fr<T> implements iu4<ResponseBody, T> {

    /* renamed from: a  reason: collision with root package name */
    public final Gson f4246a;
    public final Type b;

    public fr(Gson gson, Type type) {
        this.f4246a = gson;
        this.b = type;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.iu4
    public final Object convert(ResponseBody responseBody) {
        try {
            responseBody = responseBody;
            try {
                Object fromJson = this.f4246a.fromJson(responseBody.string(), this.b);
                responseBody.close();
                return fromJson;
            } catch (Exception e) {
                s58.w("AcIntercept.RespBodyConverter", "convert Exception " + e.getMessage());
                responseBody.close();
                return null;
            }
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
