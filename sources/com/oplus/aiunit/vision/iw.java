package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustBeanId;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AdjustmentVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentVM$updateAdjustmentUI$1", f = "AdjustmentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class iw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ kv $adjustUIBean;
    final /* synthetic */ int $order;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iw(kv kvVar, int i, a aVar, Continuation<? super iw> continuation) {
        super(2, continuation);
        this.$adjustUIBean = kvVar;
        this.$order = i;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new iw(this.$adjustUIBean, this.$order, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$adjustUIBean.a(AdjustBeanId.POST_UPDATE_ITEM_VIEW);
            kv kvVar = this.$adjustUIBean;
            kvVar.c = this.$order;
            k8i<kv> k8i = this.this$0.m;
            if (k8i != null) {
                k8i.a(kvVar);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((iw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
