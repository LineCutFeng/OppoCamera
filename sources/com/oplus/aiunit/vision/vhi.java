package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$notifySessionCreated$2", f = "RecoverPreviewManager.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class vhi extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vhi(RecoverPreviewManager recoverPreviewManager, Continuation<? super vhi> continuation) {
        super(2, continuation);
        this.this$0 = recoverPreviewManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        vhi vhi = new vhi(this.this$0, continuation);
        vhi.L$0 = obj;
        return vhi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecoverPreviewManager recoverPreviewManager = this.this$0;
            int i2 = recoverPreviewManager.f | 2;
            recoverPreviewManager.f = i2;
            Integer boxInt = Boxing.boxInt(i2);
            this.label = 1;
            if (((FlowCollector) this.L$0).emit(boxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((vhi) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
