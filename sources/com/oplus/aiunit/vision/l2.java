package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class l2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $autoOptimizingSize;
    final /* synthetic */ int $maxBgOptimizingSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l2(int i, int i2) {
        super(0);
        this.$autoOptimizingSize = i;
        this.$maxBgOptimizingSize = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initialize, autoOptimizingSize:" + this.$autoOptimizingSize + " maxBgOptimizingSize:" + this.$maxBgOptimizingSize;
    }
}
