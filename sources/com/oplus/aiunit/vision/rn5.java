package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DmpQuery.kt */
/* loaded from: classes9.dex */
public final class rn5 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $size;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rn5(long j, Ref.IntRef intRef) {
        super(0);
        this.$startTime = j;
        this.$size = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("queryNeedSyncData, cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", size:");
        sb.append(this.$size.element);
        return sb.toString();
    }
}
