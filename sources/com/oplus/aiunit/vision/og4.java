package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageSolutionRatiosViewModel.kt */
/* loaded from: classes8.dex */
public final class og4 extends Lambda implements Function0<String> {
    final /* synthetic */ cg4 $ratioData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public og4(cg4 cg4) {
        super(0);
        this.$ratioData = cg4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRatioSelected: " + this.$ratioData.c;
    }
}
