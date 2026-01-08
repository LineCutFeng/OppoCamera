package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class vi5 extends Lambda implements Function0<String> {
    final /* synthetic */ y55<Object> $newDataSet;
    final /* synthetic */ int $newIndexOfKey;
    final /* synthetic */ y55<Object> $oldDataSet;
    final /* synthetic */ boolean $shouldSkipDiff;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vi5(y55<Object> y55, y55<Object> y552, boolean z, int i) {
        super(0);
        this.$newDataSet = y55;
        this.$oldDataSet = y552;
        this.$shouldSkipDiff = z;
        this.$newIndexOfKey = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calcDiffEvents] skip calc diff , invalid case , newDataSet : " + this.$newDataSet + " , oldDataSet : " + this.$oldDataSet + " , shouldSkipDiff : " + this.$shouldSkipDiff + " , newIndexOfKey : " + this.$newIndexOfKey;
    }
}
