package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.ly1;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformWatermarkComponent.kt */
@SourceDebugExtension({"SMAP\nTransformWatermarkComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformWatermarkComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/TransformWatermarkComponent\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,145:1\n350#2:146\n350#2:147\n350#2:148\n350#2:149\n350#2:150\n*S KotlinDebug\n*F\n+ 1 TransformWatermarkComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/TransformWatermarkComponent\n*L\n83#1:146\n114#1:147\n127#1:148\n133#1:149\n138#1:150\n*E\n"})
/* loaded from: classes10.dex */
public final class lum extends ly1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lum(ala<EditingFragment, EditingVM> ala, LayoutInflater layoutInflater, Function1<? super View, Unit> function1, Function1<? super View, Unit> function12) {
        super(ala, layoutInflater, function1, function12);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(function1, "attachView");
        Intrinsics.checkNotNullParameter(function12, "detachView");
    }

    @Override // com.oplus.aiunit.vision.ly1
    public final void d(ly1.c cVar) {
        Resources resources;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(cVar, "updatePositionResult");
        View view = this.e;
        if (view == null) {
            cVar.invoke((ly1.c) Boolean.FALSE);
            return;
        }
        ala<EditingFragment, EditingVM> ala = this.f6960a;
        Context context = ala.Y().getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (context != null) {
            resources = context.getResources();
        } else {
            resources = null;
        }
        if (resources == null) {
            cVar.invoke((ly1.c) Boolean.FALSE);
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        View e = ala.e();
        int i4 = R$id.default_preview_area;
        RelativeLayout relativeLayout = (RelativeLayout) e.findViewById(i4);
        AppUiResponder.b k = ala.Y().k();
        int i5 = 0;
        if (k.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
            z = true;
        } else {
            z = false;
        }
        boolean d = bq4.d("is_tablet", false, false);
        layoutParams.addRule(2, i4);
        if (kw6.t(k)) {
            layoutParams.removeRule(14);
            layoutParams.addRule(9);
            layoutParams.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_watermark_height_landscape);
            int width = view.getWidth();
            View findViewById = ala.e().findViewById(i4);
            layoutParams.leftMargin = ((findViewById.getRight() + findViewById.getLeft()) / 2) - (width / 2);
            Intrinsics.checkNotNull(relativeLayout);
            ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            }
            if (marginLayoutParams2 != null) {
                i5 = marginLayoutParams2.topMargin;
            }
            int i6 = -i5;
            if (d) {
                i3 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_tablet_watermark_margin_bottom);
            } else if (z) {
                i3 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_small_landscape_watermark_margin_bottom);
            } else {
                i3 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_large_watermark_margin_bottom);
            }
            layoutParams.bottomMargin = i6 + i3;
        } else {
            Intrinsics.checkNotNull(relativeLayout);
            layoutParams.removeRule(9);
            layoutParams.addRule(14);
            int i7 = R$dimen.picture3d_editor_image_quality_enhance_watermark_height;
            layoutParams.height = resources.getDimensionPixelSize(i7);
            layoutParams.leftMargin = 0;
            ViewGroup.LayoutParams layoutParams3 = relativeLayout.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i = marginLayoutParams.topMargin;
            } else {
                i = 0;
            }
            int i8 = -i;
            if (d) {
                i2 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_tablet_watermark_margin_bottom);
            } else if (z) {
                i2 = 0;
            } else {
                i2 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_large_watermark_margin_bottom);
            }
            layoutParams.bottomMargin = i8 + i2;
            if (d) {
                ViewGroup.LayoutParams layoutParams4 = relativeLayout.getLayoutParams();
                if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                }
                if (marginLayoutParams2 != null) {
                    i5 = marginLayoutParams2.topMargin;
                }
                layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_tablet_watermark_margin_bottom) + (-i5);
                layoutParams.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_tablet_watermark_height);
            } else if (z) {
                ViewGroup.LayoutParams layoutParams5 = relativeLayout.getLayoutParams();
                if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5;
                }
                if (marginLayoutParams2 != null) {
                    i5 = marginLayoutParams2.topMargin;
                }
                layoutParams.bottomMargin = -i5;
                layoutParams.height = resources.getDimensionPixelSize(i7);
            } else {
                ViewGroup.LayoutParams layoutParams6 = relativeLayout.getLayoutParams();
                if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
                }
                if (marginLayoutParams2 != null) {
                    i5 = marginLayoutParams2.topMargin;
                }
                layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_large_watermark_margin_bottom) + (-i5);
                layoutParams.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_large_watermark_height);
            }
        }
        cVar.invoke((ly1.c) Boolean.TRUE);
        view.setLayoutParams(layoutParams);
    }
}
