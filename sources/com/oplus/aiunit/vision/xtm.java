package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class xtm extends Lambda implements Function0<Unit> {
    final /* synthetic */ gtm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xtm(gtm gtm) {
        super(0);
        this.this$0 = gtm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        gtm.q(this.this$0);
        k8i<Boolean> k8i = this.this$0.x;
        if (k8i != null) {
            k8i.a(Boolean.FALSE);
        }
    }
}
