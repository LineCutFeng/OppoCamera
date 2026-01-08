package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;

/* compiled from: LoaderRequestHandler.kt */
/* loaded from: classes9.dex */
public final class itb extends Lambda implements Function0<Unit> {
    final /* synthetic */ zsb<Object, Object> $loadRequest;
    final /* synthetic */ ktb<Object, Object> this$0;

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ zsb<Object, Object> $loadRequest;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zsb<Object, Object> zsb) {
            super(0);
            this.$loadRequest = zsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performLoadRequest] preload begin , request : " + this.$loadRequest;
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
            return "[performLoadRequest] skip loop , invalid index of key : " + this.$loadRequest.e + " , request : " + this.$loadRequest;
        }
    }

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ zsb<Object, Object> $loadRequest;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zsb<Object, Object> zsb) {
            super(0);
            this.$loadRequest = zsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performLoadRequest] skip loop , single segment , request : " + this.$loadRequest;
        }
    }

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $canExecute;
        final /* synthetic */ Ref.BooleanRef $hasDataNotLoaded;
        final /* synthetic */ Ref.BooleanRef $isError;
        final /* synthetic */ zsb<Object, Object> $loadRequest;
        final /* synthetic */ Ref.IntRef $loop;
        final /* synthetic */ Ref.BooleanRef $noNewRequest;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.IntRef intRef, zsb<Object, Object> zsb, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4) {
            super(0);
            this.$loop = intRef;
            this.$loadRequest = zsb;
            this.$noNewRequest = booleanRef;
            this.$hasDataNotLoaded = booleanRef2;
            this.$canExecute = booleanRef3;
            this.$isError = booleanRef4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performLoadRequest] loop " + this.$loop.element + " load finished , request : " + this.$loadRequest + " , noNewRequest : " + this.$noNewRequest.element + " , hasDataNotLoaded : " + this.$hasDataNotLoaded.element + " , canExecute : " + this.$canExecute.element + " , isError : " + this.$isError.element;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public itb(ktb<Object, Object> ktb, zsb<Object, Object> zsb) {
        super(0);
        this.this$0 = ktb;
        this.$loadRequest = zsb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        z55 z55;
        IntRange intRange;
        IntRange intRange2;
        itb itb = this;
        roe roe = roe.b;
        roe.b("Paging.LoaderRequestHandler", null, new a(itb.$loadRequest));
        ktb<Object, Object> ktb = itb.this$0;
        zsb<Object, Object> zsb = itb.$loadRequest;
        ktb.getClass();
        gqe<Object> gqe = zsb.b.g;
        long j = gqe.f4702a.get();
        long version = zsb.b.b.getVersion();
        if (j != version) {
            roe.b("Paging.LoaderRequestHandler", null, new ftb(j, version));
            gqe.a();
        }
        ktb<Object, Object> ktb2 = itb.this$0;
        zsb<Object, Object> zsb2 = itb.$loadRequest;
        ktb2.getClass();
        zsb2.e = zsb2.b.b.c(zsb2.f13122a.c);
        roe.b("Paging.LoaderRequestHandler", null, new ltb(zsb2));
        zsb<Object, Object> zsb3 = itb.$loadRequest;
        LoadRequestState.f fVar = LoadRequestState.f.c;
        zsb3.getClass();
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        zsb3.d = fVar;
        ktb<Object, Object> ktb3 = itb.this$0;
        zsb<Object, Object> zsb4 = itb.$loadRequest;
        ktb3.getClass();
        int i = zsb4.e;
        iqe<Object, Object> iqe = zsb4.b;
        gqe<Object> gqe2 = iqe.g;
        ReentrantReadWriteLock.ReadLock readLock = gqe2.d.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            xpj<Object> a2 = gqe2.c.a(i);
            if (a2 == null) {
                readLock.unlock();
                z55 = null;
            }
            long version2 = iqe.b.getVersion();
            if (z55 != null && z55.f12846a == version2) {
                zsb4.i = z55;
            } else {
                zsb4.i = new z55<>(version2, -1, IntRange.Companion.getEMPTY(), CollectionsKt.emptyList());
            }
            roe.b("Paging.LoaderRequestHandler", null, new jtb(zsb4, z55, version2));
            zsb<Object, Object> zsb5 = itb.$loadRequest;
            LoadRequestState.g gVar = LoadRequestState.g.c;
            zsb5.getClass();
            Intrinsics.checkNotNullParameter(gVar, "<set-?>");
            zsb5.d = gVar;
            itb.this$0.b.a(itb.$loadRequest);
            zsb<Object, Object> zsb6 = itb.$loadRequest;
            if (zsb6.e < 0) {
                roe.a("Paging.LoaderRequestHandler", null, new b(zsb6));
            } else if (zsb6.f13122a.e) {
                roe.a("Paging.LoaderRequestHandler", null, new c(zsb6));
            } else {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = itb.this$0.c.f7721a.get() == null;
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                zsb<Object, Object> zsb7 = itb.$loadRequest;
                z55<Object> z552 = zsb7.i;
                booleanRef2.element = !((z552 == null || (intRange2 = z552.c) == null) ? false : e3b.c(intRange2, zsb7.g));
                Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                booleanRef3.element = !itb.this$0.e.get();
                Ref.IntRef intRef = new Ref.IntRef();
                Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
                booleanRef4.element = itb.$loadRequest.d instanceof LoadRequestState.b;
                while (booleanRef.element && booleanRef2.element && booleanRef3.element && !booleanRef4.element) {
                    zsb<Object, Object> zsb8 = itb.$loadRequest;
                    LoadRequestState.d dVar = new LoadRequestState.d(intRef.element);
                    zsb8.getClass();
                    Intrinsics.checkNotNullParameter(dVar, "<set-?>");
                    zsb8.d = dVar;
                    itb.this$0.b.a(itb.$loadRequest);
                    booleanRef.element = itb.this$0.c.f7721a.get() == null;
                    zsb<Object, Object> zsb9 = itb.$loadRequest;
                    z55<Object> z553 = zsb9.i;
                    booleanRef2.element = !((z553 == null || (intRange = z553.c) == null) ? false : e3b.c(intRange, zsb9.g));
                    booleanRef3.element = !itb.this$0.e.get();
                    intRef.element++;
                    zsb<Object, Object> zsb10 = itb.$loadRequest;
                    booleanRef4.element = zsb10.d instanceof LoadRequestState.b;
                    roe.b.b("Paging.LoaderRequestHandler", null, new d(intRef, zsb10, booleanRef, booleanRef2, booleanRef3, booleanRef4));
                    itb = this;
                    booleanRef = booleanRef;
                }
            }
        } finally {
            readLock.unlock();
        }
    }
}
