package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextTrackHelper.kt */
/* loaded from: classes8.dex */
public final class tjl extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isExit;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tjl(boolean z) {
        super(1);
        this.$isExit = z;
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
        singleTrack.putProperty("t_icon_action", this.$isExit ? "1" : "0");
        singleTrack.save();
    }
}
