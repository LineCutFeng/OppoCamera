package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrExtendRequester.kt */
/* loaded from: classes9.dex */
public final class yo9 extends Lambda implements Function0<String> {
    final /* synthetic */ ro9 $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yo9(ro9 ro9) {
        super(0);
        this.$it = ro9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestOplusUhdrDrawable loadUltraHdrContent is null when pare image info pair:" + this.$it;
    }
}
