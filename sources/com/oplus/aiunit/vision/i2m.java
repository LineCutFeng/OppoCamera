package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 ThumbLineContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/ThumbLineContract\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n1117#5,4:141\n*E\n"})
/* loaded from: classes9.dex */
public final class i2m implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f5328a;
    public final /* synthetic */ ValueAnimator b;
    public final /* synthetic */ ValueAnimator c;

    public i2m(ValueAnimator valueAnimator, ValueAnimator valueAnimator2, ValueAnimator valueAnimator3) {
        this.f5328a = valueAnimator;
        this.b = valueAnimator2;
        this.c = valueAnimator3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f5328a.start();
        this.b.start();
        this.c.start();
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
