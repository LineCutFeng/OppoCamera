package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* compiled from: SlimmingTaskManager.kt */
/* loaded from: classes9.dex */
public final class pvk {
    public static Job b;

    /* renamed from: a  reason: collision with root package name */
    public static final pvk f8712a = new pvk();
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);

    /* compiled from: SlimmingTaskManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.slimming.SlimmingTaskManager$forceStartSlimming$1$1", f = "SlimmingTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: SlimmingTaskManager.kt */
        /* renamed from: com.oplus.aiunit.vision.pvk$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0403a extends Lambda implements Function1<Integer, Boolean> {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ Context $context;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0403a(CoroutineScope coroutineScope, Context context) {
                super(1);
                this.$$this$launch = coroutineScope;
                this.$context = context;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Boolean invoke(int i) {
                CoroutineScopeKt.ensureActive(this.$$this$launch);
                if (i >= ht8.b().j || !au3.d().p()) {
                    return Boolean.FALSE;
                }
                if (rvk.b(this.$context) || bi8.p()) {
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$context, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                kg8.w("SlimmingTaskManager", 3, "forceStartSlimming run.");
                try {
                    int i = ht8.b().i;
                    Context context = this.$context;
                    rvk.f(context, i, new C0403a(coroutineScope, context));
                } catch (CancellationException e) {
                    kg8.l("SlimmingTaskManager", 3, "forceStartSlimming, cancel task, e=" + e, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SlimmingTaskManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    @WorkerThread
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this) {
            kg8.b("SlimmingTaskManager", 3, "forceStartSlimming, start.");
            Job job = b;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            b = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, (ExecutorCoroutineDispatcher) c.getValue(), null, new a(context, null), 2, null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
