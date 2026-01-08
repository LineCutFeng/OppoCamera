package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.common.Animator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsAnimator.kt */
/* loaded from: classes4.dex */
public final class b extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ Animator.AnimMode $mode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Animator.AnimMode animMode) {
        super(1);
        this.$mode = animMode;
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
        animator.setMAnimMode(this.$mode);
    }
}
