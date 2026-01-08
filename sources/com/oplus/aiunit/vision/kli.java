package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: RecycleOperation.kt */
/* loaded from: classes10.dex */
public final class kli extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $actualDeleteCount;
    final /* synthetic */ int $expectDeleteCount;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kli(int i, Ref.IntRef intRef, long j) {
        super(0);
        this.$expectDeleteCount = i;
        this.$actualDeleteCount = intRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("deleteRecycledFiles:count=");
        sb.append(this.$expectDeleteCount);
        sb.append("->");
        sb.append(this.$actualDeleteCount.element);
        sb.append(",cost=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
