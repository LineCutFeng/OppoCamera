package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class y1 extends Lambda implements Function0<String> {
    final /* synthetic */ m2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y1(m2 m2Var) {
        super(0);
        this.this$0 = m2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "callEndListener, optimize end aiFaceOptimizeJobQueue.size:" + this.this$0.f.size() + " aiFaceOptimizeResultMap.size:" + this.this$0.e.size() + " insertAiFaceOptimizeJobQueue.size:" + this.this$0.g.size();
    }
}
