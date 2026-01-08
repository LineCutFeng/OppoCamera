package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.SpringFestivalWatermarkStyleAdapter;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 SpringFestivalWatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/SpringFestivalWatermarkStyleAdapter$SpringWatermarkSelectableAnimation\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n245#3,4:139\n98#4:143\n97#5:144\n*E\n"})
/* loaded from: classes10.dex */
public final class s4l implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpringFestivalWatermarkStyleAdapter.a f9760a;

    public s4l(SpringFestivalWatermarkStyleAdapter.a aVar) {
        this.f9760a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h3a h3a;
        SpringFestivalWatermarkStyleAdapter.a aVar = this.f9760a;
        Drawable b = aVar.b(aVar.c);
        if (b != null && (h3a = aVar.b) != null) {
            h3a.z(b);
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
