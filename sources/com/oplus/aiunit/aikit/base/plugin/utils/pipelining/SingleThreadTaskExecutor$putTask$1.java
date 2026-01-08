package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$putTask$1", f = "SingleThreadTaskExecutor.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SingleThreadTaskExecutor$putTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SingleThreadTaskExecutor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SingleThreadTaskExecutor$putTask$1(SingleThreadTaskExecutor singleThreadTaskExecutor, Continuation<? super SingleThreadTaskExecutor$putTask$1> continuation) {
        super(2, continuation);
        this.this$0 = singleThreadTaskExecutor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleThreadTaskExecutor$putTask$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Channel access$getTaskPendingChannel$p = SingleThreadTaskExecutor.access$getTaskPendingChannel$p(this.this$0);
            Unit unit = Unit.INSTANCE;
            this.label = 1;
            if (access$getTaskPendingChannel$p.send(unit, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SingleThreadTaskExecutor$putTask$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
