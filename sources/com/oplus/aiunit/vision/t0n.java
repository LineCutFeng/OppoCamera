package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class t0n extends Lambda implements Function0<String> {
    final /* synthetic */ List<zzm> $domesticTravelDataList;
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    final /* synthetic */ List<String> $tmpDomesticCityList;
    final /* synthetic */ List<String> $tmpDomesticProvinceList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t0n(List<zzm> list, List<String> list2, List<String> list3, long j, long j2) {
        super(0);
        this.$domesticTravelDataList = list;
        this.$tmpDomesticProvinceList = list2;
        this.$tmpDomesticCityList = list3;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("generateDomesticTravelAlbum, composite travel, domestic data size:");
        nd5.a(this.$domesticTravelDataList, sb, ", tmpDomesticProvinceList size:");
        nd5.a(this.$tmpDomesticProvinceList, sb, ", tmpDomesticCityList size:");
        nd5.a(this.$tmpDomesticCityList, sb, ", startTime:");
        sb.append(this.$startTime);
        sb.append(", endTime:");
        sb.append(this.$endTime);
        return sb.toString();
    }
}
