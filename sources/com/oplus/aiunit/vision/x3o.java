package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import androidx.core.view.WindowInsetsAnimationControllerCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowInsetsAnimator.kt */
/* loaded from: classes9.dex */
public abstract class x3o extends ValueAnimator {
    public static final PathInterpolator c = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11959a;
    public WindowInsetsAnimationControllerCompat b;

    /* compiled from: WindowInsetsAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ x3o f11960a;

        public a(x3o x3o) {
            this.f11960a = x3o;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator, z);
            x3o x3o = this.f11960a;
            x3o.a(x3o.b);
            x3o.cancel();
            x3o.removeAllListeners();
            x3o.removeAllUpdateListeners();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            x3o x3o = this.f11960a;
            WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat = x3o.b;
            x3o.b();
        }
    }

    public x3o(boolean z) {
        this.f11959a = z;
        setFloatValues(0.0f, 1.0f);
        setInterpolator(c);
        setDuration(333L);
    }

    public abstract void a(WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat);

    public abstract void b();

    public abstract void d(WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat, float f);

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        cancel();
        removeAllListeners();
        removeAllUpdateListeners();
        addUpdateListener(new w3o(this, 0));
        addListener(new a(this));
        super.start();
    }
}
