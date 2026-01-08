package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageNotificationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$6$1$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class lc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NotificationAction $action;
    int label;
    final /* synthetic */ pc4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lc4(pc4 pc4, NotificationAction notificationAction, Continuation<? super lc4> continuation) {
        super(2, continuation);
        this.this$0 = pc4;
        this.$action = notificationAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lc4(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            dk8 dk8 = this.this$0.f8427a;
            if (dk8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationDisplayManager");
                dk8 = null;
            }
            dk8.e(this.$action);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
