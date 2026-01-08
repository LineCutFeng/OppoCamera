package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ScopeDomain.kt */
@SourceDebugExtension({"SMAP\nScopeDomain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeDomain.kt\ncom/oplus/gallery/standard_lib/app/ScopeDomainKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,315:1\n48#2,4:316\n*S KotlinDebug\n*F\n+ 1 ScopeDomain.kt\ncom/oplus/gallery/standard_lib/app/ScopeDomainKt\n*L\n123#1:316,4\n*E\n"})
/* loaded from: classes10.dex */
public final class tfj {

    /* renamed from: a  reason: collision with root package name */
    public static final p f10336a = new p(CoroutineExceptionHandler.Key);
    public static final Lazy b = LazyKt.lazy(o.INSTANCE);
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);
    public static final Lazy d = LazyKt.lazy(n.INSTANCE);
    public static final Lazy e = LazyKt.lazy(l.INSTANCE);
    public static final Lazy f = LazyKt.lazy(j.INSTANCE);
    public static final Lazy g = LazyKt.lazy(i.INSTANCE);
    public static final Lazy h = LazyKt.lazy(k.INSTANCE);
    public static final Lazy i = LazyKt.lazy(h.INSTANCE);
    public static final Lazy j = LazyKt.lazy(m.INSTANCE);
    public static final Lazy k = LazyKt.lazy(e.INSTANCE);
    public static final Lazy l = LazyKt.lazy(d.INSTANCE);
    public static final Lazy m = LazyKt.lazy(g.INSTANCE);
    public static final Lazy n = LazyKt.lazy(c.INSTANCE);
    public static final Lazy o = LazyKt.lazy(f.INSTANCE);
    public static final Lazy p = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0473a> {
        public static final a INSTANCE = new a();

        /* compiled from: ScopeDomain.kt */
        /* renamed from: com.oplus.aiunit.vision.tfj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0473a extends CoroutineDispatcher {
            public final Handler b = new Handler(Looper.getMainLooper());

            @Override // kotlinx.coroutines.CoroutineDispatcher
            public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
                Intrinsics.checkNotNullParameter(coroutineContext, "context");
                Intrinsics.checkNotNullParameter(runnable, "block");
                this.b.postAtFrontOfQueue(runnable);
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0473a invoke() {
            return new C0473a();
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<CoroutineDispatcher> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getDefault();
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new bsk("cShot", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("editingLongTime", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("editingSession", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new bsk("meicamEdit", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("pipelineSession", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new wvi());
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(4, new lwh("sharePagePriorityTask", 10));
            Intrinsics.checkNotNullExpressionValue(newFixedThreadPool, "newFixedThreadPool(...)");
            return ExecutorsKt.from(newFixedThreadPool);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new bsk("singleForegroundTask", -2));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new bsk("singleLongTime", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("singleUnBusy", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("syncAlbumSetTask", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new aom());
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<MainCoroutineDispatcher> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MainCoroutineDispatcher invoke() {
            return Dispatchers.getMain();
        }
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 ScopeDomain.kt\ncom/oplus/gallery/standard_lib/app/ScopeDomainKt\n*L\n1#1,110:1\n125#2,2:111\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class p extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public p(CoroutineExceptionHandler.Key key) {
            super(key);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public final void handleException(CoroutineContext coroutineContext, Throwable th) {
            Log.e("ScopeDomain", "ScopeDomain: ", th);
        }
    }

    public static final CoroutineDispatcher a(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (CoroutineDispatcher) p.getValue();
    }

    public static final CoroutineDispatcher b(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (CoroutineDispatcher) c.getValue();
    }

    public static final ExecutorCoroutineDispatcher c(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) n.getValue();
    }

    public static final ExecutorCoroutineDispatcher d(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) k.getValue();
    }

    public static final ExecutorCoroutineDispatcher e(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) o.getValue();
    }

    public static final ExecutorCoroutineDispatcher f(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) g.getValue();
    }

    public static final ExecutorCoroutineDispatcher g(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) f.getValue();
    }

    public static final ExecutorCoroutineDispatcher h(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) e.getValue();
    }

    public static final MainCoroutineDispatcher i(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (MainCoroutineDispatcher) b.getValue();
    }

    public static Object j(Function2 function2) {
        Object obj;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Intrinsics.checkNotNullParameter(emptyCoroutineContext, "context");
        Intrinsics.checkNotNullParameter(function2, "block");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(BuildersKt.runBlocking(emptyCoroutineContext, function2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.m("ScopeDomain", 3, r0, vfj.INSTANCE);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }
}
