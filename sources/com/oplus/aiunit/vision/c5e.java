package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyCancel$1", f = "OliveVM.kt", i = {}, l = {2413}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class c5e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ie7 $callback;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c5e(h hVar, ie7 ie7, Continuation<? super c5e> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$callback = ie7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c5e(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        w3e w3e;
        OLiveSlowMotionState oLiveSlowMotionState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.this$0;
            this.label = 1;
            List<String> list = h.Q;
            xpa xpa = hVar.c;
            if (xpa != null) {
                w3e = (w3e) han.b(xpa, "OliveVM/UiState");
            } else {
                w3e = null;
            }
            if (w3e != null) {
                oLiveSlowMotionState = w3e.u;
            } else {
                oLiveSlowMotionState = null;
            }
            if (oLiveSlowMotionState != OLiveSlowMotionState.OPENING) {
                obj = Boxing.boxBoolean(true);
            } else {
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
                ge7 ge7 = new ge7(R$string.photoeditorpage_olive_slow_motion_cancel_dialog_title, null, new i4e(safeContinuation));
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", ge7);
                }
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        this.this$0.t.b(OLiveSlowMotionState.CLOSED);
        this.this$0.F();
        this.$callback.a(false, true);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c5e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
