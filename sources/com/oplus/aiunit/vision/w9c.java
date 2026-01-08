package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MaskAnimationManager.kt */
/* loaded from: classes9.dex */
public final class w9c extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $surfaceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w9c(int i, int i2) {
        super(0);
        this.$surfaceKey = i;
        this.$index = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startMaskBlendAnimation stop old animation,surfaceKey:" + this.$surfaceKey + ",index:" + this.$index;
    }
}
