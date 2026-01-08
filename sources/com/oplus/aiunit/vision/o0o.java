package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTrackHelper.kt */
/* loaded from: classes10.dex */
public final class o0o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $logo;
    final /* synthetic */ WatermarkMasterStyle $style;
    final /* synthetic */ String $textSource;
    final /* synthetic */ int $watermarkColor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o0o(WatermarkMasterStyle watermarkMasterStyle, int i, String str, String str2) {
        super(1);
        this.$style = watermarkMasterStyle;
        this.$watermarkColor = i;
        this.$textSource = str;
        this.$logo = str2;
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
        singleTrack.putProperty("watermark_style_id", this.$style.getStyleId());
        singleTrack.putProperty("watermark_color", Integer.valueOf(this.$watermarkColor));
        singleTrack.putProperty("watermark_text_source", this.$textSource);
        singleTrack.putProperty("watermark_logo", this.$logo);
        singleTrack.save();
    }
}
