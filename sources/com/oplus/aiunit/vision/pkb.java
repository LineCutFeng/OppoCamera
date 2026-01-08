package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LaunchExitPopupTrackHelper.kt */
/* loaded from: classes9.dex */
public final class pkb extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $batchDeleteWaringOper;
    final /* synthetic */ String $batchDeleteWarning;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pkb(String str, String str2) {
        super(1);
        this.$batchDeleteWarning = str;
        this.$batchDeleteWaringOper = str2;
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
        singleTrack.putProperty("item_id", TrackHelper.VALUE_SOURCE_QQ_0);
        singleTrack.putProperty("batch_delete_warning", this.$batchDeleteWarning);
        String str = this.$batchDeleteWaringOper;
        if (!(str == null || str.length() == 0)) {
            singleTrack.putProperty("batch_delete_warning_oper", this.$batchDeleteWaringOper);
        }
        singleTrack.save();
    }
}
