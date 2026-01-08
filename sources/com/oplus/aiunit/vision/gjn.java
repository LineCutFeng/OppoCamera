package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class gjn extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $saveResult;
    final /* synthetic */ rjn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gjn(rjn rjn, int i) {
        super(0);
        this.this$0 = rjn;
        this.$saveResult = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        opm opm = this.this$0.e;
        if (opm != null) {
            opm.onError(this.$saveResult);
        }
    }
}
