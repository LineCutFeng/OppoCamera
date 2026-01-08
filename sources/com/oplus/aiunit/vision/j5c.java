package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainTopAndBottomTabFadeInOutAnimator.kt */
/* loaded from: classes5.dex */
public final class j5c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h5c f5757a;

    public j5c(h5c h5c) {
        this.f5757a = h5c;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationStart(animator, z);
        h5c h5c = this.f5757a;
        if (h5c.f4923a) {
            ViewGroup viewGroup = h5c.f;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view = h5c.g;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        Function0<Unit> function0 = h5c.h;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
