package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class yu3 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $describe;
    final /* synthetic */ Integer $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yu3(String str, Integer num) {
        super(1);
        this.$describe = str;
        this.$size = num;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        singleTrack.putProperty("describe", this.$describe);
        singleTrack.putProperty(GalleryOpenProvider.COLUMN_COUNT, this.$size);
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        singleTrack.putProperty(FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, CloudSyncTrackHelper.g(System.currentTimeMillis()));
        singleTrack.save();
    }
}
