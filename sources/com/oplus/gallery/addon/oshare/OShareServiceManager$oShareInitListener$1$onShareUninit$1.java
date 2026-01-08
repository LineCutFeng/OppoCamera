package com.oplus.gallery.addon.oshare;

import com.oplus.aiunit.vision.q8j;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.oshare.IOplusOshareCallback;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OShareServiceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.addon.oshare.OShareServiceManager$oShareInitListener$1$onShareUninit$1", f = "OShareServiceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class OShareServiceManager$oShareInitListener$1$onShareUninit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OShareServiceManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OShareServiceManager$oShareInitListener$1$onShareUninit$1(OShareServiceManager oShareServiceManager, Continuation<? super OShareServiceManager$oShareInitListener$1$onShareUninit$1> continuation) {
        super(2, continuation);
        this.this$0 = oShareServiceManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OShareServiceManager$oShareInitListener$1$onShareUninit$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            q8j.e("OShareServiceManager", "[onShareUninit]");
            this.this$0.isInitiated = false;
            this.this$0.oShareServiceUtil.unregisterCallback((IOplusOshareCallback) this.this$0.oShareCallback);
            OShareServiceManager.ICallback callback = this.this$0.getCallback();
            if (callback != null) {
                callback.onShareUninit();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OShareServiceManager$oShareInitListener$1$onShareUninit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
