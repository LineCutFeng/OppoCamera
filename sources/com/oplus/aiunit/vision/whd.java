package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkInterceptor.kt */
/* loaded from: classes8.dex */
public final class whd extends Lambda implements Function0<String> {
    final /* synthetic */ NetworkMonitor.ConnectType $connectType;
    final /* synthetic */ boolean $isValidated;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public whd(NetworkMonitor.ConnectType connectType, boolean z) {
        super(0);
        this.$connectType = connectType;
        this.$isValidated = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onNetworkChange] connectType: " + this.$connectType + ", isValidated: " + this.$isValidated;
    }
}
