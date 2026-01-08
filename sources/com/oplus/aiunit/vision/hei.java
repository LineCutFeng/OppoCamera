package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RVDragSortAnimationHelper.kt */
/* loaded from: classes8.dex */
public final class hei extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5037a;
    public final /* synthetic */ gei b;

    public hei(View view, gei gei) {
        this.f5037a = view;
        this.b = gei;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        View view = this.f5037a;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setElevation(0.0f);
        view.performHapticFeedback(302);
        this.b.e = null;
    }
}
