package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTrackHelper.kt */
/* loaded from: classes10.dex */
public final class e0o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ jsn $imageInfo;
    final /* synthetic */ int $operationType;
    final /* synthetic */ int $resultType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0o(int i, int i2, jsn jsn) {
        super(1);
        this.$resultType = i;
        this.$operationType = i2;
        this.$imageInfo = jsn;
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
        singleTrack.putProperty("result_type", Integer.valueOf(this.$resultType));
        singleTrack.putProperty("operation_type", Integer.valueOf(this.$operationType));
        ln0.a(this.$imageInfo.l() ? 1 : 2, singleTrack, "watermark_type");
    }
}
