package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class x8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x8(Function0<Unit> function0, u6 u6Var) {
        super(0);
        this.$callback = function0;
        this.this$0 = u6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$callback.invoke();
        this.this$0.x = null;
    }
}
