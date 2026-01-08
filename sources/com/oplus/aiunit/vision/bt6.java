package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorSuperTextAdjustState.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.adjust.EditorSuperTextAdjustState$onAnimationFinished$1", f = "EditorSuperTextAdjustState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class bt6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ at6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bt6(at6 at6, Continuation<? super bt6> continuation) {
        super(2, continuation);
        this.this$0 = at6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bt6(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            dt6 dt6 = this.this$0.p;
            if (dt6 != null) {
                zd6 zd6 = dt6.p;
                if (!zd6.k && dt6.P == null) {
                    CorrectView correctView = new CorrectView(dt6.c);
                    correctView.setGestureAnimator(zd6.b.O);
                    correctView.setForceDarkAllowed(false);
                    correctView.setRestoreChangeListener(dt6);
                    dt6.P = correctView;
                    pil pil = dt6.B;
                    if (pil != null) {
                        correctView.setImagePack(new pil(pil.c()));
                        dt6.x(dt6.P, false, false);
                        ObjectAnimator b = ld6.b(dt6.P, true, 100, null, 0);
                        dt6.Q = b;
                        if (b != null) {
                            b.start();
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bt6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
