package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CastTrackHelper.kt */
/* loaded from: classes9.dex */
public final class l83 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $errorMsg;
    final /* synthetic */ String $errorType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l83(String str, String str2) {
        super(1);
        this.$errorType = str;
        this.$errorMsg = str2;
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
        singleTrack.putProperty(ProgressHelper.ERROR_TYPE, this.$errorType);
        singleTrack.putProperty("error_msg", this.$errorMsg);
        singleTrack.save();
    }
}
