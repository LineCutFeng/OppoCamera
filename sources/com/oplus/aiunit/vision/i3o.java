package com.oplus.aiunit.vision;

import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetTrackHelper.kt */
/* loaded from: classes11.dex */
public final class i3o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $previousMode;
    final /* synthetic */ int $selectedMode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i3o(int i, int i2) {
        super(1);
        this.$previousMode = i;
        this.$selectedMode = i2;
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
        singleTrack.putProperty("type", this.$previousMode == 0 ? "mode_new" : "mode_change");
        int i = this.$selectedMode;
        singleTrack.putProperty(RequestParamConstant.RSP_KEY_MODE, i != 1 ? i != 2 ? "" : "customed" : "feeded");
        singleTrack.save();
    }
}
