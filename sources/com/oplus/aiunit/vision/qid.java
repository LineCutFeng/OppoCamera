package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NetworkMonitor.kt */
/* loaded from: classes10.dex */
public final class qid extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $t1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qid(Throwable th) {
        super(0);
        this.$t1 = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return hb5.b(this.$t1, new StringBuilder("jumpToWifiSetting fail: "));
    }
}
