package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AllnetHttpDnsLogic.kt */
/* loaded from: classes6.dex */
public final class yp0 {
    public static yp0 j;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f12652a = LazyKt.lazy(new b(this));
    public final Lazy b = LazyKt.lazy(new a(this));
    public final Lazy c = LazyKt.lazy(new c(this));
    public final ConcurrentHashMap<String, tp0> d = new ConcurrentHashMap<>();
    public final boolean e;
    public final wb7 f;
    public final w0a g;
    public final wh5 h;
    public final sp0 i;

    /* compiled from: AllnetHttpDnsLogic.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<j0c> {
        final /* synthetic */ yp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yp0 yp0) {
            super(0);
            this.this$0 = yp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j0c invoke() {
            return this.this$0.h.d;
        }
    }

    /* compiled from: AllnetHttpDnsLogic.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<Context> {
        final /* synthetic */ yp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(yp0 yp0) {
            super(0);
            this.this$0 = yp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return this.this$0.h.c.getApplicationContext();
        }
    }

    /* compiled from: AllnetHttpDnsLogic.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<ExecutorService> {
        final /* synthetic */ yp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(yp0 yp0) {
            super(0);
            this.this$0 = yp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return this.this$0.h.g;
        }
    }

    public yp0(wb7 wb7, w0a w0a, wh5 wh5, sp0 sp0) {
        boolean z;
        Intrinsics.checkNotNullParameter(wb7, "envVariant");
        Intrinsics.checkNotNullParameter(w0a, "httpDnsDao");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        Intrinsics.checkNotNullParameter(sp0, "allnetDnsConfig");
        this.f = wb7;
        this.g = w0a;
        this.h = wh5;
        this.i = sp0;
        boolean z2 = true;
        if (sp0.c.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (!(sp0.d.length() != 0 ? false : z2)) {
                j0c.b(a(), "AllnetHttpDnsLogic", "init. appId:" + sp0 + ".appId, appSecret:" + sp0 + ".appSecret", null, 12);
                this.e = wb7.f11631a;
                return;
            }
            throw new IllegalArgumentException("appSecret cannot be null");
        }
        throw new IllegalArgumentException("appId cannot be null");
    }

    public final j0c a() {
        return (j0c) this.b.getValue();
    }
}
