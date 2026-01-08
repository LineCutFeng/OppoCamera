package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapMaskAlphaAnimator.kt */
/* loaded from: classes8.dex */
public final class p7c extends Lambda implements Function0<String> {
    final /* synthetic */ l7c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p7c(l7c l7c) {
        super(0);
        this.this$0 = l7c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("triggerMapMaskAnimator, duration:"), this.this$0.f6651a, " is invalid, return");
    }
}
