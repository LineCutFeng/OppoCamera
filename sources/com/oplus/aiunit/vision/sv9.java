package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class sv9 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<fw9> $allHealthData;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sv9(ArrayList<fw9> arrayList, long j) {
        super(0);
        this.$allHealthData = arrayList;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getAllHealthDataList, list size:");
        u4c.b(this.$allHealthData, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
