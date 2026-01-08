package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class awg extends Lambda implements Function0<Float> {
    final /* synthetic */ vvg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public awg(vvg vvg) {
        super(0);
        this.this$0 = vvg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        Float value = this.this$0.b.C().F.getValue();
        return Float.valueOf(value == null ? 1.0f : value.floatValue());
    }
}
