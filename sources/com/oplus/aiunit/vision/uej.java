package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanTrackHelper.kt */
/* loaded from: classes9.dex */
public final class uej extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ long $curTime;
    final /* synthetic */ int $triggerType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uej(long j, int i) {
        super(1);
        this.$curTime = j;
        this.$triggerType = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        singleTrack.putProperty("scan_start_time", String.valueOf(this.$curTime));
        singleTrack.putProperty("scan_trigger_type", String.valueOf(this.$triggerType));
        singleTrack.save();
    }
}
