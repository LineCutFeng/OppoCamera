package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.support.dmp.aiask.AIAskContainer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class a0 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EffectiveAnimationView f1737a;
    public final /* synthetic */ AIAskContainer b;

    public a0(EffectiveAnimationView effectiveAnimationView, AIAskContainer aIAskContainer) {
        this.f1737a = effectiveAnimationView;
        this.b = aIAskContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        this.f1737a.removeAnimatorListener(this);
        AIAskContainer.e(this.b);
    }
}
