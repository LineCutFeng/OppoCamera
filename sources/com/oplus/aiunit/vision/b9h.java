package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PictureEditTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$trackSuperTextPageClick$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class b9h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $value;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b9h(String str, Continuation<? super b9h> continuation) {
        super(2, continuation);
        this.$value = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b9h(this.$value, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            c9h.c.clear();
            HashMap<String, String> hashMap = c9h.b;
            hashMap.put("touch_event", this.$value);
            SingleTrack c = ynm.c(kom.b, "2006007060", "2006007", new DcsSingleTrackTemplate(), false, null, 24);
            c.putProperties(hashMap);
            c.save();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b9h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
