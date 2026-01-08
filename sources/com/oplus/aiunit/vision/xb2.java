package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomNavigationView.kt */
/* loaded from: classes10.dex */
public final class xb2 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomNavigationView f12038a;

    public xb2(BottomNavigationView bottomNavigationView) {
        this.f12038a = bottomNavigationView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        BottomNavigationView bottomNavigationView = this.f12038a;
        bottomNavigationView.setTranslationY(0.0f);
        bottomNavigationView.setVisibility(8);
    }
}
