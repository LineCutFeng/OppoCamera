package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class txm extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ ArrayList<zzm> $travelData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public txm(ArrayList<zzm> arrayList, long j) {
        super(0);
        this.$travelData = arrayList;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getNeedScanData, list size:");
        u4c.b(this.$travelData, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
