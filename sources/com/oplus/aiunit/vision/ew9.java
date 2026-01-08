package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class ew9 extends Lambda implements Function0<String> {
    final /* synthetic */ long $time;
    final /* synthetic */ List<String> $updateList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ew9(List<String> list, long j) {
        super(0);
        this.$updateList = list;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateDataByManual, update ");
        nd5.a(this.$updateList, sb, " items, cost time = ");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
