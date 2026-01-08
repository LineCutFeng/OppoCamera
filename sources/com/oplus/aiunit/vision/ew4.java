package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r0m;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* compiled from: CoroutineScopeExt.kt */
/* loaded from: classes9.dex */
public final class ew4 {

    /* compiled from: CoroutineScopeExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.taskscheduling.ext.CoroutineScopeExtKt$async$1", f = "CoroutineScopeExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ r0m.b<T> $block;
        final /* synthetic */ vd8<T> $futureListener;
        final /* synthetic */ mcb $jobWrapper;
        final /* synthetic */ CoroutineScope $this_async;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vd8<T> vd8, mcb mcb, CoroutineScope coroutineScope, r0m.b<T> bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$futureListener = vd8;
            this.$jobWrapper = mcb;
            this.$this_async = coroutineScope;
            this.$block = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$futureListener, this.$jobWrapper, this.$this_async, this.$block, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                r0m.b<T> bVar = this.$block;
                CoroutineScope coroutineScope2 = this.$this_async;
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.m99constructorimpl(bVar.a(new C0172a(coroutineScope2)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                if (r0 != null) {
                    kg8.l("CoroutineScopeExt", 3, "async: ", r0);
                }
                vd8<T> vd8 = this.$futureListener;
                if (vd8 != 0) {
                    mcb mcb = this.$jobWrapper;
                    if (Result.m105isFailureimpl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    vd8.c(new sd8(mcb, obj3, !CoroutineScopeKt.isActive(this.$this_async)));
                }
                ResultKt.throwOnFailure(obj2);
                return obj2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: CoroutineScopeExt.kt */
        /* renamed from: com.oplus.aiunit.vision.ew4$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0172a implements r0m.c {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CoroutineScope f3868a;

            public C0172a(CoroutineScope coroutineScope) {
                this.f3868a = coroutineScope;
            }

            @Override // com.oplus.aiunit.vision.r0m.c
            public final boolean c(int i) {
                return true;
            }

            @Override // com.oplus.aiunit.vision.r0m.c
            public final boolean isCancelled() {
                return !CoroutineScopeKt.isActive(this.f3868a);
            }

            @Override // com.oplus.aiunit.vision.r0m.c
            public final void a(r0m.a aVar) {
            }
        }
    }

    /* compiled from: CoroutineScopeExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.taskscheduling.ext.CoroutineScopeExtKt$launch$1", f = "CoroutineScopeExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ r0m.b<T> $block;
        final /* synthetic */ vd8<T> $futureListener;
        final /* synthetic */ mcb $jobWrapper;
        final /* synthetic */ CoroutineScope $this_launch;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vd8<T> vd8, mcb mcb, CoroutineScope coroutineScope, r0m.b<T> bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$futureListener = vd8;
            this.$jobWrapper = mcb;
            this.$this_launch = coroutineScope;
            this.$block = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$futureListener, this.$jobWrapper, this.$this_launch, this.$block, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                r0m.b<T> bVar = this.$block;
                CoroutineScope coroutineScope2 = this.$this_launch;
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.m99constructorimpl(bVar.a(new a(coroutineScope2)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                if (r0 != null) {
                    kg8.l("CoroutineScopeExt", 3, "launch: ", r0);
                }
                vd8<T> vd8 = this.$futureListener;
                if (vd8 != 0) {
                    mcb mcb = this.$jobWrapper;
                    if (Result.m105isFailureimpl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    vd8.c(new sd8(mcb, obj3, !CoroutineScopeKt.isActive(this.$this_launch)));
                }
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: CoroutineScopeExt.kt */
        /* loaded from: classes9.dex */
        public static final class a implements r0m.c {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CoroutineScope f3869a;

            public a(CoroutineScope coroutineScope) {
                this.f3869a = coroutineScope;
            }

            @Override // com.oplus.aiunit.vision.r0m.c
            public final boolean c(int i) {
                return true;
            }

            @Override // com.oplus.aiunit.vision.r0m.c
            public final boolean isCancelled() {
                return !CoroutineScopeKt.isActive(this.f3869a);
            }

            @Override // com.oplus.aiunit.vision.r0m.c
            public final void a(r0m.a aVar) {
            }
        }
    }

    /* compiled from: CoroutineScopeExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.taskscheduling.ext.CoroutineScopeExtKt$runNotOnUiThread$1", f = "CoroutineScopeExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final <T> Deferred<T> a(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, r0m.b<T> bVar, vd8<T> vd8) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        Intrinsics.checkNotNullParameter(coroutineStart, "start");
        Intrinsics.checkNotNullParameter(bVar, "block");
        mcb mcb = new mcb();
        Deferred<T> async = BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, new a(vd8, mcb, coroutineScope, bVar, null));
        synchronized (mcb.f7118a) {
            mcb.b = async;
            mcb.f7118a.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        return async;
    }

    public static final <T> Job c(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, r0m.b<T> bVar, vd8<T> vd8) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        Intrinsics.checkNotNullParameter(coroutineStart, "start");
        Intrinsics.checkNotNullParameter(bVar, "block");
        mcb mcb = new mcb();
        Job launch = BuildersKt.launch(coroutineScope, coroutineContext, coroutineStart, new b(vd8, mcb, coroutineScope, bVar, null));
        synchronized (mcb.f7118a) {
            mcb.b = launch;
            mcb.f7118a.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        return launch;
    }

    public static /* synthetic */ void d(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineStart coroutineStart, r0m.b bVar, vd8 vd8, int i) {
        CoroutineContext coroutineContext = coroutineDispatcher;
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if ((i & 8) != 0) {
            vd8 = null;
        }
        c(coroutineScope, coroutineContext, coroutineStart, bVar, vd8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001a, code lost:
        if (r0.isCurrentThread() == true) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e(kotlinx.coroutines.CoroutineScope r8, kotlinx.coroutines.CoroutineDispatcher r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "newCoroutineDispatchers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isCurrentThread()
            r1 = 1
            if (r0 != r1) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r1 = 0
        L_0x001e:
            if (r1 == 0) goto L_0x002f
            r4 = 0
            com.oplus.aiunit.vision.ew4$c r5 = new com.oplus.aiunit.vision.ew4$c
            r0 = 0
            r5.<init>(r10, r0)
            r6 = 2
            r7 = 0
            r2 = r8
            r3 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            goto L_0x0032
        L_0x002f:
            r10.invoke()
        L_0x0032:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ew4.e(kotlinx.coroutines.CoroutineScope, kotlinx.coroutines.CoroutineDispatcher, kotlin.jvm.functions.Function0):void");
    }
}
