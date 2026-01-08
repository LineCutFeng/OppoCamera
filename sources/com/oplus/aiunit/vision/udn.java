package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RefreshRateUpdater.kt */
/* loaded from: classes11.dex */
public final class udn extends Lambda implements Function0<String> {
    final /* synthetic */ int $targetRate;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public udn(int i) {
        super(0);
        this.$targetRate = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[setRefreshRate] current screen not support refreshRate ["), this.$targetRate, "], set failed.");
    }
}
