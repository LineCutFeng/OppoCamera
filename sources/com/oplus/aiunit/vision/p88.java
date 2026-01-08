package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class p88 extends Lambda implements Function0<String> {
    public static final p88 INSTANCE = new p88();

    public p88() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[hitGpuEffectRenderCacheAndReplace] sourceFrame is GpuFrame, but failed to find a GpuFrame cache.";
    }
}
