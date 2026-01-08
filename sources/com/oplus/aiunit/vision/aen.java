package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class aen extends Lambda implements Function0<String> {
    final /* synthetic */ long $pts;
    final /* synthetic */ jen this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aen(jen jen, long j) {
        super(0);
        this.this$0 = jen;
        this.$pts = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ehm ehm = this.this$0.f.c;
        long j = this.$pts;
        return "[calculateProgress][exporting] exportConfigs.duration=" + ehm + " pts=" + j;
    }
}
