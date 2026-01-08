package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class h78 extends Lambda implements Function0<String> {
    final /* synthetic */ n68 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h78(n68 n68) {
        super(0);
        this.this$0 = n68;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[getPipelineInputFrame], sessionName = "), this.this$0.b.f8285a, ", getInputFrameFromDecoder, decoderInputSourceFrame is null");
    }
}
