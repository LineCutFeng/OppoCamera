package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimatorUtils.kt */
/* loaded from: classes8.dex */
public final class jz0 extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ View $this_setSafeAlphaAnimatorVisibility;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jz0(View view) {
        super(1);
        this.$this_setSafeAlphaAnimatorVisibility = view;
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
        this.$this_setSafeAlphaAnimatorVisibility.setAlpha(1.0f);
        this.$this_setSafeAlphaAnimatorVisibility.setVisibility(8);
        lz0.f6976a.remove(this.$this_setSafeAlphaAnimatorVisibility);
    }
}
