package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class x68 extends Lambda implements Function0<String> {
    final /* synthetic */ int $requestCode;
    final /* synthetic */ n68 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x68(n68 n68, int i) {
        super(0);
        this.this$0 = n68;
        this.$requestCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getInputFrameFromDecoder], isStopped = " + this.this$0.j + ", requestCode = " + this.$requestCode;
    }
}
