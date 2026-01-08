package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: OplusResponseData.kt */
/* loaded from: classes9.dex */
public final class uhe<T> {
    @SerializedName("code")

    /* renamed from: a  reason: collision with root package name */
    private int f10814a;
    @SerializedName("message")
    private String b;
    @SerializedName("data")
    private T c;

    public final int a() {
        return this.f10814a;
    }

    public final T b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final void d(int i) {
        this.f10814a = i;
    }

    public final void e(T t) {
        this.c = t;
    }

    public final void f(String str) {
        this.b = str;
    }
}
