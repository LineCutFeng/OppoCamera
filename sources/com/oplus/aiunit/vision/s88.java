package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class s88 extends Lambda implements Function0<String> {
    final /* synthetic */ int $requestCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s88(int i) {
        super(0);
        this.$requestCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRenderPipelines] requestCode:" + this.$requestCode;
    }
}
