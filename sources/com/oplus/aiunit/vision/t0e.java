package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveOrignalRecommendView;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 OliveOrignalRecommendView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OliveOrignalRecommendView\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n107#3,3:139\n98#4:142\n97#5:143\n*E\n"})
/* loaded from: classes10.dex */
public final class t0e implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveOrignalRecommendView f10165a;

    public t0e(OliveOrignalRecommendView oliveOrignalRecommendView) {
        this.f10165a = oliveOrignalRecommendView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OliveOrignalRecommendView oliveOrignalRecommendView = this.f10165a;
        oliveOrignalRecommendView.setVisibility(4);
        oliveOrignalRecommendView.setAlpha(0.5f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
