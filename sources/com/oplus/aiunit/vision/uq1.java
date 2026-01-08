package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: BaseLayouter.kt */
/* loaded from: classes8.dex */
public final class uq1 extends Lambda implements Function0<String> {
    final /* synthetic */ IntRange $blockRange;
    final /* synthetic */ IntRange $itemRange;
    final /* synthetic */ IntRange $rowRange;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uq1(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        super(0);
        this.$blockRange = intRange;
        this.$rowRange = intRange2;
        this.$itemRange = intRange3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "printTimeNodeListInfo. blockRange=" + this.$blockRange + ", rowRange=" + this.$rowRange + ", itemRange=" + this.$itemRange;
    }
}
