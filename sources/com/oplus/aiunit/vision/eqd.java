package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSetCoverTipsView;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 OLiveSetCoverTipsView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSetCoverTipsView\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n214#3,5:139\n98#4:144\n97#5:145\n*E\n"})
/* loaded from: classes10.dex */
public final class eqd implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OLiveSetCoverTipsView f3802a;

    public eqd(OLiveSetCoverTipsView oLiveSetCoverTipsView) {
        this.f3802a = oLiveSetCoverTipsView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OLiveSetCoverTipsView oLiveSetCoverTipsView = this.f3802a;
        oLiveSetCoverTipsView.setVisibility(8);
        oLiveSetCoverTipsView.setAlpha(1.0f);
        oLiveSetCoverTipsView.setScaleX(1.0f);
        oLiveSetCoverTipsView.setScaleY(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
