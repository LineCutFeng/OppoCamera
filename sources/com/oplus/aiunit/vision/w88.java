package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class w88 extends Lambda implements Function0<String> {
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w88(i88 i88) {
        super(0);
        this.this$0 = i88;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[prepareAndCachePipelinesOutFrames], sessionName = "), this.this$0.b.f8285a, ", prepareFrame SINK_GET_BITMAP error, CpuFrame is null");
    }
}
