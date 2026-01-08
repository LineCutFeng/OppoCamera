package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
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

/* compiled from: EnhancerWatermarkComponent.kt */
/* loaded from: classes10.dex */
public final class ja7 extends ly1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ja7(ala<EditingFragment, EditingVM> ala, LayoutInflater layoutInflater, Function1<? super View, Unit> function1, Function1<? super View, Unit> function12) {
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
        Intrinsics.checkNotNullParameter(cVar, "updatePositionResult");
        View view = this.e;
        if (view == null) {
            cVar.invoke((ly1.c) Boolean.FALSE);
            return;
        }
        ala<EditingFragment, EditingVM> ala = this.f6960a;
        Context context = ala.Y().getContext();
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
        int i = R$id.title_bar_container;
        layoutParams.addRule(2, i);
        AppUiResponder.b k = ala.Y().k();
        boolean t = kw6.t(k);
        if (k.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
            z = true;
        } else {
            z = false;
        }
        if (t || z) {
            layoutParams.removeRule(14);
            layoutParams.addRule(9);
            int width = view.getWidth();
            View findViewById = ala.e().findViewById(R$id.default_preview_area);
            layoutParams.leftMargin = ((findViewById.getRight() + findViewById.getLeft()) / 2) - (width / 2);
            layoutParams.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_watermark_height_landscape);
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.removeRule(9);
            layoutParams.addRule(14);
            layoutParams.leftMargin = 0;
            layoutParams.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_watermark_height);
            layoutParams.bottomMargin = -((RelativeLayout) ala.e().findViewById(i)).getPaddingTop();
        }
        cVar.invoke((ly1.c) Boolean.TRUE);
        view.setLayoutParams(layoutParams);
    }
}
