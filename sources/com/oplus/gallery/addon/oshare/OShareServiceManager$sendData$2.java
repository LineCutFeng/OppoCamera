package com.oplus.gallery.addon.oshare;

import android.content.Intent;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.q8j;
import com.oplus.oshare.OplusOshareDevice;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OShareServiceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.addon.oshare.OShareServiceManager$sendData$2", f = "OShareServiceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class OShareServiceManager$sendData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Intent $intent;
    int label;
    final /* synthetic */ OShareServiceManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OShareServiceManager$sendData$2(OShareServiceManager oShareServiceManager, Intent intent, Continuation<? super OShareServiceManager$sendData$2> continuation) {
        super(2, continuation);
        this.this$0 = oShareServiceManager;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OShareServiceManager$sendData$2(this.this$0, this.$intent, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "[sendData(OneTouch)] isInitiated = ");
            b.append(this.this$0.isInitiated);
            b.append(" , extras = ");
            b.append(this.$intent.getExtras());
            q8j.e("OShareServiceManager", b.toString());
            if (this.this$0.isInitiated) {
                this.this$0.oShareServiceUtil.sendData(this.$intent, new OplusOshareDevice());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OShareServiceManager$sendData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
