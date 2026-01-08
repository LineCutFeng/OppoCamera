package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class uym extends Lambda implements Function0<String> {
    final /* synthetic */ String $limit;
    final /* synthetic */ String $order;
    final /* synthetic */ List<qlc> $result;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $travelId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uym(String str, String str2, String str3, List<qlc> list, long j) {
        super(0);
        this.$travelId = str;
        this.$limit = str2;
        this.$order = str3;
        this.$result = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadTravelAlbumDetail, travelId:");
        sb.append(this.$travelId);
        sb.append(", limit:");
        sb.append(this.$limit);
        sb.append(", order:");
        sb.append(this.$order);
        sb.append(", result size:");
        nd5.a(this.$result, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
