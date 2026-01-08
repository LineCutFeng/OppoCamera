package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uq5;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyUnionCache.kt */
/* loaded from: classes6.dex */
public final class wui<T> implements vui<T> {

    /* renamed from: a  reason: collision with root package name */
    public Function0<Boolean> f11870a;
    public String b = "";
    public final yrc<T> c;
    public final Function0<List<T>> d;
    public final ExecutorService e;

    /* compiled from: HeyUnionCache.kt */
    /* loaded from: classes6.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wui f11871a;

        public a(wui wui) {
            this.f11871a = wui;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f11871a.get();
        }
    }

    public wui(h5n h5n, uq5.e.a aVar, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(h5n, "cacheCore");
        Intrinsics.checkNotNullParameter(aVar, "requestAction");
        Intrinsics.checkNotNullParameter(executorService, "executor");
        this.c = h5n;
        this.d = aVar;
        this.e = executorService;
    }

    @Override // com.oplus.aiunit.vision.q09
    public final void a() {
        Thread currentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(currentThread, "Thread.currentThread()");
        currentThread.setName("1HeyUnionCacheasync");
        this.e.execute(new a(this));
    }

    public final wui b(uq5.e.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "expireAction");
        this.f11870a = bVar;
        return this;
    }

    public final wui c() {
        Intrinsics.checkNotNullParameter("white_domain_cache_key", "key");
        this.b = "white_domain_cache_key";
        return this;
    }

    @Override // com.oplus.aiunit.vision.q09
    public final List<T> get() {
        boolean z;
        boolean z2;
        Function0<Boolean> function0 = this.f11870a;
        boolean z3 = false;
        Function0<List<T>> function02 = this.d;
        yrc<T> yrc = this.c;
        if (function0 == null || !function0.invoke().booleanValue()) {
            if (this.b.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && yrc.b(this.b)) {
                return yrc.get(this.b);
            }
            if (this.b.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || yrc.b(this.b)) {
                return CollectionsKt.emptyList();
            }
            List<T> invoke = function02.invoke();
            if (this.b.length() > 0) {
                z3 = true;
            }
            if (z3 && (!invoke.isEmpty())) {
                yrc.a(this.b, invoke);
            }
            return yrc.get(this.b);
        }
        List<T> invoke2 = function02.invoke();
        if (this.b.length() > 0) {
            z3 = true;
        }
        if (z3 && (!invoke2.isEmpty())) {
            yrc.a(this.b, invoke2);
        }
        return yrc.get(this.b);
    }
}
