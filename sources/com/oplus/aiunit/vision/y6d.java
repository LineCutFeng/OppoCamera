package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicTrackHelper.kt */
/* loaded from: classes9.dex */
public final class y6d extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $addCount;
    final /* synthetic */ boolean $isManualUsed;
    final /* synthetic */ String $photoLabel;
    final /* synthetic */ int $removeCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y6d(String str, int i, int i2, boolean z) {
        super(1);
        this.$photoLabel = str;
        this.$addCount = i;
        this.$removeCount = i2;
        this.$isManualUsed = z;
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
        String str = this.$photoLabel;
        if (str != null) {
            singleTrack.putProperty("photo_label", str);
        }
        singleTrack.putProperty("region_click_add_count", Integer.valueOf(this.$addCount));
        singleTrack.putProperty("region_click_remove_count", Integer.valueOf(this.$removeCount));
        singleTrack.putProperty("is_manual_used", Boolean.valueOf(this.$isManualUsed));
        singleTrack.save();
    }
}
