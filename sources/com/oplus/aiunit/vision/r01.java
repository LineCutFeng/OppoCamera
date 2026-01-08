package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppAbilityBrokerImpl.kt */
/* loaded from: classes7.dex */
public final class r01 extends Lambda implements Function0<String> {
    final /* synthetic */ AutoCloseable $abilityInstance;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r01(AutoCloseable autoCloseable) {
        super(0);
        this.$abilityInstance = autoCloseable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doFindAbilityProxy] domainInterfaceClass can't be proxied by " + this.$abilityInstance + ", check code logic!";
    }
}
