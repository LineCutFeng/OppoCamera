package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeifTransformChannel.kt */
/* loaded from: classes6.dex */
public final class kx9 extends Lambda implements Function0<String> {
    final /* synthetic */ ex9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kx9(ex9 ex9) {
        super(0);
        this.this$0 = ex9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "transform.onFutureDone futureDoneCount=" + this.this$0.l + " currentState=" + this.this$0.h;
    }
}
