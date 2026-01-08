package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class nh8 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $faceErrorCount;
    final /* synthetic */ Ref.IntRef $resultErrorCount;
    final /* synthetic */ int $resultSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nh8(Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(0);
        this.$faceErrorCount = intRef;
        this.$resultErrorCount = intRef2;
        this.$resultSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<optimizeExpression> faceErrorCount=" + this.$faceErrorCount.element + ", resultErrorCount=" + this.$resultErrorCount.element + ", resultSize=" + this.$resultSize;
    }
}
