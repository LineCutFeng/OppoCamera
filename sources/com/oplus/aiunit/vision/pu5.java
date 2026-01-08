package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DragDropAnimationHelper.kt */
/* loaded from: classes8.dex */
public final class pu5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ qu5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pu5(qu5 qu5) {
        super(0);
        this.this$0 = qu5;
    }

    public static final void invoke$lambda$0(qu5 qu5) {
        Intrinsics.checkNotNullParameter(qu5, "this$0");
        dv5.b(qu5.f9168a.getWindow(), qu5.b, qu5.c, false);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.f9168a.getWindow().getDecorView().post(new ef8(this.this$0, 3));
    }
}
