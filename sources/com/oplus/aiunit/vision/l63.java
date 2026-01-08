package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseTrackHelper.kt */
/* loaded from: classes9.dex */
public final class l63 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $hasMovableData;
    final /* synthetic */ String $operation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l63(boolean z, String str) {
        super(1);
        this.$hasMovableData = z;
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
        singleTrack.putProperty("cardcase_guid_type", this.$hasMovableData ? "1" : "0");
        singleTrack.putProperty("cardcase_guid_oper", this.$operation);
        singleTrack.save();
    }
}
