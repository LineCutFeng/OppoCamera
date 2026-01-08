package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxRenderingManager.kt */
/* loaded from: classes8.dex */
public final class u34 extends Lambda implements Function0<String> {
    final /* synthetic */ zri $contentTarget;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u34(zri zri) {
        super(0);
        this.$contentTarget = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        zri zri = this.$contentTarget;
        return "[rebuildMaskContent] createRenderTarget failed for " + zri;
    }
}
