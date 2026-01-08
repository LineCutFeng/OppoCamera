package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class qen extends Lambda implements Function0<String> {
    final /* synthetic */ oi9 $frameBuffer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qen(oi9 oi9) {
        super(0);
        this.$frameBuffer = oi9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        float s = this.$frameBuffer.c.c.s();
        return "[updateExportHdrSdrRatio] display hdrSdrRatio, hdrSdrRatio=" + s;
    }
}
