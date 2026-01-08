package com.oplus.aiunit.vision;

import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppAbilityManager.kt */
/* loaded from: classes9.dex */
public final class v01 extends Lambda implements Function0<AppAbilityBrokerImpl> {
    public static final v01 INSTANCE = new v01();

    public v01() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final AppAbilityBrokerImpl invoke() {
        return new AppAbilityBrokerImpl();
    }
}
