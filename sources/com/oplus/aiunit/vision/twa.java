package com.oplus.aiunit.vision;

import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class twa extends Lambda implements Function0<String> {
    final /* synthetic */ Triple<Float, Float, Float> $focalLen;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public twa(Triple<Float, Float, Float> triple) {
        super(0);
        this.$focalLen = triple;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getFocalLenIfNeed. retRealFocal：(" + this.$focalLen.getFirst().floatValue() + ", " + this.$focalLen.getSecond().floatValue() + ", " + this.$focalLen.getThird().floatValue() + ')';
    }
}
