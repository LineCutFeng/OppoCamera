package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class ojn extends Lambda implements Function0<Unit> {
    final /* synthetic */ opm $callback;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ojn(opm opm) {
        super(0);
        this.$callback = opm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        opm opm = this.$callback;
        if (opm != null) {
            opm.onError(1);
        }
    }
}
