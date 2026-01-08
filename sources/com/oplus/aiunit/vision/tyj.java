package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import com.heytap.httpdns.env.HttpDnsConfig;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ServerHostManager.kt */
/* loaded from: classes6.dex */
public final class tyj {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArraySet<String> f10581a = new CopyOnWriteArraySet<>();
    public final Lazy b = LazyKt.lazy(new d(this));
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(a.INSTANCE);
    public final wb7 f;
    public final HttpDnsConfig g;
    public final wh5 h;
    public final w0a i;
    public final l1a j;

    /* compiled from: ServerHostManager.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<sy9<ServerHostInfo>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final sy9<ServerHostInfo> invoke() {
            ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(5);
            Intrinsics.checkNotNullExpressionValue(newFixedThreadPool, "Executors.newFixedThreadPool(THREAD_NUM)");
            Intrinsics.checkNotNullParameter(newFixedThreadPool, "executor");
            return new i5n(newFixedThreadPool);
        }
    }

    /* compiled from: ServerHostManager.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<l8a> {
        final /* synthetic */ tyj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tyj tyj) {
            super(0);
            this.this$0 = tyj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final l8a invoke() {
            return this.this$0.h.f;
        }
    }

    /* compiled from: ServerHostManager.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<j0c> {
        final /* synthetic */ tyj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(tyj tyj) {
            super(0);
            this.this$0 = tyj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j0c invoke() {
            return this.this$0.h.d;
        }
    }

    /* compiled from: ServerHostManager.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<SharedPreferences> {
        final /* synthetic */ tyj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(tyj tyj) {
            super(0);
            this.this$0 = tyj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.this$0.h.e;
        }
    }

    public tyj(wb7 wb7, HttpDnsConfig httpDnsConfig, wh5 wh5, w0a w0a, l1a l1a) {
        Intrinsics.checkNotNullParameter(wb7, "envariant");
        Intrinsics.checkNotNullParameter(httpDnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        Intrinsics.checkNotNullParameter(w0a, "databaseHelper");
        this.f = wb7;
        this.g = httpDnsConfig;
        this.h = wh5;
        this.i = w0a;
        this.j = l1a;
    }

    public final j0c a() {
        return (j0c) this.c.getValue();
    }
}
