package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PictureEditTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$trackAiIDPhotoLoadingCancel$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class v8h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $fromCamera;
    final /* synthetic */ String $loadingTotalTime;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v8h(boolean z, String str, Continuation<? super v8h> continuation) {
        super(2, continuation);
        this.$fromCamera = z;
        this.$loadingTotalTime = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v8h(this.$fromCamera, this.$loadingTotalTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            kge<Integer> kge = c9h.f2690a;
            if (this.$fromCamera) {
                str = "1";
            } else {
                str = "2";
            }
            linkedHashMap.put("idphoto_sourcePath", str);
            linkedHashMap.put("idPhoto_enterEdit", "0");
            linkedHashMap.put("idphoto_loadingTime", this.$loadingTotalTime);
            c9h.a("aiidphoto_loading", linkedHashMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((v8h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
