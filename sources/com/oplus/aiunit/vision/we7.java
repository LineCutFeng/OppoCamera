package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExpandParseManager.kt */
/* loaded from: classes9.dex */
public final class we7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $saveCount;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public we7(long j, int i) {
        super(0);
        this.$startTime = j;
        this.$saveCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("parse end, cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", imageCount:");
        sb.append(qe7.h);
        sb.append(", videoCount:");
        sb.append(qe7.g);
        sb.append(" saveCount:");
        sb.append(this.$saveCount);
        return sb.toString();
    }
}
