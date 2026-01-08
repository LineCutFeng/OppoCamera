package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class sih extends Lambda implements Function0<String> {
    final /* synthetic */ float $photoRatio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sih(float f) {
        super(0);
        this.$photoRatio = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemStateForPhoto] disable for photoRatioLimit, photoRatio=" + this.$photoRatio;
    }
}
