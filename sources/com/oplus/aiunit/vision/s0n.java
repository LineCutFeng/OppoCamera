package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.p0n;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class s0n extends Lambda implements Function0<String> {
    final /* synthetic */ List<Pair<String, Pair<Long, Long>>> $inRangeLocationAndTimeList;
    final /* synthetic */ List<zzm> $inRangeTravelData;
    final /* synthetic */ p0n.b $originalTravelData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s0n(List<zzm> list, List<Pair<String, Pair<Long, Long>>> list2, p0n.b bVar) {
        super(0);
        this.$inRangeTravelData = list;
        this.$inRangeLocationAndTimeList = list2;
        this.$originalTravelData = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("filterData, inRangeTravelData size:");
        nd5.a(this.$inRangeTravelData, sb, ", inRangeLocationAndTimeList size:");
        nd5.a(this.$inRangeLocationAndTimeList, sb, ", originalLocationAndTimeList size:");
        return dic.a(this.$originalTravelData.f8305a, sb);
    }
}
