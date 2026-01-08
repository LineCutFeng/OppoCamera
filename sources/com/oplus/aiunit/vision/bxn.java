package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class bxn extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f2580a;

    public bxn(View view) {
        this.f2580a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        View view = this.f2580a;
        if (view != null) {
            view.setClipBounds(null);
        }
    }
}
