package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;

/* compiled from: MemoriesView.java */
/* loaded from: classes11.dex */
public final class tvc extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f10547a;
    public final /* synthetic */ MemoriesView b;

    public tvc(MemoriesView memoriesView, boolean z) {
        this.b = memoriesView;
        this.f10547a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.d("MemoriesView", "getVideoViewAnimator.onAnimationCancel");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        kg8.d("MemoriesView", "getVideoViewAnimator.onAnimationEnd");
        if (this.f10547a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        PathInterpolator pathInterpolator = MemoriesView.w;
        this.b.f(f, true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        float f;
        kg8.d("MemoriesView", "getVideoViewAnimator.onAnimationStart");
        if (this.f10547a) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        PathInterpolator pathInterpolator = MemoriesView.w;
        this.b.f(f, true);
    }
}
