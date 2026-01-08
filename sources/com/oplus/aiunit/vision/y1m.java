package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 ThumbLineContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/ThumbLineContract\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n1299#4,4:140\n97#5:144\n*E\n"})
/* loaded from: classes9.dex */
public final class y1m implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f12363a;
    public final /* synthetic */ ValueAnimator b;
    public final /* synthetic */ Function0 c;

    public y1m(ValueAnimator valueAnimator, ValueAnimator valueAnimator2, b2m b2m) {
        this.f12363a = valueAnimator;
        this.b = valueAnimator2;
        this.c = b2m;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f12363a.cancel();
        this.b.cancel();
        this.c.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
