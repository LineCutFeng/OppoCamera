package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveBeanId;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SlowMotionImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.SlowMotionImpl$sendOpenging$1", f = "SlowMotionImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fyk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ryk $slowMotionResult;
    int label;
    final /* synthetic */ cyk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fyk(cyk cyk, ryk ryk, Continuation<? super fyk> continuation) {
        super(2, continuation);
        this.this$0 = cyk;
        this.$slowMotionResult = ryk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fyk(this.this$0, this.$slowMotionResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        w3e w3e;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            xpa xpa = this.this$0.b;
            if (!(xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null)) {
                cyk cyk = this.this$0;
                ryk ryk = this.$slowMotionResult;
                w3e.b(OliveBeanId.OLIVE_SLOW_MOTION);
                OLiveSlowMotionState oLiveSlowMotionState = OLiveSlowMotionState.OPENING;
                Intrinsics.checkNotNullParameter(oLiveSlowMotionState, "<set-?>");
                w3e.u = oLiveSlowMotionState;
                cyk.a(cyk, w3e, ryk);
                k8i<w3e> k8i = cyk.f3047a.h;
                if (k8i != null) {
                    k8i.a(w3e);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fyk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
