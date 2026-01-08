package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PdfCreator.kt */
/* loaded from: classes8.dex */
public final class ive extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $count;
    final /* synthetic */ List<String> $imageInfoList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ive(List<String> list, int i) {
        super(1);
        this.$imageInfoList = list;
        this.$count = i;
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
        singleTrack.putProperty("image_info", CollectionsKt___CollectionsKt.joinToString$default(this.$imageInfoList, "-", null, null, 0, null, null, 62, null));
        ln0.a(this.$count, singleTrack, "image_count");
    }
}
