package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.animation.Animation;
import com.coui.appcompat.animation.COUIAnimationListenerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IconPressAnimationHelper.kt */
/* loaded from: classes10.dex */
public final class oqa extends COUIAnimationListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f8167a;

    public oqa(ValueAnimator valueAnimator) {
        this.f8167a = valueAnimator;
    }

    @Override // com.coui.appcompat.animation.COUIAnimationListenerAdapter, android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ValueAnimator valueAnimator = this.f8167a;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
