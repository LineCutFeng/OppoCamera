package com.oplus.aiunit.vision;

import android.animation.Animator;

/* compiled from: EditorAiRepairUIController.java */
/* loaded from: classes10.dex */
public final class dd6 implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fd6 f3202a;

    public dd6(fd6 fd6) {
        this.f3202a = fd6;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3202a.Q.setVisibility(4);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
