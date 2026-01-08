package com.oplus.gallery.sharepage.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.sharepage.widget.CustomDefaultItemAnimator;

/* compiled from: CustomDefaultItemAnimator.java */
/* loaded from: classes10.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomDefaultItemAnimator.b f15512a;
    public final /* synthetic */ ViewPropertyAnimator b;
    public final /* synthetic */ View c;
    public final /* synthetic */ CustomDefaultItemAnimator d;

    public c(CustomDefaultItemAnimator customDefaultItemAnimator, CustomDefaultItemAnimator.b bVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = customDefaultItemAnimator;
        this.f15512a = bVar;
        this.b = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        CustomDefaultItemAnimator.b bVar = this.f15512a;
        CustomDefaultItemAnimator customDefaultItemAnimator = this.d;
        View view = this.c;
        try {
            this.b.setListener(null);
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            customDefaultItemAnimator.dispatchChangeFinished(bVar.b, false);
            customDefaultItemAnimator.k.remove(bVar.b);
            customDefaultItemAnimator.dispatchFinishedWhenDone();
        } catch (Exception e) {
            kg8.l("CustomDefaultItemAnimator", 3, "animateChangeImpl onAnimationEnd Exception, ", e);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchChangeStarting(this.f15512a.b, false);
    }
}
