package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.olivesdk.view.Event;
import com.oplus.gallery.olivesdk.view.OliveView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class c7e implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveView f2669a;

    public c7e(OliveView oliveView) {
        this.f2669a = oliveView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f2669a.f(Event.COVER_DISAPPEAR_END);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }
}
