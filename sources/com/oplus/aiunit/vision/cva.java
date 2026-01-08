package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
/* loaded from: classes10.dex */
public final class cva extends Lambda implements Function0<String> {
    final /* synthetic */ float $targetAlpha;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cva(float f) {
        super(0);
        this.$targetAlpha = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return j61.a(new StringBuilder("[changeAlphaEffectAndVisible] curAlpha=targetAlpha="), this.$targetAlpha, ", no need animator.");
    }
}
