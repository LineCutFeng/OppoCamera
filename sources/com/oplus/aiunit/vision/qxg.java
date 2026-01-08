package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotSizeCalculator.kt */
/* loaded from: classes8.dex */
public final class qxg extends Lambda implements Function0<String> {
    final /* synthetic */ float $maxScale;
    final /* synthetic */ float $maxZoomScale;
    final /* synthetic */ float $shortSideZoomScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qxg(float f, float f2, float f3) {
        super(0);
        this.$maxScale = f;
        this.$shortSideZoomScale = f2;
        this.$maxZoomScale = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getMaxZoomScale] calc scale = " + this.$maxScale + ", short side scale = " + this.$shortSideZoomScale + ", maxZoomScale = " + this.$maxZoomScale;
    }
}
