package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimationControl.kt */
/* loaded from: classes9.dex */
public final class ox0 extends Lambda implements Function1<hpm<?>, Unit> {
    final /* synthetic */ long $duration;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ox0(long j) {
        super(1);
        this.$duration = j;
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
        long j = this.$duration;
        hpm.h.b = j;
        hpm.i.b = j;
        hpm.j.b = j;
    }
}
