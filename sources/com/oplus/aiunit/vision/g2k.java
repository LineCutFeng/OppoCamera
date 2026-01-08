package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SettingTrackHelper.kt */
/* loaded from: classes10.dex */
public final class g2k extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isConnect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g2k(boolean z) {
        super(1);
        this.$isConnect = z;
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
        singleTrack.putProperty("net_connect", this.$isConnect ? "1" : "0");
        singleTrack.save();
    }
}
