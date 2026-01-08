package com.oplus.aiunit.vision;

import com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WidgetSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel$updateWidgetCode$1", f = "WidgetSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class e3o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ String $newWidgetCode;
    final /* synthetic */ String $oldWidgetCode;
    int label;
    final /* synthetic */ WidgetSetViewModel this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e3o(WidgetSetViewModel widgetSetViewModel, String str, String str2, Function1<? super Boolean, Unit> function1, Continuation<? super e3o> continuation) {
        super(2, continuation);
        this.this$0 = widgetSetViewModel;
        this.$newWidgetCode = str;
        this.$oldWidgetCode = str2;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e3o(this.this$0, this.$newWidgetCode, this.$oldWidgetCode, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            z2o C = this.this$0.C();
            String str = this.$newWidgetCode;
            String str2 = this.$oldWidgetCode;
            C.getClass();
            Intrinsics.checkNotNullParameter(str, "newWidgetCode");
            Intrinsics.checkNotNullParameter(str2, "oldWidgetCode");
            boolean u = e01.o().u(str, str2);
            this.$callback.invoke(Boxing.boxBoolean(u));
            if (u) {
                ynm.c(kom.b, "2006020001", "2006020", null, false, g3o.INSTANCE, 12);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e3o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
