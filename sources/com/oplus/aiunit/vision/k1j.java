package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class k1j extends Lambda implements Function0<String> {
    final /* synthetic */ m3j $series;
    final /* synthetic */ String $seriesId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k1j(String str, m3j m3j) {
        super(0);
        this.$seriesId = str;
        this.$series = m3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isSeriesDataAllDownloaded] seriesId");
        sb.append(this.$seriesId);
        sb.append(",typeButtonId");
        o3j c = this.$series.c();
        return vdo.a(sb, c != null ? c.d() : null, "  typeButton data not all downloaded");
    }
}
