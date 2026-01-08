package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NetworkFloatingViewHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper$refreshNetworkFloatingView$1", f = "NetworkFloatingViewHelper.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class mid extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FloatingTipsView $networkFloatingView;
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $shouldShowFunc;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mid(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, FloatingTipsView floatingTipsView, Continuation<? super mid> continuation) {
        super(2, continuation);
        this.$shouldShowFunc = function1;
        this.$networkFloatingView = floatingTipsView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mid(this.$shouldShowFunc, this.$networkFloatingView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super Boolean>, Object> function1 = this.$shouldShowFunc;
            this.label = 1;
            obj = function1.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            this.$networkFloatingView.setVisibility(0);
        } else {
            this.$networkFloatingView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((mid) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
