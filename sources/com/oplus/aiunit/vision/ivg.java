package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 PhotoSlotContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/photoslot/PhotoSlotContract\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n381#3,9:139\n98#4:148\n97#5:149\n*E\n"})
/* loaded from: classes9.dex */
public final class ivg implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f5649a;
    public final /* synthetic */ yug b;

    public ivg(d dVar, yug yug) {
        this.f5649a = dVar;
        this.b = yug;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f5649a;
        dVar.w(0.0f);
        if (dVar.c != null) {
            dVar.f().setThumbnailVisibility(4);
        }
        dVar.w(1.0f);
        yug yug = this.b;
        if (Intrinsics.areEqual(yug.q().U().k.getValue(), Boolean.TRUE)) {
            yug.q().U().x(null);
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
