package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NativeCrashGuard.kt */
/* loaded from: classes7.dex */
public final class sgd<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f9920a;
    public final int b;

    public sgd(T t, int i) {
        this.f9920a = t;
        this.b = i;
    }

    public final T a() {
        int i = this.b;
        if (i == 1 || i == 2) {
            return null;
        }
        return this.f9920a;
    }

    public final void b(yda yda) {
        Intrinsics.checkNotNullParameter(yda, "i");
        if (this.b == 1) {
            yda.i();
        }
    }

    public final void c(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        if (this.b == 1) {
            function0.invoke();
        }
    }
}
