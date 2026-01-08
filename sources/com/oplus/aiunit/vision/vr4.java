package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Constants.kt */
/* loaded from: classes8.dex */
public final class vr4 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EffectiveAnimationView f11379a;

    public vr4(EffectiveAnimationView effectiveAnimationView) {
        this.f11379a = effectiveAnimationView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        EffectiveAnimationView effectiveAnimationView = this.f11379a;
        effectiveAnimationView.removeAnimatorListener(this);
        effectiveAnimationView.cancelAnimation();
    }
}
