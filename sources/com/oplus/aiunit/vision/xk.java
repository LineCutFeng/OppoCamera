package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.Animator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsAnimator.kt */
/* loaded from: classes4.dex */
public final class xk extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ float $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xk(float f) {
        super(1);
        this.$time = f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }

    public final void invoke(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "it");
        animator.playTo((double) this.$time);
    }
}
