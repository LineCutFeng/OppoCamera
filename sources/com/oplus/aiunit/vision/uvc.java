package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;

/* compiled from: MemoriesView.java */
/* loaded from: classes11.dex */
public final class uvc extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f10993a;
    public final /* synthetic */ MemoriesView b;

    public uvc(MemoriesView memoriesView, boolean z) {
        this.b = memoriesView;
        this.f10993a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.d("MemoriesView", "getTimeSeekBarAnimator.onAnimationCancel");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        kg8.d("MemoriesView", "getTimeSeekBarAnimator.onAnimationEnd");
        if (this.f10993a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        PathInterpolator pathInterpolator = MemoriesView.w;
        this.b.e(f, true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kg8.d("MemoriesView", "getTimeSeekBarAnimator.onAnimationStart");
    }
}
