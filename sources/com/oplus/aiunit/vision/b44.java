package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxRenderingManager.kt */
/* loaded from: classes8.dex */
public final class b44 extends Lambda implements Function0<String> {
    final /* synthetic */ zri $contentTarget;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b44(zri zri) {
        super(0);
        this.$contentTarget = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        zri zri = this.$contentTarget;
        return "[updateMaskBuffer] no renderingBuffer in " + zri + ", check coding?";
    }
}
