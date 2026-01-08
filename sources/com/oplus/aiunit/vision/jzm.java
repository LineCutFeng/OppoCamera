package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class jzm extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ List<String> $travelIdList;
    final /* synthetic */ HashMap<Integer, a0n> $travelItemMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jzm(List<String> list, HashMap<Integer, a0n> hashMap, long j) {
        super(0);
        this.$travelIdList = list;
        this.$travelItemMap = hashMap;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadTravelItems, original size:");
        nd5.a(this.$travelIdList, sb, ", travelItemMap size:");
        sb.append(this.$travelItemMap.size());
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
