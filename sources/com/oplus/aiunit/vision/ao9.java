package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareDisplayImpl.kt */
/* loaded from: classes9.dex */
public final class ao9 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ xn9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(xn9 xn9) {
        super(0);
        this.this$0 = xn9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Boolean l6;
        h7a h7a = this.this$0.b;
        boolean z = false;
        if (!(h7a == null || (l6 = h7a.l6("is_multi_display", false)) == null)) {
            z = l6.booleanValue();
        }
        return Boolean.valueOf(z);
    }
}
