package com.oplus.gallery.standard_lib.util.network;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NetworkMonitor.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ NetworkMonitor.c $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(NetworkMonitor.c cVar) {
        super(0);
        this.$it = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[networkChangedDataProcess] networkCapability: " + this.$it.b;
    }
}
