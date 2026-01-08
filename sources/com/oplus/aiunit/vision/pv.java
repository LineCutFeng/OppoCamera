package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: AdjustVM.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM$initData$1", f = "AdjustVM.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class pv extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AdjustVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pv(AdjustVM adjustVM, Continuation<? super pv> continuation) {
        super(2, continuation);
        this.this$0 = adjustVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pv(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AdjustVM adjustVM = this.this$0;
            Lazy<String> lazy = AdjustVM.n;
            adjustVM.getClass();
            Flow flowOn = FlowKt.flowOn(FlowKt.callbackFlow(new ov(adjustVM, null)), tfj.e(Dispatchers.INSTANCE));
            this.label = 1;
            if (FlowKt.single(flowOn, this) == coroutine_suspended) {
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
        return ((pv) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
