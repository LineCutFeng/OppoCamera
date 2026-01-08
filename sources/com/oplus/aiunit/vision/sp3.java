package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class sp3 extends Lambda implements Function0<String> {
    final /* synthetic */ long $requestTokenCost;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sp3(long j) {
        super(0);
        this.$requestTokenCost = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestCloud] requestToken success! requestTokenCost=" + this.$requestTokenCost;
    }
}
