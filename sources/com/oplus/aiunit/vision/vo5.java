package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpTableChangeObserver.kt */
/* loaded from: classes9.dex */
public final class vo5 extends Lambda implements Function0<String> {
    final /* synthetic */ float $batteryPercent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vo5(float f) {
        super(0);
        this.$batteryPercent = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isBatteryAllow, current battery percent: " + this.$batteryPercent;
    }
}
