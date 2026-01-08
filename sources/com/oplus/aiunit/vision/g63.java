package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseDataOperationApi.kt */
/* loaded from: classes8.dex */
public final class g63 extends Lambda implements Function0<String> {
    final /* synthetic */ int $movedCount;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g63(int i, long j) {
        super(0);
        this.$movedCount = i;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("moveToCardCase  count = ");
        sb.append(this.$movedCount);
        sb.append(", cost time = ");
        return lh0.a(System.currentTimeMillis(), this.$time, sb, "ms");
    }
}
