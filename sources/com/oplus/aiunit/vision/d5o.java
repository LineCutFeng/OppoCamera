package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: WindowStateMachine.kt */
@DebugMetadata(c = "com.oplus.gallery.photopager.strategy.windowstrategy.WindowStateMachine$restoreExecutorIfNeed$1", f = "WindowStateMachine.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class d5o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $compactDuration;
    int label;
    final /* synthetic */ r4o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d5o(long j, r4o r4o, Continuation<? super d5o> continuation) {
        super(2, continuation);
        this.$compactDuration = j;
        this.this$0 = r4o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d5o(this.$compactDuration, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$compactDuration;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r4o r4o = this.this$0;
        if (!(r4o.d instanceof r4o.a)) {
            return Unit.INSTANCE;
        }
        r4o.d = new r4o.d();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d5o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
