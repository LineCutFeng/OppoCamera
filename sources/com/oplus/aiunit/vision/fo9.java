package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareDisplayImpl.kt */
/* loaded from: classes9.dex */
public final class fo9 extends Lambda implements Function0<Float> {
    final /* synthetic */ xn9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fo9(xn9 xn9) {
        super(0);
        this.this$0 = xn9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        xn9 xn9 = this.this$0;
        Float h = xn9.h(xn9, xn9.e, "secondary_display_corner_radius");
        return Float.valueOf(h != null ? h.floatValue() : 0.0f);
    }
}
