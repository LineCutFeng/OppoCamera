package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.coui.appcompat.cardview.COUICardView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardCaseBannerViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class w53 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f11560a;
    public final /* synthetic */ COUICardView b;
    public final /* synthetic */ v53 c;

    public w53(ViewPropertyAnimator viewPropertyAnimator, COUICardView cOUICardView, v53 v53) {
        this.f11560a = viewPropertyAnimator;
        this.b = cOUICardView;
        this.c = v53;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "anim");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "anim");
        View view = null;
        this.f11560a.setListener(null);
        COUICardView cOUICardView = this.b;
        cOUICardView.setAlpha(1.0f);
        cOUICardView.setScaleX(1.0f);
        cOUICardView.setScaleY(1.0f);
        cOUICardView.setVisibility(8);
        View view2 = this.c.w;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerParentLayout");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "anim");
    }
}
