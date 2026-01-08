package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class ue1 extends Lambda implements Function0<String> {
    final /* synthetic */ d4a $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ue1(d4a d4a) {
        super(0);
        this.$this_apply = d4a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestAutoAdjustmentResult, step1, effectUsage = " + this.$this_apply;
    }
}
