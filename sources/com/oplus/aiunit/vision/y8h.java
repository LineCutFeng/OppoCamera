package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PictureEditTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$trackGroupPhotoExpressionAction$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPictureEditTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PictureEditTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/common/PictureEditTrackHelper$trackGroupPhotoExpressionAction$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,687:1\n215#2,2:688\n*S KotlinDebug\n*F\n+ 1 PictureEditTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/common/PictureEditTrackHelper$trackGroupPhotoExpressionAction$1\n*L\n493#1:688,2\n*E\n"})
/* loaded from: classes10.dex */
public final class y8h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ExtraMap $map;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y8h(ExtraMap extraMap, Continuation<? super y8h> continuation) {
        super(2, continuation);
        this.$map = extraMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y8h(this.$map, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SingleTrack c = ynm.c(kom.b, "2006025030", "2006025", null, false, null, 28);
            for (Map.Entry<String, Object> entry : this.$map.entrySet()) {
                c.putProperty(entry.getKey(), entry.getValue());
            }
            c.save();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y8h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
