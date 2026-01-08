package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisTrackHelper.kt */
/* loaded from: classes10.dex */
public final class f59 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Integer $errorCode;
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $operationCode;
    final /* synthetic */ PlayOrder $playOrder;
    final /* synthetic */ ClipRatio $ratio;
    final /* synthetic */ String $resolution;
    final /* synthetic */ float $speed;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f59(String str, ClipRatio clipRatio, float f, PlayOrder playOrder, String str2, Integer num, String str3) {
        super(1);
        this.$resolution = str;
        this.$ratio = clipRatio;
        this.$speed = f;
        this.$playOrder = playOrder;
        this.$operationCode = str2;
        this.$errorCode = num;
        this.$fileName = str3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        String str;
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty("param_resolution", this.$resolution);
        String str2 = "3";
        switch (e59.f3547a[this.$ratio.ordinal()]) {
            case 1:
                str = "1";
                break;
            case 2:
                str = "2";
                break;
            case 3:
                str = str2;
                break;
            case 4:
                str = "4";
                break;
            case 5:
                str = TrackHelper.VALUE_SOURCE_QQ_0;
                break;
            case 6:
                str = TrackHelper.VALUE_SOURCE_QQ_1;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        singleTrack.putProperty("param_ratio", str);
        singleTrack.putProperty("param_speed", Integer.valueOf((int) (this.$speed * ((float) 1000))));
        int i = e59.b[this.$playOrder.ordinal()];
        if (i == 1) {
            str2 = "1";
        } else if (i == 2) {
            str2 = "2";
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        singleTrack.putProperty("param_playmode", str2);
        singleTrack.putProperty("oper_result", this.$operationCode);
        if (Intrinsics.areEqual("0", this.$operationCode)) {
            singleTrack.putProperty("errr_code", String.valueOf(this.$errorCode));
            singleTrack.putProperty("gif_name", this.$fileName);
        }
        singleTrack.save();
    }
}
