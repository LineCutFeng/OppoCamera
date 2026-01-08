package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class u68 extends Lambda implements Function0<String> {
    final /* synthetic */ n68 $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u68(n68 n68) {
        super(0);
        this.$this_run = n68;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[doAssemblePipeline], sessionName = "), this.$this_run.b.f8285a, ", failed, layerPipeline1 is null.");
    }
}
