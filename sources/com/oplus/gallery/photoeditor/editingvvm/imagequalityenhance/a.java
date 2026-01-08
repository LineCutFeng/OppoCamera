package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
/* loaded from: classes10.dex */
public final class a extends ImageQualityEnhanceIntroductionDialogBuilder.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f14819a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ValueAnimator c;

    public a(ValueAnimator valueAnimator, ConstraintLayout constraintLayout, boolean z) {
        this.f14819a = z;
        this.b = constraintLayout;
        this.c = valueAnimator;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder.a, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (!this.f14819a) {
            this.b.setVisibility(8);
        }
        ValueAnimator valueAnimator = this.c;
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder.a, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (this.f14819a) {
            this.b.setVisibility(0);
        }
    }
}
