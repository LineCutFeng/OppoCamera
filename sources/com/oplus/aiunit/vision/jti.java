package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.repair.RepairSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RepairSection.kt */
/* loaded from: classes10.dex */
public final class jti implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RepairSection f6044a;

    public jti(RepairSection repairSection) {
        this.f6044a = repairSection;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = this.f6044a.t;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }
}
