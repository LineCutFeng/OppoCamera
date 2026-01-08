package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;

/* compiled from: ResponseBean.java */
/* loaded from: classes9.dex */
public final class pyi<T> {
    @SerializedName("response")

    /* renamed from: a  reason: collision with root package name */
    private T f8743a;
    @SerializedName("code")
    private int b;
    @SerializedName(NotificationCompat.CATEGORY_MESSAGE)
    private String c;

    public static <K> pyi<K> d(int i, String str) {
        pyi<K> pyi = new pyi<>();
        ((pyi) pyi).b = i;
        ((pyi) pyi).c = str;
        return pyi;
    }

    public final int a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final T c() {
        return this.f8743a;
    }

    public final void e() {
        this.b = 1;
    }

    public final void f(T t) {
        this.f8743a = t;
    }

    @NonNull
    public final String toString() {
        return cic.a(new StringBuilder("[code="), this.b, "]");
    }
}
