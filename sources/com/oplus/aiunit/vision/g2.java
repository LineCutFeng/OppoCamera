package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class g2 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<y15, List<y15>> $toOptimizedMap;
    final /* synthetic */ m2 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.y15, ? extends java.util.List<? extends com.oplus.aiunit.vision.y15>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g2(m2 m2Var, Map<y15, ? extends List<? extends y15>> map) {
        super(0);
        this.this$0 = m2Var;
        this.$toOptimizedMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("fillSource, maxBgOptimizingSize: ");
        sb.append(this.this$0.b);
        sb.append(" job-queue.size: ");
        sb.append(this.this$0.f.size());
        sb.append(" toOptimizedMap.size: ");
        return nl.c(this.$toOptimizedMap, sb);
    }
}
