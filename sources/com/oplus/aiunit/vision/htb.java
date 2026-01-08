package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoaderRequestHandler.kt */
/* loaded from: classes9.dex */
public final class htb extends Lambda implements Function0<Unit> {
    final /* synthetic */ zsb<Object, Object> $loadRequest;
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
            return "[handleRequest] failed to handle request , cause paging is closed";
        }
    }

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ zsb<Object, Object> $loadRequest;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zsb<Object, Object> zsb) {
            super(0);
            this.$loadRequest = zsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleRequest] handle request : " + this.$loadRequest;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public htb(ktb<Object, Object> ktb, zsb<Object, Object> zsb) {
        super(0);
        this.this$0 = ktb;
        this.$loadRequest = zsb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.e.get()) {
            roe.b.a("Paging.LoaderRequestHandler", null, a.INSTANCE);
            return;
        }
        roe.b.b("Paging.LoaderRequestHandler", null, new b(this.$loadRequest));
        zsb<Object, Object> zsb = this.$loadRequest;
        LoadRequestState.e eVar = LoadRequestState.e.c;
        zsb.getClass();
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        zsb.d = eVar;
        nqe nqe = this.this$0.c;
        zsb<Object, Object> zsb2 = this.$loadRequest;
        nqe.getClass();
        Intrinsics.checkNotNullParameter(zsb2, SearchProtocol.ARG_REQUEST);
        nqe.f7721a.set(zsb2);
        this.this$0.b();
    }
}
