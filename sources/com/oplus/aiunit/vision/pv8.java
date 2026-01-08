package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeneralSoftThresholdFilter.kt */
/* loaded from: classes7.dex */
public final class pv8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $finalThreshold;
    final /* synthetic */ dvd $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pv8(dvd dvd, float f) {
        super(0);
        this.$response = dvd;
        this.$finalThreshold = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        dvd dvd = this.$response;
        dvd.d = qv8.a(dvd.d, this.$finalThreshold);
    }
}
