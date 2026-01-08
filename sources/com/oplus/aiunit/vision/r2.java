package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class r2 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<y15, List<y15>> $mutableMap;
    final /* synthetic */ int $optimizeCount;
    final /* synthetic */ m2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r2(int i, m2 m2Var, Map<y15, List<y15>> map) {
        super(0);
        this.$optimizeCount = i;
        this.this$0 = m2Var;
        this.$mutableMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getOptimizeAsyncMap, optimizeCount:");
        sb.append(this.$optimizeCount);
        sb.append(" asyncAiFaceOptimizeQueue.size:");
        sb.append(this.this$0.h.size());
        sb.append(" mutableMap.size:");
        return nl.c(this.$mutableMap, sb);
    }
}
