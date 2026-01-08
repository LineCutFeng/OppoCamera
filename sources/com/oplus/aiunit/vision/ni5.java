package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class ni5 extends Lambda implements Function0<String> {
    final /* synthetic */ y55<Object> $oldDataSet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ni5(y55<Object> y55) {
        super(0);
        this.$oldDataSet = y55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calcDiffEvents] skip calc diff , cause oldDataSet not valid , oldDataSet : " + this.$oldDataSet;
    }
}
