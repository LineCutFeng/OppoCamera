package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.template.editor.widget.AlphaItemAnimator;

/* compiled from: AlphaItemAnimator.java */
/* loaded from: classes8.dex */
public final class iq0 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f5597a;
    public final /* synthetic */ ViewPropertyAnimator b;
    public final /* synthetic */ View c;
    public final /* synthetic */ AlphaItemAnimator d;

    public iq0(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, AlphaItemAnimator alphaItemAnimator) {
        this.d = alphaItemAnimator;
        this.f5597a = viewHolder;
        this.b = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        this.c.setAlpha(1.0f);
        AlphaItemAnimator alphaItemAnimator = this.d;
        RecyclerView.ViewHolder viewHolder = this.f5597a;
        alphaItemAnimator.dispatchRemoveFinished(viewHolder);
        alphaItemAnimator.k.remove(viewHolder);
        alphaItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchRemoveStarting(this.f5597a);
    }
}
