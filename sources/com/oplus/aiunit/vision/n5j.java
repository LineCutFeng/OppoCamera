package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.foundation.ui.rotateclip.RotateClipFrameView;

/* compiled from: RotateClipFrameView.java */
/* loaded from: classes9.dex */
public final class n5j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RotateClipFrameView f7441a;

    public n5j(RotateClipFrameView rotateClipFrameView) {
        this.f7441a = rotateClipFrameView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        RotateClipFrameView rotateClipFrameView = this.f7441a;
        rotateClipFrameView.x.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        rotateClipFrameView.postInvalidateOnAnimation();
    }
}
