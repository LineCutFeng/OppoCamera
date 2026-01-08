package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import com.oplus.gallery.olivesdk.view.OliveView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class d7e implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveView f3144a;

    public d7e(OliveView oliveView) {
        this.f3144a = oliveView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(animator, "animator");
        OliveView oliveView = this.f3144a;
        ega video = oliveView.getVideo();
        View view3 = null;
        if (video == null) {
            view = null;
        } else {
            view = video.getView();
        }
        if (view != null) {
            view.setVisibility(0);
        }
        cga image = oliveView.getImage();
        if (image == null) {
            view2 = null;
        } else {
            view2 = image.getView();
        }
        if (view2 != null) {
            view2.setVisibility(0);
        }
        OliveView.AnimationStrategy animationStrategy = oliveView.getAnimationStrategy();
        OliveView.AnimationStrategy.a aVar = OliveView.AnimationStrategy.a.ALPHA;
        ega video2 = oliveView.getVideo();
        if (video2 != null) {
            view3 = video2.getView();
        }
        animationStrategy.onVideoAnimUpdate$olive_viewplayer_release(aVar, 1.0f, view3);
    }
}
