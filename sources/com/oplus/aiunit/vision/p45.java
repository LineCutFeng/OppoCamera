package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataModelGateway.kt */
/* loaded from: classes9.dex */
public final class p45 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isPositive;
    final /* synthetic */ m45<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p45(boolean z, m45<Object> m45) {
        super(0);
        this.$isPositive = z;
        this.this$0 = m45;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateModelByOptions] data gateway set positive order, isPositive:" + this.$isPositive + ", id:" + this.this$0.f7031a;
    }
}
