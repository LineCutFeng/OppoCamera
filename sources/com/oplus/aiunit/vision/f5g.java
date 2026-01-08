package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class f5g extends Lambda implements Function0<String> {
    final /* synthetic */ NetworkMonitor.ConnectType $connectType;
    final /* synthetic */ boolean $isValidated;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f5g(NetworkMonitor.ConnectType connectType, boolean z) {
        super(0);
        this.$connectType = connectType;
        this.$isValidated = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onNetworkChanged] emit, connectType: " + this.$connectType + ", isValidated: " + this.$isValidated;
    }
}
