package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wh5;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyUnionCache.kt */
/* loaded from: classes6.dex */
public final class mmh<T> {

    /* renamed from: a  reason: collision with root package name */
    public String f7235a = "";
    public final yrc<T> b;
    public final Function0<List<T>> c;
    public final ExecutorService d;

    public mmh(h5n h5n, wh5.c cVar, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(h5n, "cacheCore");
        Intrinsics.checkNotNullParameter(cVar, "requestAction");
        Intrinsics.checkNotNullParameter(executorService, "executor");
        this.b = h5n;
        this.c = cVar;
        this.d = executorService;
    }

    public final List a() {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter("TAP-GSLB-KEY", "key");
        boolean z3 = true;
        if (this.f7235a.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        yrc<T> yrc = this.b;
        if (z && yrc.b(this.f7235a)) {
            return yrc.get(this.f7235a);
        }
        if (this.f7235a.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || yrc.b(this.f7235a)) {
            return CollectionsKt.emptyList();
        }
        List<T> invoke = this.c.invoke();
        List<T> list = invoke;
        if (list != null && !list.isEmpty()) {
            z3 = false;
        }
        if (!z3) {
            yrc.a(this.f7235a, invoke);
        }
        return yrc.get(this.f7235a);
    }

    public final mmh b() {
        Intrinsics.checkNotNullParameter("TAP-GSLB-KEY", "key");
        this.f7235a = "TAP-GSLB-KEY";
        return this;
    }
}
