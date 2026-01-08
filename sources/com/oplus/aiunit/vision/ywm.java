package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelCoverScanner.kt */
/* loaded from: classes9.dex */
public final class ywm extends Lambda implements Function0<String> {
    final /* synthetic */ long $scanStartTime;
    final /* synthetic */ wwm $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ywm(long j, wwm wwm) {
        super(0);
        this.$scanStartTime = j;
        this.$this_runCatching = wwm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scanData, cover scan const time:");
        long j = this.$scanStartTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", coverTotalCount:");
        sb.append(this.$this_runCatching.c);
        return sb.toString();
    }
}
