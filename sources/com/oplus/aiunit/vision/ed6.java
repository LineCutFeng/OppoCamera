package com.oplus.aiunit.vision;

import android.animation.Animator;

/* compiled from: EditorAiRepairUIController.java */
/* loaded from: classes10.dex */
public final class ed6 implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fd6 f3642a;

    public ed6(fd6 fd6) {
        this.f3642a = fd6;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3642a.C0(4);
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
