package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class qi5 extends Lambda implements Function0<String> {
    final /* synthetic */ y55<Object> $newDataSet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qi5(y55<Object> y55) {
        super(0);
        this.$newDataSet = y55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calcDiffEvents] version not change , calcDiffEventsNotDirty , version : " + this.$newDataSet.f12411a;
    }
}
