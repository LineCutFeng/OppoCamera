package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionEnterOrExitAnimation.kt */
/* loaded from: classes10.dex */
public final class ex extends Lambda implements Function0<String> {
    final /* synthetic */ yde $transformRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ex(yde yde) {
        super(0);
        this.$transformRecord = yde;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "enterAnimation. cancel TransformRecord#" + this.$transformRecord;
    }
}
