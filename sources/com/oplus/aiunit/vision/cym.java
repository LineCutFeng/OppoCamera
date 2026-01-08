package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uzm;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class cym extends Lambda implements Function0<String> {
    final /* synthetic */ Set<uzm.a> $existTravelAlbum;
    final /* synthetic */ Ref.IntRef $insertExistTravelInfoData;
    final /* synthetic */ List<zzm> $possibleTravelData;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cym(List<zzm> list, Set<uzm.a> set, Ref.IntRef intRef, long j) {
        super(0);
        this.$possibleTravelData = list;
        this.$existTravelAlbum = set;
        this.$insertExistTravelInfoData = intRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("insertExistTravelInfoNotInTravelTable, possibleTravelData:");
        nd5.a(this.$possibleTravelData, sb, ", existTravelAlbum size:");
        sb.append(this.$existTravelAlbum.size());
        sb.append(", insertExistTravelInfoData size:");
        sb.append(this.$insertExistTravelInfoData.element);
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
