package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingTrackHelper.kt */
/* loaded from: classes10.dex */
public final class b80 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ z70 $aiLightingTrackData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b80(z70 z70) {
        super(1);
        this.$aiLightingTrackData = z70;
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
        singleTrack.putProperty("is_save", Integer.valueOf(this.$aiLightingTrackData.f12869a));
        singleTrack.putProperty("width", Integer.valueOf(this.$aiLightingTrackData.b));
        singleTrack.putProperty("height", Integer.valueOf(this.$aiLightingTrackData.c));
        singleTrack.putProperty("lighting_type", Integer.valueOf(this.$aiLightingTrackData.d));
        singleTrack.putProperty("cost", Integer.valueOf(this.$aiLightingTrackData.e));
        singleTrack.putProperty(MapBundleKey.OfflineMapKey.OFFLINE_RATION, Integer.valueOf(this.$aiLightingTrackData.f));
        ln0.a(this.$aiLightingTrackData.g, singleTrack, "user_ratio");
    }
}
