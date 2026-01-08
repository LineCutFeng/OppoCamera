package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.widget.ImageView;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class exn extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkPersonalizedEditSection f3888a;

    public exn(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
        this.f3888a = watermarkPersonalizedEditSection;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.f3888a;
        ImageView imageView = watermarkPersonalizedEditSection.y;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        }
        ObjectAnimator objectAnimator = watermarkPersonalizedEditSection.H0;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
    }
}
