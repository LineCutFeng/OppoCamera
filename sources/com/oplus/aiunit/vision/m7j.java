package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.RuleDescriptionView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RuleDescriptionView.kt */
/* loaded from: classes10.dex */
public final class m7j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RuleDescriptionView f7074a;

    public m7j(RuleDescriptionView ruleDescriptionView) {
        this.f7074a = ruleDescriptionView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f7074a.b = null;
        super.onAnimationEnd(animator);
    }
}
