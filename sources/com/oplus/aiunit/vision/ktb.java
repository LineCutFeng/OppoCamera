package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoaderRequestHandler.kt */
/* loaded from: classes9.dex */
public final class ktb<KEY, DATA> {
    public volatile boolean d;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f6463a = new ReentrantLock();
    public final mqe<KEY, DATA> b = new mqe<>();
    public final nqe c = new nqe();
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trySubmitTask] skip submit , cause paging is closed";
        }
    }

    /* compiled from: LoaderRequestHandler.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ zsb<KEY, DATA> $loadRequest;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zsb<KEY, DATA> zsb) {
            super(0);
            this.$loadRequest = zsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trySubmitTask]submit task failed , cause future is null , loadRequest : " + this.$loadRequest;
        }
    }

    public static void a(String str, Function0 function0) {
        qi8.b("Paging.LoaderRequestHandler." + str, function0);
    }

    public final void b() {
        zsb<KEY, DATA> andSet;
        ReentrantLock reentrantLock = this.f6463a;
        reentrantLock.lock();
        try {
            if (this.e.get()) {
                roe.b.a("Paging.LoaderRequestHandler", null, a.INSTANCE);
                return;
            }
            if (!this.d && (andSet = this.c.f7721a.getAndSet(null)) != null) {
                this.d = true;
                LoadRequestState.h hVar = LoadRequestState.h.c;
                Intrinsics.checkNotNullParameter(hVar, "<set-?>");
                andSet.d = hVar;
                if (andSet.b.c.execute(new k8d(2, this, andSet)) == null) {
                    roe.b.a("Paging.LoaderRequestHandler", null, new b(andSet));
                    this.d = false;
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
