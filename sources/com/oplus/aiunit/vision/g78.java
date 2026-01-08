package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class g78 extends Lambda implements Function0<String> {
    public static final g78 INSTANCE = new g78();

    public g78() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getPipelineInputFrame], hdrResource but display mode is sdr, clearHdr info";
    }
}
