package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateReply.kt */
/* loaded from: classes10.dex */
public final class api extends Lambda implements Function0<Unit> {
    final /* synthetic */ bxk $loadingProxy;
    final /* synthetic */ bpi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public api(bxk bxk, bpi bpi) {
        super(0);
        this.$loadingProxy = bxk;
        this.this$0 = bpi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$loadingProxy.c(this.this$0);
    }
}
