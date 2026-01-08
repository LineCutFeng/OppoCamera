package com.oplus.gallery.photoeditor.track;

import com.oplus.aiunit.vision.fpd;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photoeditor.track.OLiveEditorTracker;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OLiveEditorTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.track.OLiveEditorTracker$trackOLivePlayEvent$1", f = "OLiveEditorTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OLiveEditorTracker.OLivePlayType $playType;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(OLiveEditorTracker.OLivePlayType oLivePlayType, Continuation<? super a> continuation) {
        super(2, continuation);
        this.$playType = oLivePlayType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.$playType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ExtraMap extraMap = new ExtraMap();
            extraMap.putInt("play_type", this.$playType.getType());
            OLiveEditorTracker.a("2006007075", null, new fpd(extraMap), 6);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
