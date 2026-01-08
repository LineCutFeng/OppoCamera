package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTrackHelper.kt */
/* loaded from: classes10.dex */
public final class m0o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ isn $imagePack;
    final /* synthetic */ int $operationType;
    final /* synthetic */ int $resultType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0o(int i, int i2, isn isn) {
        super(1);
        this.$resultType = i;
        this.$operationType = i2;
        this.$imagePack = isn;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        k4l k4l;
        SpringFestivalStyle springFestivalStyle;
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty("result_type", Integer.valueOf(this.$resultType));
        singleTrack.putProperty("operation_type", Integer.valueOf(this.$operationType));
        singleTrack.putProperty("watermark_type", 3);
        jsn jsn = this.$imagePack.e;
        singleTrack.putProperty("spring_style", (jsn == null || (k4l = jsn.h) == null || (springFestivalStyle = k4l.f6150a) == null) ? null : Integer.valueOf(springFestivalStyle.ordinal()));
        singleTrack.save();
    }
}
