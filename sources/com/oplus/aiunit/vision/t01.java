package com.oplus.aiunit.vision;

import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppAbilityBrokerImpl.kt */
/* loaded from: classes7.dex */
public final class t01 extends Lambda implements Function0<String> {
    final /* synthetic */ AppAbilityBrokerImpl.AbilityRecord $abilityRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t01(AppAbilityBrokerImpl.AbilityRecord abilityRecord) {
        super(0);
        this.$abilityRecord = abilityRecord;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return Intrinsics.stringPlus("[doUnloadAbilityIfNeeded] unload end, abilityRecord: ", this.$abilityRecord);
    }
}
