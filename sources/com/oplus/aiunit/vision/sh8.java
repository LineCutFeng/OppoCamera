package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class sh8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $clientVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sh8(int i) {
        super(0);
        this.$clientVersion = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<optimizeExpression> launch new task of takeBestFace! clientVersion=" + this.$clientVersion;
    }
}
