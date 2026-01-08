package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.qc4;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageNotificationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$3$1$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ic4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ qc4.d $toastData;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ic4(qc4.d dVar, Activity activity, Continuation<? super ic4> continuation) {
        super(2, continuation);
        this.$toastData = dVar;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ic4(this.$toastData, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qc4.d dVar = this.$toastData;
            String str = dVar.f8920a;
            if (str != null) {
                kim.j(this.$activity, dVar.b, str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ic4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
