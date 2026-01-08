package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class i78 extends Lambda implements Function0<String> {
    final /* synthetic */ nb8 $frameSource;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i78(nb8 nb8) {
        super(0);
        this.$frameSource = nb8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyAssemblePipeline] requestCode:" + this.$frameSource.d;
    }
}
