package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.z8j;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SafeBoxAlertDialog.kt */
/* loaded from: classes8.dex */
public final class d9j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EffectiveAnimationView f3164a;
    public final /* synthetic */ Function0<Unit> b;

    public d9j(EffectiveAnimationView effectiveAnimationView, z8j.c.a aVar) {
        this.f3164a = effectiveAnimationView;
        this.b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        this.f3164a.removeAllAnimatorListeners();
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
