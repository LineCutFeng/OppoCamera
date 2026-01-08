package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class l1j extends Lambda implements Function0<String> {
    final /* synthetic */ m3j $series;
    final /* synthetic */ String $seriesId;
    final /* synthetic */ xzi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l1j(String str, xzi xzi, m3j m3j) {
        super(0);
        this.$seriesId = str;
        this.this$0 = xzi;
        this.$series = m3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isSeriesDataAllDownloaded] seriesId");
        sb.append(this.$seriesId);
        sb.append(", styleIds");
        xzi xzi = this.this$0;
        List<n3j> j = this.$series.j();
        xzi.getClass();
        sb.append(xzi.o(j));
        sb.append(" watermarkStyle data not all downloaded");
        return sb.toString();
    }
}
