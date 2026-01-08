package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleOperation.kt */
/* loaded from: classes10.dex */
public final class oli extends Lambda implements Function0<String> {
    final /* synthetic */ List<wli> $recycleOperationEntryList;
    final /* synthetic */ HashMap<String, Long> $resultMap;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oli(List<wli> list, HashMap<String, Long> hashMap, long j) {
        super(0);
        this.$recycleOperationEntryList = list;
        this.$resultMap = hashMap;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("restoreRecycledFiles:count=");
        nd5.a(this.$recycleOperationEntryList, sb, "->");
        sb.append(this.$resultMap.size());
        sb.append(",totalCost=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
