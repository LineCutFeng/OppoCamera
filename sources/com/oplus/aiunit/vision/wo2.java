package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuActionExportCShotRule.kt */
/* loaded from: classes8.dex */
public final class wo2 extends Lambda implements Function0<Integer> {
    final /* synthetic */ xo2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wo2(xo2 xo2) {
        super(0);
        this.this$0 = xo2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int i = 0;
        qlc qlc = (qlc) this.this$0.c.B.b(0);
        if (qlc != null) {
            i = qlc.F();
        }
        return Integer.valueOf(i);
    }
}
