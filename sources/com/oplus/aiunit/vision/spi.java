package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RemoteModelInfoManager.kt */
/* loaded from: classes8.dex */
public final class spi extends Lambda implements Function0<String> {
    final /* synthetic */ int $cloudMinAppVersion;
    final /* synthetic */ int $localAppVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public spi(int i, int i2) {
        super(0);
        this.$cloudMinAppVersion = i;
        this.$localAppVersion = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onSuccess, not available. cloudMinAppVersion=" + this.$cloudMinAppVersion + ", appVersion=" + this.$localAppVersion;
    }
}
