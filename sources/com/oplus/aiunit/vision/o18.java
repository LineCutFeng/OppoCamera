package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterVM.kt */
/* loaded from: classes10.dex */
public final class o18 extends Lambda implements Function0<String> {
    final /* synthetic */ g18 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o18(g18 g18) {
        super(0);
        this.this$0 = g18;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRecoverUI] filterRecord: " + this.this$0.p + ", filterUIBean: " + this.this$0.C;
    }
}
