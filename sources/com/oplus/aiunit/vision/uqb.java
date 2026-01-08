package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class uqb extends Lambda implements Function0<String> {
    final /* synthetic */ rqb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uqb(rqb rqb) {
        super(0);
        this.this$0 = rqb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onLongPress] start, effectState=" + this.this$0.p;
    }
}
