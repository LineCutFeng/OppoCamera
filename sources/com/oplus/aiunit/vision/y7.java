package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* compiled from: AIBestTakeVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM$notifyManualFaceContent$3", f = "AIBestTakeVM.kt", i = {}, l = {GalleryProvider.VERSION_1524}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class y7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y7(u6 u6Var, Continuation<? super y7> continuation) {
        super(2, continuation);
        this.this$0 = u6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        qlc qlc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(60000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.Z.b();
        Job job = this.this$0.H;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        u6 u6Var = this.this$0;
        u6Var.H = null;
        u6Var.x(AIBestTakeState.OPTIMIZING_FAIL_TIMEOUT);
        xpa xpa = this.this$0.c;
        if (!(xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null)) {
            n6.c(0, 250, qlc, "optimizing request timeout gallery");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
