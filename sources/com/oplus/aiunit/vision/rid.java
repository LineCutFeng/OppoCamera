package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NetworkMonitor.kt */
/* loaded from: classes10.dex */
public final class rid extends Lambda implements Function0<String> {
    final /* synthetic */ int $pollingCount;
    final /* synthetic */ long $pollingIntervalMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rid(int i, long j) {
        super(0);
        this.$pollingCount = i;
        this.$pollingIntervalMs = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startValidatedNetworkSwitchedListening, pollingCount: " + this.$pollingCount + ", intervalMs: " + this.$pollingIntervalMs;
    }
}
