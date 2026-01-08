package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelligentEditingRecommendationUtils.kt */
/* loaded from: classes10.dex */
public final class x5b extends Lambda implements Function0<String> {
    final /* synthetic */ yde $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5b(yde yde) {
        super(0);
        this.$it = yde;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isAiRepairPerformed] isDeblured:" + ((kf) this.$it).i + ", isDeReflectioned:" + ((kf) this.$it).j;
    }
}
