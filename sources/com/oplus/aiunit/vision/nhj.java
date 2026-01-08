package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: SeamlessTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class nhj extends Animation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ thj f7606a;

    public nhj(thj thj) {
        this.f7606a = thj;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        Drawable foreground = this.f7606a.b.getForeground();
        if (foreground != null) {
            foreground.setAlpha((int) (f * ((float) 255)));
        }
    }
}
