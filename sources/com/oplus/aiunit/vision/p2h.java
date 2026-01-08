package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTrackViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoTrackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTrackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/track/PhotoTrackViewModel$trackScanEventInPhotoPage$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,407:1\n215#2,2:408\n*S KotlinDebug\n*F\n+ 1 PhotoTrackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/track/PhotoTrackViewModel$trackScanEventInPhotoPage$1\n*L\n274#1:408,2\n*E\n"})
/* loaded from: classes8.dex */
public final class p2h extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ ExtraMap $trackMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p2h(ExtraMap extraMap) {
        super(1);
        this.$trackMap = extraMap;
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
        for (Map.Entry<String, Object> entry : this.$trackMap.entrySet()) {
            singleTrack.putProperty(entry.getKey(), entry.getValue());
        }
        singleTrack.save();
    }
}
