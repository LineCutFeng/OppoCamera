package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotSizeCalculator.kt */
/* loaded from: classes8.dex */
public final class lxg extends Lambda implements Function0<Float> {
    final /* synthetic */ float $doubleTapZoomScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lxg(float f) {
        super(0);
        this.$doubleTapZoomScale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        return Float.valueOf(this.$doubleTapZoomScale);
    }
}
