package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoPageCastingManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.outputmanager.PhotoPageCastingManager$subscribeStatesFromViewModel$1", f = "PhotoPageCastingManager.kt", i = {}, l = {535}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xig extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ sig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xig(sig sig, Continuation<? super xig> continuation) {
        super(2, continuation);
        this.this$0 = sig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xig(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<jj5> mutableStateFlow = this.this$0.f9938a.H().f;
            sig.i iVar = this.this$0.w;
            this.label = 1;
            if (u38.b(mutableStateFlow, iVar, this) == coroutine_suspended) {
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
        return ((xig) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
