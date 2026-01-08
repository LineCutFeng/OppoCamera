package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class i1j extends Lambda implements Function0<String> {
    final /* synthetic */ m3j $series;
    final /* synthetic */ String $seriesId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i1j(String str, m3j m3j) {
        super(0);
        this.$seriesId = str;
        this.$series = m3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isSeriesDataAllDownloaded] seriesId");
        sb.append(this.$seriesId);
        sb.append("  guidancePopId");
        e3j g = this.$series.g();
        return vdo.a(sb, g != null ? g.c() : null, " guidePopup data not all downloaded");
    }
}
