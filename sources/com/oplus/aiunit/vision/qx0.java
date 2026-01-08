package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimationControl.kt */
/* loaded from: classes9.dex */
public final class qx0 extends Lambda implements Function1<hpm<?>, Unit> {
    final /* synthetic */ boolean $isInterpolatorEnable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qx0(boolean z) {
        super(1);
        this.$isInterpolatorEnable = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(hpm<?> hpm) {
        invoke(hpm);
        return Unit.INSTANCE;
    }

    public final void invoke(hpm<?> hpm) {
        Intrinsics.checkNotNullParameter(hpm, "$this$applyAnimatorChange");
        hpm.h.l = this.$isInterpolatorEnable;
    }
}
