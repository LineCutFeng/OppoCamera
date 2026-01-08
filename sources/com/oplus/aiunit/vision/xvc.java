package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;

/* compiled from: MemoriesView.java */
/* loaded from: classes11.dex */
public final class xvc extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f12287a;
    public final /* synthetic */ MemoriesView b;

    public xvc(MemoriesView memoriesView, boolean z) {
        this.b = memoriesView;
        this.f12287a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.d("MemoriesView", "getEditorButtonBarAnimator.onAnimationCancel");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        if (this.f12287a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        kg8.d("MemoriesView", "getEditorButtonBarAnimator.onAnimationEnd value = " + f);
        View view = this.b.f;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kg8.d("MemoriesView", "getEditorButtonBarAnimator.onAnimationStart");
    }
}
