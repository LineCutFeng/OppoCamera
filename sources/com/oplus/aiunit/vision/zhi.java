package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$prepareWatermarkInfo$1", f = "RecoverPreviewManager.kt", i = {}, l = {CloudHttpStatusCode.HTTP_DATA_ERROR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class zhi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zhi(RecoverPreviewManager recoverPreviewManager, Continuation<? super zhi> continuation) {
        super(2, continuation);
        this.this$0 = recoverPreviewManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zhi(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecoverPreviewManager recoverPreviewManager = this.this$0;
            MutableSharedFlow<Integer> mutableSharedFlow = recoverPreviewManager.q;
            Integer boxInt = Boxing.boxInt(recoverPreviewManager.f);
            this.label = 1;
            if (mutableSharedFlow.emit(boxInt, this) == coroutine_suspended) {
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
        return ((zhi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
