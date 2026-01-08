package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTrackHelper.kt */
/* loaded from: classes8.dex */
public final class ofm extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $eMode;
    final /* synthetic */ int $page;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ofm(int i, int i2) {
        super(1);
        this.$page = i;
        this.$eMode = i2;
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
        singleTrack.putProperty("page", Integer.valueOf(this.$page));
        ln0.a(this.$eMode, singleTrack, "e_mode");
    }
}
