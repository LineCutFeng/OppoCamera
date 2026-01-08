package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeoUpdateJob.kt */
/* loaded from: classes8.dex */
public final class ax8 extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ int $unsolvedGpsCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ax8(int i, long j) {
        super(0);
        this.$unsolvedGpsCount = i;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[GeoUpdateJob] Queried ");
        sb.append(this.$unsolvedGpsCount);
        sb.append(" unsolved gps records, duration: ");
        return lh0.a(System.currentTimeMillis(), this.$startTime, sb, " ms");
    }
}
