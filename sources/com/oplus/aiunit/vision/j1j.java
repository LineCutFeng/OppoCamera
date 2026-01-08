package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class j1j extends Lambda implements Function0<String> {
    final /* synthetic */ m3j $series;
    final /* synthetic */ String $seriesId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j1j(String str, m3j m3j) {
        super(0);
        this.$seriesId = str;
        this.$series = m3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isSeriesDataAllDownloaded] seriesId");
        sb.append(this.$seriesId);
        sb.append(", cornerIconId");
        uzi d = this.$series.d();
        return vdo.a(sb, d != null ? d.a() : null, " cornerMark data not all downloaded");
    }
}
