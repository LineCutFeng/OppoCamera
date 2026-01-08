package com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim;

import android.animation.Animator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalFuncItemAnimator.kt */
/* loaded from: classes9.dex */
public final class c extends NormalFuncItemAnimator.a {
    public final /* synthetic */ RecyclerView.ViewHolder d;
    public final /* synthetic */ NormalFuncItemAnimator e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(RecyclerView.ViewHolder viewHolder, NormalFuncItemAnimator normalFuncItemAnimator) {
        super(viewHolder, "change_new");
        this.d = viewHolder;
        this.e = normalFuncItemAnimator;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator.a, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        NormalFuncItemAnimator normalFuncItemAnimator = this.e;
        LinkedHashSet linkedHashSet = normalFuncItemAnimator.i;
        RecyclerView.ViewHolder viewHolder = this.d;
        linkedHashSet.remove(viewHolder);
        normalFuncItemAnimator.dispatchChangeFinished(viewHolder, false);
    }
}
