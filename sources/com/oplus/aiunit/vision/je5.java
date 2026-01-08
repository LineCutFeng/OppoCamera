package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class je5 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $allowTransition;
    final /* synthetic */ ky0 $transition;
    final /* synthetic */ ae5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public je5(ae5 ae5, ky0 ky0, boolean z) {
        super(0);
        this.this$0 = ae5;
        this.$transition = ky0;
        this.$allowTransition = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "transition currentState:" + this.this$0.h + ",targetState:" + this.this$0.i + " -> " + this.$transition + ",allowTransition:" + this.$allowTransition;
    }
}
