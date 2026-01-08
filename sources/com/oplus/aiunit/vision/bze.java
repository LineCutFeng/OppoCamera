package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.Interpolator;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 PersonPetAlbumSetHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n*L\n1#1,137:1\n99#2:138\n503#3:139\n98#4:140\n*E\n"})
/* loaded from: classes8.dex */
public final class bze implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vye f2597a;
    public final /* synthetic */ PersonPetAlbumSetHeaderView b;

    public bze(vye vye, PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
        this.f2597a = vye;
        this.b = personPetAlbumSetHeaderView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Function0<Unit> function0 = this.f2597a.k;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        vye vye = this.f2597a;
        vye.getClass();
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = this.b;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(personPetAlbumSetHeaderView, "scaleX", 1.0f, 0.8f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(personPetAlbumSetHeaderView, "scaleY", 1.0f, 0.8f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(personPetAlbumSetHeaderView, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(167L);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.setInterpolator((Interpolator) vye.l.getValue());
        animatorSet.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
