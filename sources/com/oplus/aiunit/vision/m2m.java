package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class m2m extends Lambda implements Function0<Unit> {
    final /* synthetic */ r1m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m2m(r1m r1m) {
        super(0);
        this.this$0 = r1m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        r1m r1m = this.this$0;
        int i = r1m.p;
        r1m.p = -1;
        r1m.c.c.j(i, "setSelection", false);
        this.this$0.E(i);
    }
}
