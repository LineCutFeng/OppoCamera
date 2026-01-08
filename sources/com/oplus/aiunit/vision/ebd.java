package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MultiBrightenAreaStateMachine.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$setAndNotifyChannelStateChange$1", f = "MultiBrightenAreaStateMachine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ebd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ vma $expectedStateMachineState;
    final /* synthetic */ IBrightenSession.ChannelState $inChannelState;
    int label;
    final /* synthetic */ MultiBrightenAreaStateMachine this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ebd(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine, vma vma, IBrightenSession.ChannelState channelState, Continuation<? super ebd> continuation) {
        super(2, continuation);
        this.this$0 = multiBrightenAreaStateMachine;
        this.$expectedStateMachineState = vma;
        this.$inChannelState = channelState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ebd(this.this$0, this.$expectedStateMachineState, this.$inChannelState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("MultiBrightenAreaStateMachine.setAndNotifyChannelStateChange");
            if (Intrinsics.areEqual(this.this$0.c(), this.$expectedStateMachineState)) {
                MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.this$0;
                IBrightenSession.ChannelState channelState = this.$inChannelState;
                multiBrightenAreaStateMachine.j = channelState;
                multiBrightenAreaStateMachine.i.g(multiBrightenAreaStateMachine.f, channelState);
            } else {
                kg8.A("MultiBrightenAreaStateMachine", "setAndNotifyChannelStateChange current channel state is " + this.this$0.c() + ",expected is " + this.$expectedStateMachineState + ", ignore set channel state " + this.this$0.j);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ebd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
