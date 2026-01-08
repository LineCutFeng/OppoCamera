package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: HeyOafCast.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.oaf.HeyOafCast$onPlayerOperationActionHandle$streamPlay$1", f = "HeyOafCast.kt", i = {}, l = {1057}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class jy9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ hy9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jy9(hy9 hy9, Continuation<? super jy9> continuation) {
        super(2, continuation);
        this.this$0 = hy9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jy9(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.e("HeyOafCast", "seekFoolProofingJob launch", null);
            this.label = 1;
            if (DelayKt.delay(3000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kg8.e("HeyOafCast", "seekFoolProofingJob reset isTouchSeeking", null);
        this.this$0.u = false;
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jy9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
