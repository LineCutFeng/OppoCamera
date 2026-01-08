package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nd4;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollagePopoutFinishTrackViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.track.CollagePopoutFinishTrackViewModel$doTrack$1", f = "CollagePopoutFinishTrackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class od4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ nd4.b $trackEntry;
    int label;
    final /* synthetic */ nd4 this$0;

    /* compiled from: CollagePopoutFinishTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ nd4.b $trackEntry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(nd4.b bVar) {
            super(1);
            this.$trackEntry = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
            singleTrack.putProperty("popout_type", Integer.valueOf(this.$trackEntry.f7558a));
            singleTrack.putProperty("popout_total_duration", Integer.valueOf(this.$trackEntry.b));
            singleTrack.putProperty("popout_service_duration", Integer.valueOf(this.$trackEntry.c));
            singleTrack.putProperty("popout_error_code", Integer.valueOf(this.$trackEntry.d));
            ln0.a(this.$trackEntry.e, singleTrack, "popout_hit_cache");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public od4(nd4 nd4, nd4.b bVar, Continuation<? super od4> continuation) {
        super(2, continuation);
        this.this$0 = nd4;
        this.$trackEntry = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new od4(this.this$0, this.$trackEntry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            nd4 nd4 = this.this$0;
            a aVar = new a(this.$trackEntry);
            nd4.getClass();
            ynm.c(kom.b, "2006028002", "2006028", null, false, aVar, 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((od4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
