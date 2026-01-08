package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class zv9 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<String> $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zv9(ArrayList<String> arrayList, long j) {
        super(0);
        this.$result = arrayList;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadIfDataExists, list size:");
        u4c.b(this.$result, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
