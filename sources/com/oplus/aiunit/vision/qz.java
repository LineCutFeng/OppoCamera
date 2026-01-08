package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionTrackHelper.kt */
/* loaded from: classes10.dex */
public final class qz extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $exitType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qz(int i) {
        super(1);
        this.$exitType = i;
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
        singleTrack.putProperty("is_save", Integer.valueOf(this.$exitType));
        singleTrack.putProperty("width", Integer.valueOf(epc.f3792a));
        singleTrack.putProperty("height", Integer.valueOf(epc.b));
        singleTrack.putProperty("filterKey", epc.c);
        singleTrack.putProperty("filter", epc.d);
        singleTrack.putProperty("aspect", epc.e);
        singleTrack.putProperty("time", Long.valueOf(epc.g));
        singleTrack.putProperty("rotX", Integer.valueOf(epc.h));
        singleTrack.putProperty("rotY", Integer.valueOf(epc.i));
        ln0.a(epc.j, singleTrack, "rotZ");
        epc.f3792a = 0;
        epc.b = 0;
        epc.c = "";
        epc.d = "";
        epc.e = "";
        epc.g = 0;
        epc.h = 0;
        epc.i = 0;
        epc.j = 0;
    }
}
