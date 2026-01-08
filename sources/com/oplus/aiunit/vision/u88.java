package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class u88 extends Lambda implements Function0<String> {
    public static final u88 INSTANCE = new u88();

    public u88() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[pipelinesRender] doRenderPipelines onFrameRenderFailed, renderedFrame is null";
    }
}
