package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class cxn implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3037a;
    public final /* synthetic */ ValueAnimator b;

    public cxn(ViewGroup viewGroup, ValueAnimator valueAnimator) {
        this.f3037a = viewGroup;
        this.b = valueAnimator;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewGroup viewGroup = this.f3037a;
        if (viewGroup == null) {
            return true;
        }
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        Object animatedValue = this.b.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        viewGroup.setClipBounds(new Rect(0, ((Integer) animatedValue).intValue(), viewGroup.getWidth(), viewGroup.getHeight()));
        return true;
    }
}
