package com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalFuncItemAnimator.kt */
/* loaded from: classes9.dex */
public final class d extends NormalFuncItemAnimator.a {
    public final /* synthetic */ RecyclerView.ViewHolder d;
    public final /* synthetic */ NormalFuncItemAnimator e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(RecyclerView.ViewHolder viewHolder, NormalFuncItemAnimator normalFuncItemAnimator) {
        super(viewHolder, "move");
        this.d = viewHolder;
        this.e = normalFuncItemAnimator;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator.a, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        NormalFuncItemAnimator normalFuncItemAnimator = this.e;
        LinkedHashSet linkedHashSet = normalFuncItemAnimator.h;
        RecyclerView.ViewHolder viewHolder = this.d;
        linkedHashSet.remove(viewHolder);
        normalFuncItemAnimator.dispatchMoveFinished(viewHolder);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        NormalFuncItemAnimator.a(view);
        if (!normalFuncItemAnimator.isRunning()) {
            normalFuncItemAnimator.dispatchAnimationsFinished();
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator.a, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationStart(animator);
        this.e.dispatchMoveStarting(this.d);
    }
}
