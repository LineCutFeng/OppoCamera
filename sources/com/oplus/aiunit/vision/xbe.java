package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OneTouchShareController.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$replyError$1", f = "OneTouchShareController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xbe extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Intent $errorIntent;
    int label;
    final /* synthetic */ OneTouchShareController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xbe(OneTouchShareController oneTouchShareController, Intent intent, Continuation<? super xbe> continuation) {
        super(2, continuation);
        this.this$0 = oneTouchShareController;
        this.$errorIntent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xbe(this.this$0, this.$errorIntent, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OShareServiceManager oShareServiceManager = this.this$0.g;
            if (oShareServiceManager != null) {
                oShareServiceManager.sendData(this.$errorIntent);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xbe) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
