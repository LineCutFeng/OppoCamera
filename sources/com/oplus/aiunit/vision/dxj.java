package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorPickedEngine.kt */
/* loaded from: classes9.dex */
public final class dxj extends Lambda implements Function0<String> {
    final /* synthetic */ float $qualityScore;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dxj(float f) {
        super(0);
        this.$qualityScore = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getImageInfo. qualityScore=" + this.$qualityScore;
    }
}
