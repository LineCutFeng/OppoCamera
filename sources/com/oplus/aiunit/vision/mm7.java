package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.supertext.core.view.ExtractionIconView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExtractionIconView.kt */
/* loaded from: classes5.dex */
public final class mm7 extends AnimatorListenerAdapter {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExtractionIconView f7233a;

    public mm7(ExtractionIconView extractionIconView) {
        this.f7233a = extractionIconView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        ExtractionIconView extractionIconView = this.f7233a;
        extractionIconView.e.c.removeAllListeners();
        extractionIconView.post(new x4i(extractionIconView, 12));
    }
}
