package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.sharepage.widget.CustomDefaultItemAnimator;

/* compiled from: CustomDefaultItemAnimator.java */
/* loaded from: classes10.dex */
public final class s05 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f9707a;
    public final /* synthetic */ ViewPropertyAnimator b;
    public final /* synthetic */ View c;
    public final /* synthetic */ CustomDefaultItemAnimator d;

    public s05(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, CustomDefaultItemAnimator customDefaultItemAnimator) {
        this.d = customDefaultItemAnimator;
        this.f9707a = viewHolder;
        this.b = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        RecyclerView.ViewHolder viewHolder = this.f9707a;
        CustomDefaultItemAnimator customDefaultItemAnimator = this.d;
        try {
            this.b.setListener(null);
            this.c.setAlpha(1.0f);
            customDefaultItemAnimator.dispatchRemoveFinished(viewHolder);
            customDefaultItemAnimator.j.remove(viewHolder);
            customDefaultItemAnimator.dispatchFinishedWhenDone();
        } catch (Exception e) {
            kg8.l("CustomDefaultItemAnimator", 3, "animateRemoveImpl onAnimationEnd Exception, ", e);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchRemoveStarting(this.f9707a);
    }
}
