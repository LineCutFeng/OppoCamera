package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.sharepage.widget.CustomDefaultItemAnimator;

/* compiled from: CustomDefaultItemAnimator.java */
/* loaded from: classes10.dex */
public final class u05 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f10597a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ViewPropertyAnimator e;
    public final /* synthetic */ CustomDefaultItemAnimator f;

    public u05(CustomDefaultItemAnimator customDefaultItemAnimator, RecyclerView.ViewHolder viewHolder, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f = customDefaultItemAnimator;
        this.f10597a = viewHolder;
        this.b = i;
        this.c = view;
        this.d = i2;
        this.e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.b;
        View view = this.c;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        RecyclerView.ViewHolder viewHolder = this.f10597a;
        CustomDefaultItemAnimator customDefaultItemAnimator = this.f;
        try {
            this.e.setListener(null);
            customDefaultItemAnimator.dispatchMoveFinished(viewHolder);
            customDefaultItemAnimator.i.remove(viewHolder);
            customDefaultItemAnimator.dispatchFinishedWhenDone();
        } catch (Exception e) {
            kg8.l("CustomDefaultItemAnimator", 3, "animateMoveImpl onAnimationEnd Exception, ", e);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f.dispatchMoveStarting(this.f10597a);
    }
}
