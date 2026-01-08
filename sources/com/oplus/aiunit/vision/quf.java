package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.widget.Button;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 6 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n471#3:139\n262#4,2:140\n98#5:142\n97#6:143\n*S KotlinDebug\n*F\n+ 1 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection\n*L\n471#1:140,2\n*E\n"})
/* loaded from: classes9.dex */
public final class quf implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoFunctionalSection f9174a;
    public final /* synthetic */ boolean b;

    public quf(PhotoFunctionalSection photoFunctionalSection, boolean z) {
        this.f9174a = photoFunctionalSection;
        this.b = z;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        Button button = this.f9174a.k;
        if (button != null) {
            if (this.b) {
                i = 0;
            } else {
                i = 8;
            }
            button.setVisibility(i);
        }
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
