package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSetCoverTipsView;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 OLiveSetCoverTipsView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSetCoverTipsView\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n200#5,2:141\n*E\n"})
/* loaded from: classes10.dex */
public final class fqd implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OLiveSetCoverTipsView f4242a;

    public fqd(OLiveSetCoverTipsView oLiveSetCoverTipsView) {
        this.f4242a = oLiveSetCoverTipsView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f4242a.setVisibility(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
