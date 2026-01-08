package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateTrackHelper.kt */
/* loaded from: classes10.dex */
public final class z37 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isSave;
    final /* synthetic */ int $recommendType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z37(boolean z, int i) {
        super(1);
        this.$isSave = z;
        this.$recommendType = i;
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
        singleTrack.putProperty("is_save", Boolean.valueOf(this.$isSave));
        singleTrack.putProperty("cnt_com", Integer.valueOf(y37.j));
        singleTrack.putProperty("is_str_clk", Boolean.valueOf(y37.m));
        Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable<? extends Comparable>) y37.n);
        singleTrack.putProperty("cnt_str", Integer.valueOf(num != null ? num.intValue() : 0));
        singleTrack.putProperty("rec_type", Integer.valueOf(this.$recommendType));
        singleTrack.putProperty("is_quick", Boolean.valueOf(y37.o));
        ln0.a(y37.p, singleTrack, "cnt_extra");
        y37.b = 0;
        y37.d = 0;
        y37.e = 0;
        y37.c = 1;
        y37.f = false;
        y37.g = "";
        y37.h = 0;
        y37.k = 0;
        y37.i = false;
        y37.f12385a = null;
        y37.j = 0;
        y37.m = false;
        y37.n = new ArrayList();
        y37.o = false;
        y37.p = 0;
    }
}
