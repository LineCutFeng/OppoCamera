package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class tzm extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tzm(Ref.IntRef intRef, long j) {
        super(0);
        this.$result = intRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateTravelCurrentCover, result:");
        sb.append(this.$result.element > 0);
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
