package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleOperation.kt */
/* loaded from: classes8.dex */
public final class lli extends Lambda implements Function0<Integer> {
    final /* synthetic */ vli this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lli(vli vli) {
        super(0);
        this.this$0 = vli;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        xki xki = new xki();
        vli vli = this.this$0;
        return Integer.valueOf(xki.b(vli.i, vli.k));
    }
}
