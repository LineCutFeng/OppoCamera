package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
/* loaded from: classes10.dex */
public final class bva extends Lambda implements Function0<String> {
    final /* synthetic */ float $currentAlpha;
    final /* synthetic */ float $targetAlpha;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bva(float f, float f2) {
        super(0);
        this.$currentAlpha = f;
        this.$targetAlpha = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[changeAlphaEffectAndVisible] currentAlpha=" + this.$currentAlpha + " targetAlpha=" + this.$targetAlpha;
    }
}
