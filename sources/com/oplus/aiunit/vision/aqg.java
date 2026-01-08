package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPlaybackOverlayLoadingView.kt */
/* loaded from: classes9.dex */
public final class aqg extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f2034a;

    public aqg(zpg zpg) {
        this.f2034a = zpg;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        Function0<Unit> function0 = this.f2034a;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
