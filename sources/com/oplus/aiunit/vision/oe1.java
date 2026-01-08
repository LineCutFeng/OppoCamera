package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class oe1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ le1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oe1(le1 le1) {
        super(0);
        this.this$0 = le1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        le1 le1 = this.this$0;
        xpa xpa = le1.c;
        if (xpa != null) {
            han.l(xpa, "OperatingVM/EffectUsage", le1.k);
        }
    }
}
