package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class y7e extends Lambda implements Function0<String> {
    final /* synthetic */ int $coverResultCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y7e(int i) {
        super(0);
        this.$coverResultCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermarkTargetNormal] coverResultCode = " + jz9.g(this.$coverResultCode);
    }
}
