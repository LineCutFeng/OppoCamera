package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseTrackHelper.kt */
/* loaded from: classes9.dex */
public final class n63 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $operation;
    final /* synthetic */ int $selectedCount;
    final /* synthetic */ int $unselectedCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n63(int i, int i2, String str) {
        super(1);
        this.$selectedCount = i;
        this.$unselectedCount = i2;
        this.$operation = str;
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
        singleTrack.putProperty("cnt_selected", Integer.valueOf(this.$selectedCount));
        singleTrack.putProperty("cnt_unselected", Integer.valueOf(this.$unselectedCount));
        singleTrack.putProperty("opert_type", this.$operation);
        singleTrack.save();
    }
}
