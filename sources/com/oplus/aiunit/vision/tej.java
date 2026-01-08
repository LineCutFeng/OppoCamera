package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanTrackHelper.kt */
/* loaded from: classes9.dex */
public final class tej extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $type;
    final /* synthetic */ int $videoCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tej(int i, int i2, int i3) {
        super(1);
        this.$type = i;
        this.$count = i2;
        this.$videoCount = i3;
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
        singleTrack.putProperty("memories_scan_result", GalleryOpenProvider.STRING_TRUE);
        singleTrack.putProperty("type", String.valueOf(this.$type));
        singleTrack.putProperty("memories_total_count", String.valueOf(this.$count));
        singleTrack.putProperty("memories_video_count", String.valueOf(this.$videoCount));
        singleTrack.save();
    }
}
