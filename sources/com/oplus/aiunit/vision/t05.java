package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.sharepage.widget.CustomDefaultItemAnimator;

/* compiled from: CustomDefaultItemAnimator.java */
/* loaded from: classes10.dex */
public final class t05 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f10160a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ CustomDefaultItemAnimator d;

    public t05(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, CustomDefaultItemAnimator customDefaultItemAnimator) {
        this.d = customDefaultItemAnimator;
        this.f10160a = viewHolder;
        this.b = view;
        this.c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        RecyclerView.ViewHolder viewHolder = this.f10160a;
        CustomDefaultItemAnimator customDefaultItemAnimator = this.d;
        try {
            this.c.setListener(null);
            customDefaultItemAnimator.dispatchAddFinished(viewHolder);
            customDefaultItemAnimator.h.remove(viewHolder);
            customDefaultItemAnimator.dispatchFinishedWhenDone();
        } catch (Exception e) {
            kg8.l("CustomDefaultItemAnimator", 3, "animateAddImpl onAnimationEnd Exception, ", e);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchAddStarting(this.f10160a);
    }
}
