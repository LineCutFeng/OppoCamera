package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AdjustVM.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM$release$1", f = "AdjustVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class tv extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AdjustVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tv(AdjustVM adjustVM, Continuation<? super tv> continuation) {
        super(2, continuation);
        this.this$0 = adjustVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tv(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            opa opa = (opa) this.this$0.l.getValue();
            if (opa != null) {
                opa.release();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tv) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
