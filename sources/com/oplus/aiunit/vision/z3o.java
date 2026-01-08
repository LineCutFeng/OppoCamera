package com.oplus.aiunit.vision;

import androidx.core.view.WindowInsetsAnimationControllerCompat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: WindowInsetsAnimator.kt */
/* loaded from: classes9.dex */
public final class z3o extends x3o {
    public z3o() {
        super(false);
    }

    @Override // com.oplus.aiunit.vision.x3o
    public final void a(WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat) {
        if (windowInsetsAnimationControllerCompat != null) {
            windowInsetsAnimationControllerCompat.finish(this.f11959a);
        }
    }

    @Override // com.oplus.aiunit.vision.x3o
    public final void d(WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat, float f) {
        Object obj;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            if (windowInsetsAnimationControllerCompat != null) {
                z = windowInsetsAnimationControllerCompat.isReady();
            } else {
                z = false;
            }
            if (z && windowInsetsAnimationControllerCompat != null) {
                windowInsetsAnimationControllerCompat.setInsetsAndAlpha(windowInsetsAnimationControllerCompat.getShownStateInsets(), ((float) 1) - f, f);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            v83.f("onUpdate. onFailure=", r2, "WindowInsetsFadeOutAnimator", 3, null);
        }
    }

    @Override // com.oplus.aiunit.vision.x3o
    public final void b() {
    }
}
