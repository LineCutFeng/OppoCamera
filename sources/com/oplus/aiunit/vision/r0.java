package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: AIAskViewModel.kt */
@DebugMetadata(c = "com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel$shareReference$1", f = "AIAskViewModel.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class r0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Reference $reference;
    int label;
    final /* synthetic */ AIAskViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AIAskViewModel aIAskViewModel, Reference reference, Continuation<? super r0> continuation) {
        super(2, continuation);
        this.this$0 = aIAskViewModel;
        this.$reference = reference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r0(this.this$0, this.$reference, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<Reference> mutableSharedFlow = this.this$0.g;
            Reference reference = this.$reference;
            this.label = 1;
            if (mutableSharedFlow.emit(reference, this) == coroutine_suspended) {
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
        return ((r0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
