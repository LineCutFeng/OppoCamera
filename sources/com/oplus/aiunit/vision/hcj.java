package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SavePortraitBlurInfoTask.kt */
/* loaded from: classes10.dex */
public final class hcj extends Lambda implements Function0<String> {
    final /* synthetic */ float $blurStrength;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hcj(float f) {
        super(0);
        this.$blurStrength = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return j61.a(new StringBuilder("[saveBlurStrength] blurStrength is illegal(blurStrength = "), this.$blurStrength, ").");
    }
}
