package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.gallery.foundation.ui.rotateclip.RotateClipFrameView;

/* compiled from: RotateClipFrameView.java */
/* loaded from: classes9.dex */
public final class o5j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RotateClipFrameView f7896a;

    public o5j(RotateClipFrameView rotateClipFrameView) {
        this.f7896a = rotateClipFrameView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f7896a.T = null;
    }
}
