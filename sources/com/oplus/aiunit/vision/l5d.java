package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.coui.appcompat.button.COUILoadingButton;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.photoeditor.widget.EditorDownloadProgressButton;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n892#5,4:141\n*E\n"})
/* loaded from: classes10.dex */
public final class l5d implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MosaicSection f6626a;

    public l5d(MosaicSection mosaicSection) {
        this.f6626a = mosaicSection;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        MosaicSection mosaicSection = this.f6626a;
        EditorDownloadProgressButton editorDownloadProgressButton = mosaicSection.b0;
        COUILoadingButton cOUILoadingButton = null;
        if (editorDownloadProgressButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton = null;
        }
        editorDownloadProgressButton.setClickable(false);
        COUILoadingButton cOUILoadingButton2 = mosaicSection.a0;
        if (cOUILoadingButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicManual");
        } else {
            cOUILoadingButton = cOUILoadingButton2;
        }
        cOUILoadingButton.setClickable(false);
        mosaicSection.c1(false);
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
