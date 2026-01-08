package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotSizeCalculator.kt */
/* loaded from: classes8.dex */
public final class mxg extends Lambda implements Function0<Float> {
    final /* synthetic */ float $oldScaleFactor;
    final /* synthetic */ fy0 $provider;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mxg(fy0 fy0, float f) {
        super(0);
        this.$provider = fy0;
        this.$oldScaleFactor = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float floatValue = this.$provider.e().g().invoke().floatValue();
        return Float.valueOf(((this.$provider.e().k().invoke().floatValue() - floatValue) * this.$oldScaleFactor) + floatValue);
    }
}
