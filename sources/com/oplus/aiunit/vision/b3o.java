package com.oplus.aiunit.vision;

import com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: WidgetSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel$generateRecommendedDisplayListIfNeeded$2$1", f = "WidgetSetViewModel.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class b3o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ WidgetSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b3o(WidgetSetViewModel widgetSetViewModel, Continuation<? super b3o> continuation) {
        super(2, continuation);
        this.this$0 = widgetSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b3o(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(5000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (nt.c()) {
            kg8.e("WidgetSetViewModel", "generateRecommendedDisplayListIfNeeded skip for foreground", null);
        } else {
            this.this$0.C().getClass();
            e01.o().g();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b3o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
