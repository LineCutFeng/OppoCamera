package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MainToolBarFadeOutAnimator.kt */
@SourceDebugExtension({"SMAP\nMainToolBarFadeOutAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainToolBarFadeOutAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/MainToolBarFadeOutAnimator$initListeners$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1855#2,2:172\n*S KotlinDebug\n*F\n+ 1 MainToolBarFadeOutAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/MainToolBarFadeOutAnimator$initListeners$2\n*L\n138#1:172,2\n*E\n"})
/* loaded from: classes8.dex */
public final class e5c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f5c f3548a;

    public e5c(f5c f5c) {
        this.f3548a = f5c;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        Function0<Unit> function0 = this.f3548a.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        f5c f5c = this.f3548a;
        for (View view : f5c.f3997a.a(f5c.c)) {
            view.setVisibility(0);
            f5c.a(0.0f, view);
        }
    }
}
