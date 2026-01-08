package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: AutoRemovedViewAnimator.java */
/* loaded from: classes11.dex */
public final class mg1 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final View f7170a;
    public final ObjectAnimator b;

    public mg1(View view, ObjectAnimator objectAnimator) {
        this.f7170a = view;
        this.b = objectAnimator;
        objectAnimator.addListener(this);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup;
        ObjectAnimator objectAnimator;
        View view = this.f7170a;
        if (view != null && (viewGroup = (ViewGroup) view.getParent()) != null && (objectAnimator = this.b) != null && (objectAnimator.getTarget() instanceof View)) {
            viewGroup.removeView((View) objectAnimator.getTarget());
        }
    }
}
