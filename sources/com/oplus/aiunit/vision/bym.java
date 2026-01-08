package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class bym extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ List<zzm> $travelData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bym(List<zzm> list, long j) {
        super(0);
        this.$travelData = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getTravelData, list size:");
        nd5.a(this.$travelData, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
