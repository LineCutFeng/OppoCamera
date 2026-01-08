package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.k84;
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

/* compiled from: CollageEditFinishTrackViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.track.CollageEditFinishTrackViewModel$doTrack$1", f = "CollageEditFinishTrackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class l84 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ k84.b $resultEntry;
    int label;
    final /* synthetic */ k84 this$0;

    /* compiled from: CollageEditFinishTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ k84.b $resultEntry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(k84.b bVar) {
            super(1);
            this.$resultEntry = bVar;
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
            singleTrack.putProperty("entrance_type", Integer.valueOf(this.$resultEntry.f6208a));
            singleTrack.putProperty("solution_type", Integer.valueOf(this.$resultEntry.b));
            singleTrack.putProperty("solution", this.$resultEntry.c);
            singleTrack.putProperty(MapBundleKey.OfflineMapKey.OFFLINE_RATION, this.$resultEntry.d);
            singleTrack.putProperty("exit_type", Integer.valueOf(this.$resultEntry.e));
            singleTrack.putProperty("popout_count", Integer.valueOf(this.$resultEntry.f));
            singleTrack.putProperty("enable_popout_count", Integer.valueOf(this.$resultEntry.g));
            singleTrack.putProperty("asset_count", Integer.valueOf(this.$resultEntry.k));
            singleTrack.putProperty("import_duration", Integer.valueOf(this.$resultEntry.h));
            singleTrack.putProperty("export_duration", Integer.valueOf(this.$resultEntry.i));
            singleTrack.putProperty("collage_duration", Integer.valueOf(this.$resultEntry.j));
            singleTrack.putProperty("border_type", Integer.valueOf(this.$resultEntry.l));
            singleTrack.putProperty("playback_mode", this.$resultEntry.m);
            singleTrack.save();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l84(k84 k84, k84.b bVar, Continuation<? super l84> continuation) {
        super(2, continuation);
        this.this$0 = k84;
        this.$resultEntry = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l84(this.this$0, this.$resultEntry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            k84 k84 = this.this$0;
            a aVar = new a(this.$resultEntry);
            k84.getClass();
            ynm.c(kom.b, "2006028001", "2006028", null, false, aVar, 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l84) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
