package com.oplus.aiunit.vision;

import android.app.Activity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ActivityInstanceManager.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.uikit.lifecycle.ActivityInstanceManager$finishActivityAndWait$3", f = "ActivityInstanceManager.kt", i = {0}, l = {144}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nActivityInstanceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityInstanceManager.kt\ncom/oplus/gallery/foundation/uikit/lifecycle/ActivityInstanceManager$finishActivityAndWait$3\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,143:1\n314#2,11:144\n*S KotlinDebug\n*F\n+ 1 ActivityInstanceManager.kt\ncom/oplus/gallery/foundation/uikit/lifecycle/ActivityInstanceManager$finishActivityAndWait$3\n*L\n111#1:144,11\n*E\n"})
/* loaded from: classes9.dex */
public final class lt extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Activity $toFinishActivity;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ mt<Activity> this$0;

    /* compiled from: ActivityInstanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ c $lifecycleListener;
        final /* synthetic */ mt<Activity> this$0;

        /* compiled from: ActivityInstanceManager.kt */
        /* renamed from: com.oplus.aiunit.vision.lt$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0316a extends Lambda implements Function0<String> {
            public static final C0316a INSTANCE = new C0316a();

            public C0316a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finishActivityAndWait] Operation cancelled";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, mt mtVar) {
            super(1);
            this.$lifecycleListener = cVar;
            this.this$0 = mtVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke(th);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            nt ntVar = nt.f7752a;
            nt.d(this.$lifecycleListener);
            kg8.H(this.this$0.c, 3, C0316a.INSTANCE);
        }
    }

    /* compiled from: ActivityInstanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Activity $toFinishActivity;
        final /* synthetic */ mt<Activity> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mt<Activity> mtVar, Activity activity) {
            super(0);
            this.this$0 = mtVar;
            this.$toFinishActivity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[finishActivityAndWait] Calling finish() on " + this.this$0.f7318a.getSimpleName() + ": " + this.$toFinishActivity;
        }
    }

    /* compiled from: ActivityInstanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends smb {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Activity f6906a;
        public final /* synthetic */ mt<Activity> b;
        public final /* synthetic */ CancellableContinuation<Boolean> c;

        /* compiled from: ActivityInstanceManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ mt<Activity> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(mt<Activity> mtVar, Activity activity) {
                super(0);
                this.this$0 = mtVar;
                this.$activity = activity;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finishActivityAndWait] " + this.this$0.f7318a.getSimpleName() + " destroyed: " + this.$activity;
            }
        }

        public c(Activity activity, mt mtVar, CancellableContinuationImpl cancellableContinuationImpl) {
            this.f6906a = activity;
            this.b = mtVar;
            this.c = cancellableContinuationImpl;
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void e(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity == this.f6906a) {
                mt<Activity> mtVar = this.b;
                kg8.c(mtVar.c, 3, new a(mtVar, activity));
                nt ntVar = nt.f7752a;
                nt.d(this);
                Result.Companion companion = Result.Companion;
                this.c.resumeWith(Result.m99constructorimpl(Boolean.TRUE));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lt(Activity activity, mt<Activity> mtVar, Continuation<? super lt> continuation) {
        super(2, continuation);
        this.$toFinishActivity = activity;
        this.this$0 = mtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        lt ltVar = new lt(this.$toFinishActivity, this.this$0, continuation);
        ltVar.L$0 = obj;
        return ltVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.$toFinishActivity;
            mt<Activity> mtVar = this.this$0;
            this.L$0 = (CoroutineScope) this.L$0;
            this.L$1 = activity;
            this.L$2 = mtVar;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            c cVar = new c(activity, mtVar, cancellableContinuationImpl);
            cancellableContinuationImpl.invokeOnCancellation(new a(cVar, mtVar));
            try {
                Result.Companion companion = Result.Companion;
                nt ntVar = nt.f7752a;
                nt.a(cVar);
                kg8.x(mtVar.c, 3, new b(mtVar, activity));
                activity.finish();
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
            if (r1 != null) {
                kg8.l(mtVar.c, 3, "[finishActivityAndWait] Error finishing activity", r1);
                nt ntVar2 = nt.f7752a;
                nt.d(cVar);
                cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(Boxing.boxBoolean(false)));
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            mt mtVar2 = (mt) this.L$2;
            Activity activity2 = (Activity) this.L$1;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((lt) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
