package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class irb extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.FloatRef $beginValue;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public irb(Ref.FloatRef floatRef) {
        super(0);
        this.$beginValue = floatRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startSmallerAnimator] beginValue=" + this.$beginValue.element;
    }
}
