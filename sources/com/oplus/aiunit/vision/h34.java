package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPlaybackManager.kt */
/* loaded from: classes8.dex */
public final class h34 extends Lambda implements Function0<String> {
    final /* synthetic */ long $videoPts;
    final /* synthetic */ w24 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h34(long j, w24 w24) {
        super(0);
        this.$videoPts = j;
        this.this$0 = w24;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$videoPts;
        w24 w24 = this.this$0;
        ehm ehm = w24.m;
        long j2 = w24.q;
        StringBuilder sb = new StringBuilder("[updatePlaybackStatus][exporting] videoPts=");
        sb.append(j);
        sb.append(" timelineTotalDuration=");
        sb.append(ehm);
        return lp6.b(sb, " currentVideoFrameIndex=", j2);
    }
}
