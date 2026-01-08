package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionTrackHelper.kt */
/* loaded from: classes9.dex */
public final class b53 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isClickCancel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b53(boolean z) {
        super(1);
        this.$isClickCancel = z;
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
        int i = 1;
        singleTrack.putProperty("network", Integer.valueOf(NetworkMonitor.d() ? 1 : 2));
        if (!this.$isClickCancel) {
            i = 2;
        }
        ln0.a(i, singleTrack, "user_click_action");
    }
}
