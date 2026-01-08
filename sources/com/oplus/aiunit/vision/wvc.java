package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;

/* compiled from: MemoriesView.java */
/* loaded from: classes11.dex */
public final class wvc extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f11875a;
    public final /* synthetic */ MemoriesView b;

    public wvc(MemoriesView memoriesView, boolean z) {
        this.b = memoriesView;
        this.f11875a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.d("MemoriesView", "getBottomAreaViewAnimator.onAnimationCancel");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        boolean z = this.f11875a;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        kg8.d("MemoriesView", "getBottomAreaViewAnimator.onAnimationEnd value = " + f);
        MemoriesView memoriesView = this.b;
        View view = memoriesView.h;
        if (view != null) {
            view.setAlpha(f);
            View view2 = memoriesView.h;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kg8.d("MemoriesView", "getBottomAreaViewAnimator.onAnimationStart");
        this.b.h.setVisibility(0);
    }
}
