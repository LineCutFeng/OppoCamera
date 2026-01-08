package com.oplus.aiunit.vision;

import android.animation.Animator;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 DirectionAnimationDriver.kt\ncom/oplus/gallery/foundation/ui/systembar/toolbar/DirectionAnimationDriver\n*L\n1#1,137:1\n99#2:138\n81#3,11:139\n*E\n"})
/* loaded from: classes9.dex */
public final class xj5 implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wj5 f12145a;

    public xj5(wj5 wj5) {
        this.f12145a = wj5;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.c("DirectionAnimationDriver", 5, ak5.INSTANCE);
        wj5 wj5 = this.f12145a;
        wj5.f(1.0f, wj5.e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kg8.c("DirectionAnimationDriver", 5, yj5.INSTANCE);
        wj5 wj5 = this.f12145a;
        wj5.f(1.0f, wj5.e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kg8.c("DirectionAnimationDriver", 5, zj5.INSTANCE);
        wj5 wj5 = this.f12145a;
        wj5.f(0.0f, wj5.e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
