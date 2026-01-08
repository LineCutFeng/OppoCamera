package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class frb extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.FloatRef $beginValue;
    final /* synthetic */ rqb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public frb(rqb rqb, Ref.FloatRef floatRef) {
        super(0);
        this.this$0 = rqb;
        this.$beginValue = floatRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startLargeAnimator] gestureState=" + this.this$0.q + " beginValue=" + this.$beginValue.element;
    }
}
