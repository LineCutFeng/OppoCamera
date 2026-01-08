package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaMetadataRetrieverUtils.kt */
/* loaded from: classes10.dex */
public final class dmc extends Lambda implements Function0<String> {
    final /* synthetic */ t4j $retrieverInfoData;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dmc(t4j t4j, long j) {
        super(0);
        this.$retrieverInfoData = t4j;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getRetrieverInfoData result = ");
        sb.append(this.$retrieverInfoData);
        sb.append(", cost time = ");
        return lh0.a(System.currentTimeMillis(), this.$time, sb, "ms");
    }
}
