package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class b1n extends Lambda implements Function0<String> {
    final /* synthetic */ long $scanStartTime;
    final /* synthetic */ p0n $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b1n(long j, p0n p0n) {
        super(0);
        this.$scanStartTime = j;
        this.$this_runCatching = p0n;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scanData, travel scan const time:");
        long j = this.$scanStartTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", scannedTotalCount:");
        sb.append(this.$this_runCatching.c);
        return sb.toString();
    }
}
