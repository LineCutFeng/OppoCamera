package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class s3 extends Lambda implements Function0<String> {
    final /* synthetic */ long $startQueryAndScanTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s3(long j) {
        super(0);
        this.$startQueryAndScanTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.$startQueryAndScanTime, new StringBuilder("[BestTakeTimeCosting] scanAndGroupNearbyImages, query and scanImage cost time:"));
    }
}
