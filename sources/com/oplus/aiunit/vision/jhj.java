package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeamlessTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class jhj extends Animation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ thj f5902a;

    public jhj(thj thj) {
        this.f5902a = thj;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        Drawable foreground;
        Intrinsics.checkNotNullParameter(transformation, "t");
        int i = 80 - ((int) (((float) 80) * f));
        View view = this.f5902a.b;
        if (view != null && (foreground = view.getForeground()) != null && foreground.getAlpha() != i) {
            foreground.setAlpha(i);
        }
    }
}
