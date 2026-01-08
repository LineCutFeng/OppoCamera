package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.qc4;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageNotificationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$1$1$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class fc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ CollageViewModel $collageViewModel;
    final /* synthetic */ Function1<String, Unit> $finishShelf;
    final /* synthetic */ qc4.a $loadingState;
    final /* synthetic */ qc4 $notificationViewModel;
    final /* synthetic */ Function1<Boolean, Unit> $onKeyCodeBackClicked;
    int label;
    final /* synthetic */ pc4 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fc4(pc4 pc4, Activity activity, CollageViewModel collageViewModel, qc4.a aVar, Function1<? super String, Unit> function1, qc4 qc4, Function1<? super Boolean, Unit> function12, Continuation<? super fc4> continuation) {
        super(2, continuation);
        this.this$0 = pc4;
        this.$activity = activity;
        this.$collageViewModel = collageViewModel;
        this.$loadingState = aVar;
        this.$finishShelf = function1;
        this.$notificationViewModel = qc4;
        this.$onKeyCodeBackClicked = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fc4(this.this$0, this.$activity, this.$collageViewModel, this.$loadingState, this.$finishShelf, this.$notificationViewModel, this.$onKeyCodeBackClicked, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<Boolean, Unit> function1 = this.$onKeyCodeBackClicked;
            a aVar = new Function0<Unit>(this.$notificationViewModel) { // from class: com.oplus.aiunit.vision.fc4.a
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    qc4 qc4 = (qc4) this.receiver;
                    qc4.g.setValue(Boolean.TRUE);
                    ((ec4) qc4.f8910a.j.getValue()).f3631a.setValue(Boolean.FALSE);
                }
            };
            this.label = 1;
            if (pc4.a(this.this$0, this.$activity, this.$collageViewModel, this.$loadingState, this.$finishShelf, this.$notificationViewModel.c.getValue(), function1, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
