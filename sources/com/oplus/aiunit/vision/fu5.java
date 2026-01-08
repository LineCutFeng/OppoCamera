package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.view.View;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DragAndDropAbilityImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.draganddrop.DragAndDropAbilityImpl$internalDragAndDrop$3", f = "DragAndDropAbilityImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class fu5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ClipData $clipData;
    final /* synthetic */ View.DragShadowBuilder $dragShadowBuilder;
    final /* synthetic */ boolean $isGlobal;
    final /* synthetic */ View $view;
    int label;
    final /* synthetic */ gu5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fu5(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, gu5 gu5, boolean z, Continuation<? super fu5> continuation) {
        super(2, continuation);
        this.$view = view;
        this.$clipData = clipData;
        this.$dragShadowBuilder = dragShadowBuilder;
        this.this$0 = gu5;
        this.$isGlobal = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fu5(this.$view, this.$clipData, this.$dragShadowBuilder, this.this$0, this.$isGlobal, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.$view;
            ClipData clipData = this.$clipData;
            View.DragShadowBuilder dragShadowBuilder = this.$dragShadowBuilder;
            gu5 gu5 = this.this$0;
            boolean z = this.$isGlobal;
            gu5.getClass();
            if (z) {
                i = 769;
            } else {
                i = 0;
            }
            view.startDragAndDrop(clipData, dragShadowBuilder, null, i);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fu5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
