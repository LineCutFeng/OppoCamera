package com.oplus.aiunit.vision;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: Response.java */
/* loaded from: classes3.dex */
public final class nyi<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Response f7838a;
    public final T b;
    public final ResponseBody c;

    public nyi(Response response, T t, ResponseBody responseBody) {
        this.f7838a = response;
        this.b = t;
        this.c = responseBody;
    }

    public final int a() {
        return this.f7838a.code();
    }

    public final boolean b() {
        return this.f7838a.isSuccessful();
    }

    public final String c() {
        return this.f7838a.message();
    }

    public final String toString() {
        return this.f7838a.toString();
    }
}
