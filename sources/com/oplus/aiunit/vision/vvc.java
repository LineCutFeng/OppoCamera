package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.LinearLayout;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;

/* compiled from: MemoriesView.java */
/* loaded from: classes11.dex */
public final class vvc extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f11430a;
    public final /* synthetic */ MemoriesView b;

    public vvc(MemoriesView memoriesView, boolean z) {
        this.b = memoriesView;
        this.f11430a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.d("MemoriesView", "getActionBarAnimator.onAnimationCancel");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        boolean z = this.f11430a;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        kg8.d("MemoriesView", "getActionBarAnimator.onAnimationEnd value = " + f);
        MemoriesView memoriesView = this.b;
        LinearLayout linearLayout = memoriesView.e;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
            LinearLayout linearLayout2 = memoriesView.e;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            linearLayout2.setVisibility(i);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kg8.d("MemoriesView", "getActionBarAnimator.onAnimationStart");
        this.b.e.setVisibility(0);
    }
}
