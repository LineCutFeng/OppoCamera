package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: SeamlessTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class qhj extends Animation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ thj f8996a;

    public qhj(thj thj) {
        this.f8996a = thj;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        Drawable foreground;
        int i = (int) ((1.0f - f) * ((float) 255));
        View view = this.f8996a.b;
        if (view != null && (foreground = view.getForeground()) != null && foreground.getAlpha() != i) {
            foreground.setAlpha(i);
        }
    }
}
