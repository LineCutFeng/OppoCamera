package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.supertext.core.view.ExtractionIconView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExtractionIconView.kt */
/* loaded from: classes5.dex */
public final class lm7 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExtractionIconView f6834a;

    public lm7(ExtractionIconView extractionIconView) {
        this.f6834a = extractionIconView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        ExtractionIconView extractionIconView = this.f6834a;
        extractionIconView.e.c.removeAllListeners();
        extractionIconView.setMinAndMaxFrame(12, 46);
        extractionIconView.setRepeatCount(-1);
        extractionIconView.playAnimation();
    }
}
