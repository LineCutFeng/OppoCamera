package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class dym extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ List<String> $travelIdList;
    final /* synthetic */ Map<Integer, a0n> $travelItemMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dym(List<String> list, Map<Integer, a0n> map, long j) {
        super(0);
        this.$travelIdList = list;
        this.$travelItemMap = map;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadCoverItems, original size:");
        nd5.a(this.$travelIdList, sb, ", load cover size: ");
        q62.b(this.$travelItemMap, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
