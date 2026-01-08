package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureStateMachine.kt */
/* loaded from: classes10.dex */
public final class f09 extends Lambda implements Function0<String> {
    final /* synthetic */ gy8 $operation;
    final /* synthetic */ sz8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f09(gy8 gy8, sz8 sz8) {
        super(0);
        this.$operation = gy8;
        this.this$0 = sz8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onScaleRotate] calc: " + this.$operation + ", current: " + this.this$0.a();
    }
}
