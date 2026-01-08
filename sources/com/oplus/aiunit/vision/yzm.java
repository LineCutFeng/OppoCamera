package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelFileExtendOperator.kt */
/* loaded from: classes8.dex */
public final class yzm extends Lambda implements Function0<String> {
    final /* synthetic */ List<zzm> $data;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yzm(List<zzm> list, long j) {
        super(0);
        this.$data = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("writeTravelInfoToFile, data size:");
        nd5.a(this.$data, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
