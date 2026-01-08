package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.constant.PictureDecodeTrackConstant$IsCameraPathPic;
import com.oplus.gallery.foundation.tracing.constant.PictureDecodeTrackConstant$PictureDecodeStatus;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureDecodeTrackHelper.kt */
/* loaded from: classes9.dex */
public final class r8h extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isCameraPathPic;
    final /* synthetic */ PictureDecodeTrackConstant$PictureDecodeStatus $status;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r8h(PictureDecodeTrackConstant$PictureDecodeStatus pictureDecodeTrackConstant$PictureDecodeStatus, boolean z) {
        super(1);
        this.$status = pictureDecodeTrackConstant$PictureDecodeStatus;
        this.$isCameraPathPic = z;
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
        singleTrack.putProperty("picture_decode_status", Integer.valueOf(this.$status.getValue()));
        singleTrack.putProperty("is_camera_path_pic", Integer.valueOf((this.$isCameraPathPic ? PictureDecodeTrackConstant$IsCameraPathPic.YES : PictureDecodeTrackConstant$IsCameraPathPic.NOT).getValue()));
        singleTrack.save();
    }
}
