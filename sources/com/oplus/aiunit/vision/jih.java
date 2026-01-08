package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class jih extends Lambda implements Function0<String> {
    final /* synthetic */ na4 $menuContext;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jih(na4 na4) {
        super(0);
        this.$menuContext = na4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemState] entity=" + this.$menuContext.f7507a + ", disable for " + this.$menuContext.d;
    }
}
