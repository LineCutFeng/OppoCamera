package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class ri5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $minProximityThreshold;
    final /* synthetic */ IntRange $newDataRange;
    final /* synthetic */ y55<Object> $newDataSet;
    final /* synthetic */ int $newIndexOfKey;
    final /* synthetic */ IntRange $oldDataRange;
    final /* synthetic */ y55<Object> $oldDataSet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ri5(y55<Object> y55, y55<Object> y552, int i, IntRange intRange, IntRange intRange2, int i2) {
        super(0);
        this.$oldDataSet = y55;
        this.$newDataSet = y552;
        this.$newIndexOfKey = i;
        this.$oldDataRange = intRange;
        this.$newDataRange = intRange2;
        this.$minProximityThreshold = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calcDiffEvents] version changed & key in intersect , calcDiffEvents1 , old version : " + this.$oldDataSet.f12411a + ", new version : " + this.$newDataSet.f12411a + " , newIndexOfKey : " + this.$newIndexOfKey + " , oldDataRange : " + this.$oldDataRange + " , newDataRange : " + this.$newDataRange + " , minProximityThreshold : " + this.$minProximityThreshold;
    }
}
