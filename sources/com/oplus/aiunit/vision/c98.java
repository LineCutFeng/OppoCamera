package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class c98 extends Lambda implements Function0<String> {
    final /* synthetic */ i88 $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c98(i88 i88) {
        super(0);
        this.$this_run = i88;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[saveDecodeFrameToGpuCache], sessionName = "), this.$this_run.b.f8285a, ",  save error, GpuFrame is null");
    }
}
