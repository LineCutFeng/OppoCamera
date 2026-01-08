package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class pih extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $oliveFrameRate;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pih(Integer num) {
        super(0);
        this.$oliveFrameRate = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemStateForLivephoto] disable for frameRateLimit, frameRate=" + this.$oliveFrameRate;
    }
}
