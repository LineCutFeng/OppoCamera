package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingGuideDialogBuilder.kt */
/* loaded from: classes8.dex */
public final class l60 implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AiLightingGuideDialogBuilder f6637a;

    public l60(AiLightingGuideDialogBuilder aiLightingGuideDialogBuilder) {
        this.f6637a = aiLightingGuideDialogBuilder;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        AiLightingGuideDialogBuilder.a(this.f6637a);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        AiLightingGuideDialogBuilder.a(this.f6637a);
    }
}
