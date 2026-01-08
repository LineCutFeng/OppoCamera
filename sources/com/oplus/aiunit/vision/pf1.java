package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoCorrectionTrackHelper.kt */
/* loaded from: classes10.dex */
public final class pf1 extends Lambda implements Function1<SingleTrack, Unit> {
    public static final pf1 INSTANCE = new pf1();

    public pf1() {
        super(1);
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
        singleTrack.putProperty("time", Long.valueOf(of1.b));
        singleTrack.putProperty("rotX", Integer.valueOf(of1.c));
        singleTrack.putProperty("rotY", Integer.valueOf(of1.d));
        ln0.a(of1.e, singleTrack, "rotZ");
        of1.b = 0;
        of1.c = 0;
        of1.d = 0;
        of1.e = 0;
    }
}
