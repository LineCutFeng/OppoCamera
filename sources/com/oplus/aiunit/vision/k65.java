package com.oplus.aiunit.vision;

import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyUnionCache.kt */
/* loaded from: classes6.dex */
public final class k65<T> implements j65<T> {

    /* renamed from: a  reason: collision with root package name */
    public String f6171a = "";
    public final yrc<T> b;
    public final Function0<List<T>> c;
    public final ExecutorService d;

    public k65(h5n h5n, Function0 function0, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(h5n, "cacheCore");
        Intrinsics.checkNotNullParameter(function0, "queryAction");
        Intrinsics.checkNotNullParameter(executorService, "executor");
        this.b = h5n;
        this.c = function0;
        this.d = executorService;
    }

    public final k65 b(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f6171a = str;
        return this;
    }

    @Override // com.oplus.aiunit.vision.q09
    public final List<T> get() {
        boolean z;
        boolean z2 = false;
        if (this.f6171a.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        yrc<T> yrc = this.b;
        if (z && yrc.b(this.f6171a)) {
            return yrc.get(this.f6171a);
        }
        List<T> invoke = this.c.invoke();
        if (this.f6171a.length() > 0) {
            z2 = true;
        }
        if (z2 && (!invoke.isEmpty())) {
            yrc.a(this.f6171a, invoke);
        }
        return invoke;
    }
}
