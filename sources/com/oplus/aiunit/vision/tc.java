package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class tc extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $errorCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tc(Integer num) {
        super(0);
        this.$errorCode = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[exitOptimizeProcessingState] errorcode is " + this.$errorCode;
    }
}
