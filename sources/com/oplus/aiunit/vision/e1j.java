package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class e1j extends Lambda implements Function0<String> {
    final /* synthetic */ l3j $series;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e1j(l3j l3j) {
        super(0);
        this.$series = l3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantSeriesData, seriesId:" + this.$series.f6604a + ", seriesName:" + this.$series.b;
    }
}
