package com.oplus.aiunit.vision;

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
@DebugMetadata(c = "com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel$updateSuggestText$1", f = "AIAskViewModel.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class s0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $suggestText;
    int label;
    final /* synthetic */ AIAskViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AIAskViewModel aIAskViewModel, String str, Continuation<? super s0> continuation) {
        super(2, continuation);
        this.this$0 = aIAskViewModel;
        this.$suggestText = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s0(this.this$0, this.$suggestText, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<String> mutableSharedFlow = this.this$0.d;
            String str = this.$suggestText;
            this.label = 1;
            if (mutableSharedFlow.emit(str, this) == coroutine_suspended) {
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
        return ((s0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
