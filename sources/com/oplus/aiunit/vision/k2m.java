package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class k2m extends Lambda implements Function0<String> {
    final /* synthetic */ r1m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k2m(r1m r1m) {
        super(0);
        this.this$0 = r1m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[diffedViewDataSetChangeObserver] data loaded , layout pending position " + this.this$0.p;
    }
}
