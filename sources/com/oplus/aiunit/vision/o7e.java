package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class o7e extends Lambda implements Function0<String> {
    final /* synthetic */ int $videoResultCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o7e(int i) {
        super(0);
        this.$videoResultCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermarkTargetNormal] videoResultCode = " + jz9.g(this.$videoResultCode);
    }
}
