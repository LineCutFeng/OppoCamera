package com.oplus.gallery.photoeditor.editingvvm.airepair;

import android.animation.Animator;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionPagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairIntroductionPagerAdapter.kt */
/* loaded from: classes10.dex */
public final class a implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIRepairIntroductionPagerAdapter.ViewHolder f14768a;

    public a(AIRepairIntroductionPagerAdapter.ViewHolder viewHolder) {
        this.f14768a = viewHolder;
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
        AIRepairIntroductionPagerAdapter.ViewHolder.D(this.f14768a);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        AIRepairIntroductionPagerAdapter.ViewHolder.D(this.f14768a);
    }
}
