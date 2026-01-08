package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class brb extends Lambda implements Function0<String> {
    final /* synthetic */ float $centerX;
    final /* synthetic */ float $centerY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public brb(float f, float f2) {
        super(0);
        this.$centerX = f;
        this.$centerY = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setHitSpriteCenterXY] hitSubjectItem centerX=" + this.$centerX + " centerY=" + this.$centerY;
    }
}
