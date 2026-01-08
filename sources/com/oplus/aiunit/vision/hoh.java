package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final class hoh extends Lambda implements Function0<String> {
    final /* synthetic */ float $containerScale;
    final /* synthetic */ float $deltaTranslateRateX;
    final /* synthetic */ float $deltaTranslateRateY;
    final /* synthetic */ float $minZoomScale;
    final /* synthetic */ float $targetX;
    final /* synthetic */ float $targetY;
    final /* synthetic */ float $translateX;
    final /* synthetic */ float $translateY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hoh(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        super(0);
        this.$minZoomScale = f;
        this.$containerScale = f2;
        this.$translateX = f3;
        this.$translateY = f4;
        this.$targetX = f5;
        this.$targetY = f6;
        this.$deltaTranslateRateX = f7;
        this.$deltaTranslateRateY = f8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "transform minZoomScale=" + this.$minZoomScale + " containerScale=" + this.$containerScale + " translateX=" + this.$translateX + " translateY=" + this.$translateY + " tx=" + this.$targetX + " ty=" + this.$targetY + " deltaTranslateRateX=" + this.$deltaTranslateRateX + " deltaTranslateRateY=" + this.$deltaTranslateRateY;
    }
}
