package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SavePortraitBlurInfoTask.kt */
/* loaded from: classes10.dex */
public final class gcj extends Lambda implements Function0<String> {
    final /* synthetic */ float $this_isLegalStrength;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gcj(float f) {
        super(0);
        this.$this_isLegalStrength = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Float.isLegalStrength =" + this.$this_isLegalStrength;
    }
}
