package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.RuleNameView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RuleNameView.kt */
/* loaded from: classes10.dex */
public final class n7j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RuleNameView f7474a;

    public n7j(RuleNameView ruleNameView) {
        this.f7474a = ruleNameView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f7474a.b = null;
        super.onAnimationEnd(animator);
    }
}
