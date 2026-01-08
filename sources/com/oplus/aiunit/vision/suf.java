package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n523#5:141\n*E\n"})
/* loaded from: classes9.dex */
public final class suf implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoFunctionalSection f10086a;
    public final /* synthetic */ PhotoFunctionalSection.a b;

    public suf(PhotoFunctionalSection photoFunctionalSection, PhotoFunctionalSection.a aVar) {
        this.f10086a = photoFunctionalSection;
        this.b = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = PhotoFunctionalSection.p;
        this.f10086a.k0(this.b);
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
