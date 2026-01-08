package com.oplus.aiunit.vision;

import com.google.gson.reflect.TypeToken;
import okhttp3.Response;

/* compiled from: JsonResponseConvert.java */
/* loaded from: classes9.dex */
public final class tdb<T> extends vvd<T> {

    /* renamed from: a  reason: collision with root package name */
    public final TypeToken<T> f10297a;

    public tdb(TypeToken<T> typeToken) {
        this.f10297a = typeToken;
    }

    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        if (response.body() != null) {
            return ydb.a(response.body().byteStream(), this.f10297a);
        }
        return null;
    }
}
