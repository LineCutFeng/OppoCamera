package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomTabMainSelectReplaceAnimator.kt */
/* loaded from: classes5.dex */
public final class nc2 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ oc2 f7529a;

    public nc2(oc2 oc2) {
        this.f7529a = oc2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        Function0<Unit> function0 = this.f7529a.g;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        oc2 oc2 = this.f7529a;
        if (oc2.d) {
            oc2.c(true);
            oc2.e(0.0f);
            return;
        }
        oc2.b(true);
        oc2.d(0.0f);
    }
}
