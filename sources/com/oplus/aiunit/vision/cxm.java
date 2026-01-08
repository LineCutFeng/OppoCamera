package com.oplus.aiunit.vision;

import com.oplus.aiunit.travelalbum.data.ClusterResultData;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelCoverSelectApi.kt */
/* loaded from: classes9.dex */
public final class cxm extends Lambda implements Function0<String> {
    final /* synthetic */ ClusterResultData $firstResult;
    final /* synthetic */ List<ClusterResultData> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cxm(List<ClusterResultData> list, ClusterResultData clusterResultData) {
        super(0);
        this.$result = list;
        this.$firstResult = clusterResultData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("cluster, size:");
        List<ClusterResultData> list = this.$result;
        String str = null;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        sb.append(", score:");
        ClusterResultData clusterResultData = this.$firstResult;
        sb.append(clusterResultData != null ? Float.valueOf(clusterResultData.getScore()) : null);
        sb.append(", type:");
        ClusterResultData clusterResultData2 = this.$firstResult;
        sb.append(clusterResultData2 != null ? Integer.valueOf(clusterResultData2.getType()) : null);
        sb.append(", extra:");
        ClusterResultData clusterResultData3 = this.$firstResult;
        if (clusterResultData3 != null) {
            str = clusterResultData3.getExtraInfo();
        }
        sb.append(str);
        return sb.toString();
    }
}
