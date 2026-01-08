package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTrackHelper.kt */
/* loaded from: classes10.dex */
public final class g0o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ WatermarkTextSize $fontSize;
    final /* synthetic */ int $isShowCustomText;
    final /* synthetic */ int $isShowDeviceModel;
    final /* synthetic */ int $isShowLocation;
    final /* synthetic */ int $isShowTime;
    final /* synthetic */ int $operationType;
    final /* synthetic */ WatermarkPosition $position;
    final /* synthetic */ int $resultType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0o(int i, int i2, int i3, int i4, int i5, int i6, WatermarkTextSize watermarkTextSize, WatermarkPosition watermarkPosition) {
        super(1);
        this.$resultType = i;
        this.$operationType = i2;
        this.$isShowCustomText = i3;
        this.$isShowDeviceModel = i4;
        this.$isShowLocation = i5;
        this.$isShowTime = i6;
        this.$fontSize = watermarkTextSize;
        this.$position = watermarkPosition;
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
        singleTrack.putProperty("result_type", Integer.valueOf(this.$resultType));
        singleTrack.putProperty("operation_type", Integer.valueOf(this.$operationType));
        singleTrack.putProperty("watermark_type", 0);
        singleTrack.putProperty("is_show_custom_text", Integer.valueOf(this.$isShowCustomText));
        singleTrack.putProperty("is_show_model", Integer.valueOf(this.$isShowDeviceModel));
        singleTrack.putProperty("is_show_location", Integer.valueOf(this.$isShowLocation));
        singleTrack.putProperty("is_show_time", Integer.valueOf(this.$isShowTime));
        singleTrack.putProperty("font_size", this.$fontSize);
        singleTrack.putProperty("position", this.$position);
        singleTrack.save();
    }
}
