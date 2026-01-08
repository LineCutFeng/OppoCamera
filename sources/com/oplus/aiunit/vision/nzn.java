package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkStyleAdapter;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 WatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkStyleAdapter$WatermarkStyleSelectableAnimation\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n282#4,4:140\n97#5:144\n*E\n"})
/* loaded from: classes10.dex */
public final class nzn implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkStyleAdapter.a f7851a;

    public nzn(WatermarkStyleAdapter.a aVar) {
        this.f7851a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        h3a h3a;
        WatermarkStyleAdapter.a aVar = this.f7851a;
        Drawable b = aVar.b(aVar.c);
        if (b != null && (h3a = aVar.b) != null) {
            h3a.z(b);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
