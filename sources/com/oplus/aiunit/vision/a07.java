package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: EffectiveValueCallback.java */
/* loaded from: classes7.dex */
public class a07<T> {

    /* renamed from: a  reason: collision with root package name */
    public final uz6<T> f1739a;
    @Nullable
    public final T b;

    public a07() {
        this.f1739a = new uz6<>();
        this.b = null;
    }

    @Nullable
    public T a(uz6<T> uz6) {
        return this.b;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T b(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        uz6<T> uz6 = this.f1739a;
        uz6.f11035a = f;
        uz6.b = f2;
        uz6.c = t;
        uz6.d = t2;
        uz6.e = f3;
        uz6.f = f4;
        uz6.g = f5;
        return a(uz6);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.ypk */
    /* JADX WARN: Multi-variable type inference failed */
    public a07(@Nullable ypk ypk) {
        this.f1739a = new uz6<>();
        this.b = null;
        this.b = ypk;
    }
}
