package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: SlimmingTaskManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.slimming.SlimmingTaskManager$executeSlimming$1$1", f = "SlimmingTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ovk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Boolean> $allowContinue;
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: SlimmingTaskManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ Function0<Boolean> $allowContinue;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineScope coroutineScope, Function0<Boolean> function0) {
            super(1);
            this.$$this$launch = coroutineScope;
            this.$allowContinue = function0;
        }

        public final Boolean invoke(Integer num) {
            CoroutineScopeKt.ensureActive(this.$$this$launch);
            boolean z = false;
            if (au3.d().g(false, false) && au3.d().p() && this.$allowContinue.invoke().booleanValue()) {
                z = true;
            }
            kg8.w("SlimmingTaskManager", 3, "executeSlimming, allow = " + this.$allowContinue);
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ovk(Context context, Function0<Boolean> function0, Continuation<? super ovk> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$allowContinue = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ovk ovk = new ovk(this.$context, this.$allowContinue, continuation);
        ovk.L$0 = obj;
        return ovk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            kg8.w("SlimmingTaskManager", 3, "executeSlimming run.");
            try {
                rvk.f(this.$context, ht8.b().m, new a(coroutineScope, this.$allowContinue));
            } catch (CancellationException e) {
                kg8.l("SlimmingTaskManager", 3, "executeSlimming, cancel task, e=" + e, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ovk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
