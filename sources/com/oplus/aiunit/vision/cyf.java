package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class cyf extends Lambda implements Function0<String> {
    final /* synthetic */ float $curAlpha;
    final /* synthetic */ float $targetAlpha;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cyf(float f, float f2) {
        super(0);
        this.$curAlpha = f;
        this.$targetAlpha = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<onEffectTargetAlphaChanged> curAlpha=" + this.$curAlpha + " targetAlpha=" + this.$targetAlpha;
    }
}
