package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPlaybackManager.kt */
/* loaded from: classes8.dex */
public final class z24 extends Lambda implements Function0<String> {
    final /* synthetic */ ehm $audioPosition;
    final /* synthetic */ w24 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z24(w24 w24, ehm ehm) {
        super(0);
        this.this$0 = w24;
        this.$audioPosition = ehm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ehm a2 = this.this$0.l.a();
        ehm ehm = this.$audioPosition;
        return "[tryUpdateClock] sys:" + a2 + " audio:" + ehm;
    }
}
