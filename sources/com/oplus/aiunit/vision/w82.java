package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.widget.BackgroundBlurView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurViewHelper.kt */
/* loaded from: classes8.dex */
public final class w82 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a92 f11597a;

    public w82(a92 a92) {
        this.f11597a = a92;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        a92 a92 = this.f11597a;
        a92.f1832a.setVisibility(0);
        BackgroundBlurView backgroundBlurView = a92.e;
        ViewGroup viewGroup = a92.b;
        viewGroup.removeView(backgroundBlurView);
        viewGroup.removeView(a92.f);
    }
}
