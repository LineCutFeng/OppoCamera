package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class q68 extends Lambda implements Function0<String> {
    public static final q68 INSTANCE = new q68();

    public q68() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doAssemblePipeline] failed, track source is empty.";
    }
}
