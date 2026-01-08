package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IconPressAnimationHelper.kt */
/* loaded from: classes10.dex */
public final class pqa {

    /* renamed from: a  reason: collision with root package name */
    public final View f8612a;
    public ValueAnimator b;
    public float c = 1.0f;
    public boolean d;

    public pqa(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "view");
        this.f8612a = imageView;
    }

    public final void a(float f, View view) {
        if (!this.d) {
            view.clearAnimation();
            PathInterpolator pathInterpolator = ish.f5621a;
            ScaleAnimation scaleAnimation = new ScaleAnimation(f, 1.0f, f, 1.0f, ((float) view.getWidth()) / 2.0f, ((float) view.getHeight()) / 2.0f);
            scaleAnimation.setDuration(355);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setInterpolator(ish.f5621a);
            view.startAnimation(scaleAnimation);
        }
    }

    public final void b(ValueAnimator valueAnimator, boolean z) {
        boolean z2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            if (z || ((float) valueAnimator.getCurrentPlayTime()) >= ((float) valueAnimator.getDuration()) * 0.4f) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.d = z2;
            if (!z2) {
                valueAnimator.cancel();
            }
        }
    }
}
