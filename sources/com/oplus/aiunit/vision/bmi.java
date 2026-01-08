package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleTrackHelper.kt */
/* loaded from: classes8.dex */
public final class bmi extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $deleteCount;
    final /* synthetic */ int $picCount;
    final /* synthetic */ int $videoCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bmi(int i, int i2, int i3) {
        super(1);
        this.$picCount = i;
        this.$videoCount = i2;
        this.$deleteCount = i3;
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
        singleTrack.putProperty("expire_is_trashed_image_count", Integer.valueOf(this.$picCount));
        singleTrack.putProperty("expire_is_trashed_video_count", Integer.valueOf(this.$videoCount));
        singleTrack.putProperty("expire_is_trashed_total_count", Integer.valueOf(this.$videoCount + this.$picCount));
        singleTrack.putProperty("expire_is_trashed_delete_count", Integer.valueOf(this.$deleteCount));
        kg8.e("RecycleTrackHelper", "trackDeleteMediaStoreExpiredFile, picCount = " + this.$picCount + ", videoCount = " + this.$videoCount + ", deleteCount = " + this.$deleteCount, null);
        singleTrack.save();
    }
}
