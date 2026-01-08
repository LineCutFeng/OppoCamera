package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIRepairTrackHelper.kt */
/* loaded from: classes10.dex */
public final class tf extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ uf $info;
    final /* synthetic */ boolean $isSave;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tf(uf ufVar, boolean z) {
        super(1);
        this.$info = ufVar;
        this.$isSave = z;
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
        singleTrack.putProperty("img_wh", Long.valueOf(this.$info.b));
        singleTrack.putProperty("time", Long.valueOf(this.$info.d));
        singleTrack.putProperty("is_save", Boolean.valueOf(this.$isSave));
        singleTrack.putProperty("etype", Integer.valueOf(this.$info.f));
        ln0.a(this.$info.e, singleTrack, "type");
    }
}
