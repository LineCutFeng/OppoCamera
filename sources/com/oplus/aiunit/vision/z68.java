package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class z68 extends Lambda implements Function0<String> {
    public static final z68 INSTANCE = new z68();

    public z68() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getInputFrameFromDecoder], hitting uploadToGpuFrameCache";
    }
}
