package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimpleAnimaScene.kt */
/* loaded from: classes8.dex */
public final class i4j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j4j f5346a;
    public final /* synthetic */ ViewGroup.LayoutParams b;

    public i4j(j4j j4j, ViewGroup.LayoutParams layoutParams) {
        this.f5346a = j4j;
        this.b = layoutParams;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        j4j j4j = this.f5346a;
        j4j.j.f9531a.j.setVisibility(8);
        j4j.j.f9531a.m.setVisibility(8);
        j4j.j.f9531a.k.setVisibility(8);
        j4j.j.f9531a.l.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.b;
        layoutParams.height = -2;
        j4j.i.setLayoutParams(layoutParams);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        j4j j4j = this.f5346a;
        j4j.j.f9531a.j.setVisibility(8);
        j4j.j.f9531a.m.setVisibility(8);
        j4j.j.f9531a.k.setVisibility(8);
        j4j.j.f9531a.l.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.b;
        layoutParams.height = -2;
        j4j.i.setLayoutParams(layoutParams);
    }
}
