package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomTabMainSelectReplaceAnimator.kt */
/* loaded from: classes5.dex */
public final class mc2 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ oc2 f7113a;

    public mc2(oc2 oc2) {
        this.f7113a = oc2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        oc2 oc2 = this.f7113a;
        if (oc2.d) {
            oc2.b(false);
            oc2.d(1.0f);
        } else {
            oc2.c(false);
            oc2.e(1.0f);
        }
        oc2.i.start();
    }
}
