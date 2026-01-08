package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuCShotActionRule.kt */
/* loaded from: classes8.dex */
public final class q3g extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasIntegrationUITransition;
    final /* synthetic */ boolean $isUnfoldedOnMultiDisplayDevice;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q3g(boolean z, boolean z2) {
        super(0);
        this.$hasIntegrationUITransition = z;
        this.$isUnfoldedOnMultiDisplayDevice = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[showContinuationTips] hasIntegrationUITransition=" + this.$hasIntegrationUITransition + ", isUnfoldedOnMultiDisplayDevice=" + this.$isUnfoldedOnMultiDisplayDevice;
    }
}
