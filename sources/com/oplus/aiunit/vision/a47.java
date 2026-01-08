package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateTrackHelper.kt */
/* loaded from: classes10.dex */
public final class a47 extends Lambda implements Function1<SingleTrack, Unit> {
    public static final a47 INSTANCE = new a47();

    public a47() {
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
        singleTrack.putProperty("img_wh", Long.valueOf(y37.b));
        singleTrack.putProperty("type", Integer.valueOf(y37.c));
        singleTrack.putProperty("seg_time", Integer.valueOf(y37.d));
        singleTrack.putProperty("cnt_p", Integer.valueOf(y37.e));
        singleTrack.putProperty("is_seg", Boolean.valueOf(y37.f));
        singleTrack.putProperty("flag_type", y37.g);
        singleTrack.putProperty("com_time", Integer.valueOf(y37.h));
        singleTrack.putProperty("is_client", Boolean.valueOf(y37.i));
        singleTrack.save();
        y37.c = 1;
        y37.f = false;
        y37.g = "";
        y37.h = 0;
        y37.k = 0;
        y37.i = false;
        if (y37.l) {
            y37.b = 0;
            y37.d = 0;
            y37.e = 0;
        }
    }
}
