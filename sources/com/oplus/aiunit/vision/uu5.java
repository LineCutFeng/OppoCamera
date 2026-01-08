package com.oplus.aiunit.vision;

import android.animation.Animator;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 DragDropAnimationHelper.kt\ncom/oplus/gallery/business_lib/util/draganddrop/animation/DragDropAnimationHelper\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n207#5,4:141\n*E\n"})
/* loaded from: classes8.dex */
public final class uu5 implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qu5 f10984a;

    public uu5(qu5 qu5) {
        this.f10984a = qu5;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        qu5 qu5 = this.f10984a;
        qu5.getClass();
        kg8.e("DragAnimationHelper", "stopAnmiationAndReverse doOnStart", null);
        qu5.a(qu5);
        dv5.b(qu5.f9168a.getWindow(), qu5.b, qu5.c, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
