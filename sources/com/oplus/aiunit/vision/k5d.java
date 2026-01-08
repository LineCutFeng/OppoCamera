package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.widget.LinearLayout;
import com.coui.appcompat.button.COUILoadingButton;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.gallery.photoeditor.widget.EditorDownloadProgressButton;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 6 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n897#3,3:139\n900#3,4:144\n283#4,2:142\n98#5:148\n97#6:149\n*S KotlinDebug\n*F\n+ 1 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection\n*L\n899#1:142,2\n*E\n"})
/* loaded from: classes10.dex */
public final class k5d implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MosaicSection f6157a;
    public final /* synthetic */ MosaicStatus.OperationMode b;

    public k5d(MosaicSection mosaicSection, MosaicStatus.OperationMode operationMode) {
        this.f6157a = mosaicSection;
        this.b = operationMode;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        MosaicSection mosaicSection = this.f6157a;
        EditorDownloadProgressButton editorDownloadProgressButton = mosaicSection.b0;
        if (editorDownloadProgressButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton = null;
        }
        boolean z = true;
        editorDownloadProgressButton.setClickable(true);
        COUILoadingButton cOUILoadingButton = mosaicSection.a0;
        if (cOUILoadingButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicManual");
            cOUILoadingButton = null;
        }
        cOUILoadingButton.setClickable(true);
        LinearLayout linearLayout = mosaicSection.W;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
            linearLayout = null;
        }
        int i = 0;
        if (mosaicSection.G0().isSupport() && mosaicSection.I0()) {
            z = false;
        }
        if (z) {
            i = 4;
        }
        linearLayout.setVisibility(i);
        MosaicSection.c cVar = mosaicSection.c0;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
            cVar = null;
        }
        List<sl6> list = mosaicSection.C0().f14839a.get(this.b);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        cVar.O(list);
        boolean I0 = mosaicSection.I0();
        vpa vpa = mosaicSection.j;
        if (I0) {
            MosaicStatus.BrushStyle brushStyle = (MosaicStatus.BrushStyle) han.b(vpa, "MosaicVM/AutoBrushStyleStatus");
            if (brushStyle == null) {
                brushStyle = MosaicStatus.BrushStyle.Pixel;
            }
            mosaicSection.N0(brushStyle);
        } else {
            MosaicStatus.BrushStyle brushStyle2 = (MosaicStatus.BrushStyle) han.b(vpa, "MosaicVM/ManualBrushStyleStatus");
            if (brushStyle2 == null) {
                brushStyle2 = MosaicStatus.BrushStyle.Pixel;
            }
            mosaicSection.O0(brushStyle2);
        }
        mosaicSection.j0 = null;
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
