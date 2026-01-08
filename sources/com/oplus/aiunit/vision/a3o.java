package com.oplus.aiunit.vision;

import com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WidgetSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel$addWidget$1", f = "WidgetSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class a3o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $widgetCode;
    int label;
    final /* synthetic */ WidgetSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a3o(WidgetSetViewModel widgetSetViewModel, String str, Continuation<? super a3o> continuation) {
        super(2, continuation);
        this.this$0 = widgetSetViewModel;
        this.$widgetCode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a3o(this.this$0, this.$widgetCode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            z2o C = this.this$0.C();
            String str = this.$widgetCode;
            C.getClass();
            Intrinsics.checkNotNullParameter(str, "widgetCode");
            if (e01.o().q(str)) {
                ynm.c(kom.b, "2006020001", "2006020", null, false, g3o.INSTANCE, 12);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a3o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
