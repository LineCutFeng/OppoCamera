package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class u0n extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $cityList;
    final /* synthetic */ List<zzm> $data;
    final /* synthetic */ long $endTime;
    final /* synthetic */ List<String> $provinceList;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u0n(List<zzm> list, List<String> list2, List<String> list3, long j, long j2) {
        super(0);
        this.$data = list;
        this.$provinceList = list2;
        this.$cityList = list3;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("generateDomesticTravelAlbum, size:");
        nd5.a(this.$data, sb, ", provinceList size:");
        nd5.a(this.$provinceList, sb, ", cityList size:");
        nd5.a(this.$cityList, sb, ", startTime:");
        sb.append(this.$startTime);
        sb.append(", endTime:");
        sb.append(this.$endTime);
        return sb.toString();
    }
}
