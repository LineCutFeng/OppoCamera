package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeneralSoftThresholdFilter.kt */
/* loaded from: classes7.dex */
public final class ov8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $finalThreshold;
    final /* synthetic */ acd $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ov8(acd acd, float f) {
        super(0);
        this.$response = acd;
        this.$finalThreshold = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d.iterator();
        this.$response.getClass();
        acd acd = this.$response;
        acd.d = qv8.a(acd.d, this.$finalThreshold);
    }
}
