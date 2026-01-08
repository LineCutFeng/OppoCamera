package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;

/* compiled from: MemoriesView.java */
/* loaded from: classes11.dex */
public final class yvc extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f12731a;
    public final /* synthetic */ MemoriesView b;

    public yvc(MemoriesView memoriesView, boolean z) {
        this.b = memoriesView;
        this.f12731a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.d("MemoriesView", "getEditorMenuBarAnimator.onAnimationCancel");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        mo6 mo6;
        boolean z = this.f12731a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        kg8.e("MemoriesView", "getEditorMenuBarAnimator.onAnimationEnd value = " + f, null);
        MemoriesView memoriesView = this.b;
        View view = memoriesView.g;
        if (view != null) {
            view.setAlpha(f);
        }
        if (!z && (mo6 = ((ControlBarView) memoriesView.findViewById(R$id.control_bar)).b) != null) {
            mo6.d.j(false);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kg8.d("MemoriesView", "getEditorMenuBarAnimator.onAnimationStart");
    }
}
