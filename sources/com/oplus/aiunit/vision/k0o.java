package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTrackHelper.kt */
/* loaded from: classes10.dex */
public final class k0o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $imageLabel;
    final /* synthetic */ int $operationType;
    final /* synthetic */ String $selectType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k0o(String str, String str2, int i) {
        super(1);
        this.$selectType = str;
        this.$imageLabel = str2;
        this.$operationType = i;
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
        singleTrack.putProperty("select_type", this.$selectType);
        String str = this.$imageLabel;
        if (str != null) {
            singleTrack.putProperty("image_label_id", str);
        }
        ln0.a(this.$operationType, singleTrack, "click_btn");
    }
}
