package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class uqe extends Lambda implements Function0<String> {
    final /* synthetic */ IntRange $lastActiveRange;
    final /* synthetic */ IntRange $lastCacheRange;
    final /* synthetic */ int $totalCount;
    final /* synthetic */ IntRange $windowRange;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uqe(IntRange intRange, IntRange intRange2, IntRange intRange3, int i) {
        super(0);
        this.$windowRange = intRange;
        this.$lastActiveRange = intRange2;
        this.$lastCacheRange = intRange3;
        this.$totalCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateActiveAndCacheRangeIfNeed] skip updated , window range : " + this.$windowRange + ", last active range : " + this.$lastActiveRange + " , last cache range : " + this.$lastCacheRange + " , totalCount : " + this.$totalCount;
    }
}
