package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeneralSoftThresholdFilter.kt */
/* loaded from: classes7.dex */
public final class nv8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $finalThreshold;
    final /* synthetic */ r13<?> $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nv8(r13<?> r13, float f) {
        super(0);
        this.$response = r13;
        this.$finalThreshold = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        r13<?> r13 = this.$response;
        r13.d = qv8.a(r13.d, this.$finalThreshold);
    }
}
