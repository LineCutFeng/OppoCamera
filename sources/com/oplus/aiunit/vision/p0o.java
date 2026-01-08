package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTrackHelper.kt */
/* loaded from: classes10.dex */
public final class p0o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $errorMsg;
    final /* synthetic */ int $errorType;
    final /* synthetic */ jsn $imageInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p0o(int i, String str, jsn jsn) {
        super(1);
        this.$errorType = i;
        this.$errorMsg = str;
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
        nwn nwn;
        WatermarkPattern watermarkPattern;
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty(ProgressHelper.ERROR_TYPE, Integer.valueOf(this.$errorType));
        singleTrack.putProperty("error_msg", this.$errorMsg);
        jsn jsn = this.$imageInfo;
        if (!(jsn == null || (nwn = jsn.b) == null || (watermarkPattern = nwn.f7819a) == null)) {
            singleTrack.putProperty("watermark_type", Integer.valueOf(watermarkPattern.ordinal()));
        }
        singleTrack.save();
    }
}
