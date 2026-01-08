package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxFrameBuffer.kt */
/* loaded from: classes8.dex */
public final class pi9 extends Lambda implements Function0<String> {
    final /* synthetic */ oi9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pi9(oi9 oi9) {
        super(0);
        this.this$0 = oi9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        oi9 oi9 = this.this$0;
        return "[rebind] closed " + oi9 + ", can't rebind again, check coding!";
    }
}
