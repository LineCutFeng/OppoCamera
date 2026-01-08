package com.oplus.aiunit.vision;

import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppAbilityBrokerImpl.kt */
/* loaded from: classes7.dex */
public final class s01 extends Lambda implements Function0<Unit> {
    final /* synthetic */ m3a $abilityInstance;
    final /* synthetic */ AppAbilityBrokerImpl.AbilityRecord $abilityRecord;
    final /* synthetic */ AppAbilityBrokerImpl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s01(m3a m3a, AppAbilityBrokerImpl appAbilityBrokerImpl, AppAbilityBrokerImpl.AbilityRecord abilityRecord) {
        super(0);
        this.$abilityInstance = m3a;
        this.this$0 = appAbilityBrokerImpl;
        this.$abilityRecord = abilityRecord;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$abilityInstance.s(this.this$0, this.$abilityRecord);
    }
}
