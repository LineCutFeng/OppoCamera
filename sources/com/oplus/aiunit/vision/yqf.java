package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.widget.ImageView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDetailsTimeCardView.kt */
@SourceDebugExtension({"SMAP\nPhotoDetailsTimeCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsTimeCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$initAlphaAnimator$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,763:1\n262#2,2:764\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsTimeCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$initAlphaAnimator$1$1\n*L\n628#1:764,2\n*E\n"})
/* loaded from: classes9.dex */
public final class yqf implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f12672a;
    public final /* synthetic */ PhotoDetailsTimeCardView b;

    public yqf(ImageView imageView, PhotoDetailsTimeCardView photoDetailsTimeCardView) {
        this.f12672a = imageView;
        this.b = photoDetailsTimeCardView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f12672a.setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        kg8.b("PhotoDetailsTimeCardView", 3, "initAlphaAnimator animator end");
        ImageView imageView = this.b.r;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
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
