package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeleteProtectProcessor.kt */
/* loaded from: classes10.dex */
public final class hd5 extends Lambda implements Function0<String> {
    final /* synthetic */ oz1[] $it;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hd5(oz1[] oz1Arr, long j) {
        super(0);
        this.$it = oz1Arr;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateTrashedInfo, success count = ");
        sb.append(this.$it.length);
        sb.append(", cost = ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
