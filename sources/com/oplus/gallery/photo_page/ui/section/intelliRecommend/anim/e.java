package com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalFuncItemAnimator.kt */
/* loaded from: classes9.dex */
public final class e extends NormalFuncItemAnimator.a {
    public final /* synthetic */ RecyclerView.ViewHolder d;
    public final /* synthetic */ NormalFuncItemAnimator e;
    public final /* synthetic */ View f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(RecyclerView.ViewHolder viewHolder, NormalFuncItemAnimator normalFuncItemAnimator, View view) {
        super(viewHolder, EventType.STATE_PACKAGE_CHANGED_REMOVE);
        this.d = viewHolder;
        this.e = normalFuncItemAnimator;
        this.f = view;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator.a, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        NormalFuncItemAnimator normalFuncItemAnimator = this.e;
        LinkedHashSet linkedHashSet = normalFuncItemAnimator.g;
        RecyclerView.ViewHolder viewHolder = this.d;
        linkedHashSet.remove(viewHolder);
        normalFuncItemAnimator.dispatchRemoveFinished(viewHolder);
        NormalFuncItemAnimator.a(this.f);
        if (!normalFuncItemAnimator.isRunning()) {
            normalFuncItemAnimator.dispatchAnimationsFinished();
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator.a, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationStart(animator);
        this.e.dispatchRemoveStarting(this.d);
    }
}
