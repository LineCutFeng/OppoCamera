package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAnimaPlayer.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function0<String> {
    final /* synthetic */ hnk $product;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(hnk hnk) {
        super(0);
        this.$product = hnk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return eq.a(this.$product.c, " animation finished and removed");
    }
}
