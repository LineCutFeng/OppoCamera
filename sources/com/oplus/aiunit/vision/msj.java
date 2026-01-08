package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SelectionData.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.selection.base.SelectionData$selectItem$1$1", f = "SelectionData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class msj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ psj<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public msj(psj<Object> psj, int i, Continuation<? super msj> continuation) {
        super(2, continuation);
        this.this$0 = psj;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new msj(this.this$0, this.$position, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            for (gbe gbe : this.this$0.f8681a) {
                kg8.K("SelectionData", "selectItem, listener.onSelectionChange position:" + this.$position, null);
                gbe.a(this.this$0.b, this.$position, true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((msj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
