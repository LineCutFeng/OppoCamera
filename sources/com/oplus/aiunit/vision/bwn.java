package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$updateStyleItemProgress$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class bwn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $progress;
    final /* synthetic */ String $styleId;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bwn(g gVar, String str, int i, Continuation<? super bwn> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$styleId = str;
        this.$progress = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bwn(this.this$0, this.$styleId, this.$progress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        pun pun;
        pun pun2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            if (xpa == null || (pun2 = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
                pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            } else {
                pun = pun.a(pun2);
            }
            pun.b(WatermarkMasterUiBeanId.UPDATE_STYLE_ITEM_LOADING_PROGRESS);
            pun.o = this.$styleId;
            pun.s = (float) this.$progress;
            k8i<pun> k8i = this.this$0.l;
            if (k8i != null) {
                k8i.a(pun);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bwn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
