package com.oplus.gallery.addon.oshare;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.q8j;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.oshare.OplusOshareDevice;
import java.util.List;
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
@DebugMetadata(c = "com.oplus.gallery.addon.oshare.OShareServiceManager$oShareCallback$1$onDeviceChanged$1", f = "OShareServiceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class OShareServiceManager$oShareCallback$1$onDeviceChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<OplusOshareDevice> $deviceList;
    int label;
    final /* synthetic */ OShareServiceManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OShareServiceManager$oShareCallback$1$onDeviceChanged$1(List<OplusOshareDevice> list, OShareServiceManager oShareServiceManager, Continuation<? super OShareServiceManager$oShareCallback$1$onDeviceChanged$1> continuation) {
        super(2, continuation);
        this.$deviceList = list;
        this.this$0 = oShareServiceManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OShareServiceManager$oShareCallback$1$onDeviceChanged$1(this.$deviceList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "[onDeviceChanged] deviceList = ");
            b.append(this.$deviceList);
            q8j.e("OShareServiceManager", b.toString());
            OShareServiceManager.ICallback callback = this.this$0.getCallback();
            if (callback != null) {
                callback.onDeviceChanged(this.this$0.repackageDeviceInfo(this.$deviceList));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OShareServiceManager$oShareCallback$1$onDeviceChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
