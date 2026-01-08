package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CastTrackHelper.kt */
/* loaded from: classes9.dex */
public final class m83 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $autoExitCount;
    final /* synthetic */ int $changeToMirrorCount;
    final /* synthetic */ int $manualChangeToOContentCount;
    final /* synthetic */ int $manualExitCount;
    final /* synthetic */ int $mirrorChangeToOContentCount;
    final /* synthetic */ int $remoteControlPlaybackAddVolumeCount;
    final /* synthetic */ int $remoteControlPlaybackFastForwardCount;
    final /* synthetic */ int $remoteControlPlaybackFastRewindCount;
    final /* synthetic */ int $remoteControlPlaybackMinusVolumeCount;
    final /* synthetic */ int $remoteControlPlaybackPauseCount;
    final /* synthetic */ int $remoteControlPlaybackResumeCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m83(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        super(1);
        this.$changeToMirrorCount = i;
        this.$manualExitCount = i2;
        this.$autoExitCount = i3;
        this.$mirrorChangeToOContentCount = i4;
        this.$manualChangeToOContentCount = i5;
        this.$remoteControlPlaybackResumeCount = i6;
        this.$remoteControlPlaybackPauseCount = i7;
        this.$remoteControlPlaybackFastForwardCount = i8;
        this.$remoteControlPlaybackFastRewindCount = i9;
        this.$remoteControlPlaybackAddVolumeCount = i10;
        this.$remoteControlPlaybackMinusVolumeCount = i11;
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
        singleTrack.putProperty("o_content_change_to_mirror_count", Integer.valueOf(this.$changeToMirrorCount));
        singleTrack.putProperty("manul_exit_o_content_count", Integer.valueOf(this.$manualExitCount));
        singleTrack.putProperty("auto_exit_o_content_count", Integer.valueOf(this.$autoExitCount));
        singleTrack.putProperty("mirror_auto_change_to_o_content_count", Integer.valueOf(this.$mirrorChangeToOContentCount));
        singleTrack.putProperty("manul_change_to_o_content_count", Integer.valueOf(this.$manualChangeToOContentCount));
        singleTrack.putProperty("playback_resume_count", Integer.valueOf(this.$remoteControlPlaybackResumeCount));
        singleTrack.putProperty("playback_pause_count", Integer.valueOf(this.$remoteControlPlaybackPauseCount));
        singleTrack.putProperty("fast_forward_count", Integer.valueOf(this.$remoteControlPlaybackFastForwardCount));
        singleTrack.putProperty("fast_rewind_count", Integer.valueOf(this.$remoteControlPlaybackFastRewindCount));
        singleTrack.putProperty("add_volume_count", Integer.valueOf(this.$remoteControlPlaybackAddVolumeCount));
        ln0.a(this.$remoteControlPlaybackMinusVolumeCount, singleTrack, "minus_volume_count");
    }
}
