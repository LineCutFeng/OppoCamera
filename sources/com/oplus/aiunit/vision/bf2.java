package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenSessionManager.kt */
/* loaded from: classes9.dex */
public final class bf2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $customRate;
    final /* synthetic */ long $duration;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bf2(int i, long j) {
        super(0);
        this.$customRate = i;
        this.$duration = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[adjustEdrEnterRateTemporary] failed, for rate:" + this.$customRate + ", duration:" + this.$duration;
    }
}
