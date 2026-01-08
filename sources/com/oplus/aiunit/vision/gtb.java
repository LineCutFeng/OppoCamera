package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoaderRequestHandler.kt */
/* loaded from: classes9.dex */
public final class gtb extends Lambda implements Function0<Unit> {
    final /* synthetic */ ktb<Object, Object> this$0;

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] already close ! should not close it again .";
        }
    }

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] handler closed";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gtb(ktb<Object, Object> ktb) {
        super(0);
        this.this$0 = ktb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.e.get()) {
            roe.b.a("Paging.LoaderRequestHandler", null, a.INSTANCE);
            return;
        }
        roe roe = roe.b;
        roe.b("Paging.LoaderRequestHandler", null, b.INSTANCE);
        this.this$0.e.set(true);
        mqe<Object, Object> mqe = this.this$0.b;
        AtomicBoolean atomicBoolean = mqe.f;
        if (atomicBoolean.get()) {
            roe.a("Paging.PagingPipeline", null, kqe.INSTANCE);
            return;
        }
        roe.b("Paging.PagingPipeline", null, lqe.INSTANCE);
        atomicBoolean.set(true);
        AtomicBoolean atomicBoolean2 = mqe.f7286a.f2045a;
        if (atomicBoolean2.get()) {
            roe.a("Paging.PagingStage", null, oqe.INSTANCE);
        } else {
            roe.b("Paging.PagingStage", null, pqe.INSTANCE);
            atomicBoolean2.set(true);
        }
        AtomicBoolean atomicBoolean3 = mqe.b.f3851a;
        if (atomicBoolean3.get()) {
            roe.a("Paging.LoadingStage", null, xtb.INSTANCE);
        } else {
            roe.b("Paging.LoadingStage", null, ytb.INSTANCE);
            atomicBoolean3.set(true);
        }
        AtomicBoolean atomicBoolean4 = mqe.c.f4604a;
        if (atomicBoolean4.get()) {
            roe.a("Paging.DiffStage", null, zi5.INSTANCE);
        } else {
            roe.b("Paging.DiffStage", null, aj5.INSTANCE);
            atomicBoolean4.set(true);
        }
        AtomicBoolean atomicBoolean5 = mqe.d.f12186a;
        if (atomicBoolean5.get()) {
            roe.a("Paging.NotifyingStage", null, qmd.INSTANCE);
        } else {
            roe.b("Paging.NotifyingStage", null, rmd.INSTANCE);
            atomicBoolean5.set(true);
        }
        mqe.e = null;
    }
}
