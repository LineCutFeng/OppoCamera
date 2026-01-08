package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeamlessTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class rhj extends Animation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ thj f9486a;

    public rhj(thj thj) {
        this.f9486a = thj;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        Drawable drawable;
        Drawable foreground;
        Intrinsics.checkNotNullParameter(transformation, "t");
        thj thj = this.f9486a;
        View view = thj.b;
        boolean z = false;
        if (!(view == null || (foreground = view.getForeground()) == null || foreground.getAlpha() != 80)) {
            z = true;
        }
        if (!z) {
            View view2 = thj.b;
            if (view2 != null) {
                drawable = view2.getForeground();
            } else {
                drawable = null;
            }
            if (drawable != null) {
                drawable.setAlpha((int) (((float) 80) * f));
            }
        }
    }
}
