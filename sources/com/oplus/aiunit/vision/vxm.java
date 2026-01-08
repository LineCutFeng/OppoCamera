package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class vxm extends Lambda implements Function0<String> {
    final /* synthetic */ List<zzm> $result;
    final /* synthetic */ long $startTime;
    final /* synthetic */ long $travelEndTime;
    final /* synthetic */ long $travelStartTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vxm(List<zzm> list, long j, long j2, long j3) {
        super(0);
        this.$result = list;
        this.$startTime = j;
        this.$travelStartTime = j2;
        this.$travelEndTime = j3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getNewTravelAlbumData, result:");
        nd5.a(this.$result, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", startTime:");
        sb.append(this.$travelStartTime);
        sb.append(", endTime:");
        sb.append(this.$travelEndTime);
        return sb.toString();
    }
}
