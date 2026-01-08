package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RVDragSortAnimationHelper.kt */
/* loaded from: classes8.dex */
public final class lei extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6731a;
    public final /* synthetic */ gei b;

    public lei(View view, gei gei) {
        this.f6731a = view;
        this.b = gei;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        gei gei = this.b;
        float f = gei.j;
        View view = this.f6731a;
        view.setScaleX(f);
        view.setScaleY(gei.j);
        view.setElevation(16.0f);
    }
}
