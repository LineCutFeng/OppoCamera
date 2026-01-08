package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapMaskAlphaAnimator.kt */
/* loaded from: classes8.dex */
public final class j7c implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5790a;
    public final /* synthetic */ l7c b;
    public final /* synthetic */ int c;

    public j7c(View view, l7c l7c, int i) {
        this.f5790a = view;
        this.b = l7c;
        this.c = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f5790a.setAlpha(this.b.b);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        kg8.b("MaskAlphaAnimator", 3, "initAlphaAnimator, animator end");
        this.f5790a.setVisibility(this.c);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }
}
