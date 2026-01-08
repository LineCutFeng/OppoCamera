package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class w78 extends Lambda implements Function0<String> {
    final /* synthetic */ IllegalArgumentException $exception;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w78(IllegalArgumentException illegalArgumentException) {
        super(0);
        this.$exception = illegalArgumentException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareLayerPipeline] prepareAlgoSource error exception = " + this.$exception.getMessage();
    }
}
