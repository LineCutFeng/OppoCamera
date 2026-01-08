package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class ezm extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, String> $filePathMap;
    final /* synthetic */ long $startTime;
    final /* synthetic */ List<String> $travelIdList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ezm(List<String> list, Map<String, String> map, long j) {
        super(0);
        this.$travelIdList = list;
        this.$filePathMap = map;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadTravelCurrentCover, original size:");
        nd5.a(this.$travelIdList, sb, ", update cover size:");
        q62.b(this.$filePathMap, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
