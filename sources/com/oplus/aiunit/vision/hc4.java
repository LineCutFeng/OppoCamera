package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qc4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.support.dialog.R$style;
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
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$2$1$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class hc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qc4.b $signal;
    int label;
    final /* synthetic */ pc4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hc4(qc4.b bVar, pc4 pc4, Continuation<? super hc4> continuation) {
        super(2, continuation);
        this.$signal = bVar;
        this.this$0 = pc4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hc4(this.$signal, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qc4.b bVar = this.$signal;
            if (bVar instanceof qc4.b.C0411b) {
                qc4.b.C0411b bVar2 = (qc4.b.C0411b) bVar;
                dk8 dk8 = this.this$0.f8427a;
                if (dk8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("notificationDisplayManager");
                    dk8 = null;
                }
                int b = d0m.b();
                int i = R$style.COUIAlertDialog_BottomWarning;
                int i2 = R$string.base_editor_text_abandon_current_modify;
                int i3 = R$string.common_cancel;
                int i4 = R$string.base_editor_text_abandon_amend;
                dk8.e(new NotificationAction.b(Integer.valueOf(i), Integer.valueOf(b), Integer.valueOf(i2), null, true, null, Integer.valueOf(i3), Integer.valueOf(i4), new oc4(bVar2), 40));
            } else {
                Intrinsics.areEqual(bVar, qc4.b.a.f8916a);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
