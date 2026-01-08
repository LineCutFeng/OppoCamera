package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class pu3 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Map<String, String> $map;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pu3(Map<String, String> map) {
        super(1);
        this.$map = map;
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
        Map<String, String> map = this.$map;
        if (map == null) {
            map = MapsKt.emptyMap();
        }
        singleTrack.putProperties(map);
        singleTrack.save();
    }
}
