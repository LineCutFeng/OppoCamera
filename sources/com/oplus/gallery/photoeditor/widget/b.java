package com.oplus.gallery.photoeditor.widget;

import android.animation.Animator;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class b implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder f15169a;

    public b(BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder itemViewHolder) {
        this.f15169a = itemViewHolder;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f15169a.e.setVisibility(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }
}
