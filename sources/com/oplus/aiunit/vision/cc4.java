package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageMenuFragmentTouchEventInterceptViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.intercept.CollageMenuFragmentTouchEventInterceptViewBinder$bind$1$1$1$1", f = "CollageMenuFragmentTouchEventInterceptViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class cc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ View $view;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cc4(View view, boolean z, Continuation<? super cc4> continuation) {
        super(2, continuation);
        this.$view = view;
        this.$it = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cc4(this.$view, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.$view;
            if (this.$it) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
