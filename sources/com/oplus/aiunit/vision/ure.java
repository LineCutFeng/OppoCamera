package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ParallelDownloadCountStrategy.kt */
/* loaded from: classes7.dex */
public final class ure extends Lambda implements Function0<String> {
    final /* synthetic */ int $it;
    final /* synthetic */ float $temperature;
    final /* synthetic */ float $weightFactor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ure(int i, float f, float f2) {
        super(0);
        this.$it = i;
        this.$weightFactor = f;
        this.$temperature = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "tryAdjustParallelCountBySpeed, parallelCount = " + this.$it + ", weightFactor = " + this.$weightFactor + ", temperature = " + this.$temperature;
    }
}
