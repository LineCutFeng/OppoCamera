package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpSearchSyncHelper.kt */
/* loaded from: classes9.dex */
public final class no5 extends Lambda implements Function0<String> {
    final /* synthetic */ float $batteryPercent;
    final /* synthetic */ boolean $isTemperatureAllow;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public no5(boolean z, float f) {
        super(0);
        this.$isTemperatureAllow = z;
        this.$batteryPercent = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isAllowToSyncDmp, isTemperatureAllow: " + this.$isTemperatureAllow + ", batteryPercent: " + this.$batteryPercent;
    }
}
