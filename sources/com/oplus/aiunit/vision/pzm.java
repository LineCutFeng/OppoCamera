package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class pzm extends Lambda implements Function0<String> {
    final /* synthetic */ int $order;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $travelId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pzm(String str, int i, long j) {
        super(0);
        this.$travelId = str;
        this.$order = i;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateTravelAlbumOrderType, travelId:");
        sb.append(this.$travelId);
        sb.append(", order type:");
        sb.append(this.$order);
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
