package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uzm;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelFileExtendOperator.kt */
/* loaded from: classes8.dex */
public final class wzm extends Lambda implements Function0<String> {
    final /* synthetic */ List<zzm> $data;
    final /* synthetic */ Set<uzm.a> $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wzm(Set<uzm.a> set, List<zzm> list, long j) {
        super(0);
        this.$result = set;
        this.$data = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getTravelInfoFromFile, result:");
        sb.append(this.$result.size());
        sb.append(", possible data size:");
        nd5.a(this.$data, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
