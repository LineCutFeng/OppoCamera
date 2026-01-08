package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class np3 extends Lambda implements Function0<String> {
    final /* synthetic */ long $compressQualityCost;
    final /* synthetic */ long $compressQualityCost2;
    final /* synthetic */ long $compressResolutionCost;
    final /* synthetic */ long $startCompressResolutionTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public np3(long j, long j2, long j3, long j4) {
        super(0);
        this.$startCompressResolutionTime = j;
        this.$compressResolutionCost = j2;
        this.$compressQualityCost = j3;
        this.$compressQualityCost2 = j4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[generate] compress cost=");
        mu7.b(System.currentTimeMillis(), this.$startCompressResolutionTime, sb, ",compressResolutionCost=");
        sb.append(this.$compressResolutionCost);
        sb.append(", compressQualityCost=");
        sb.append(this.$compressQualityCost);
        sb.append(", compressQualityCost2=");
        sb.append(this.$compressQualityCost2);
        return sb.toString();
    }
}
