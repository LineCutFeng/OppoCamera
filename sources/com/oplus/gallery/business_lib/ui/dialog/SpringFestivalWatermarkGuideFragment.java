package com.oplus.gallery.business_lib.ui.dialog;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.button.COUIButton;
import com.oplus.aiunit.vision.bkj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n4l;
import com.oplus.aiunit.vision.tlk;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.ui.dialog.ui.DialogSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpringFestivalWatermarkGuidePanelDialog.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/SpringFestivalWatermarkGuideFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSpringFestivalWatermarkGuidePanelDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringFestivalWatermarkGuidePanelDialog.kt\ncom/oplus/gallery/business_lib/ui/dialog/SpringFestivalWatermarkGuideFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,257:1\n329#2,4:258\n329#2,4:262\n329#2,4:266\n*S KotlinDebug\n*F\n+ 1 SpringFestivalWatermarkGuidePanelDialog.kt\ncom/oplus/gallery/business_lib/ui/dialog/SpringFestivalWatermarkGuideFragment\n*L\n235#1:258,4\n238#1:262,4\n186#1:266,4\n*E\n"})
/* loaded from: classes8.dex */
public final class SpringFestivalWatermarkGuideFragment extends BaseFragment {
    public static final /* synthetic */ int G = 0;
    public int C;
    public View.OnClickListener D;
    public SuitableSizeTextView E;
    public SuitableSizeTextView F;

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        boolean z;
        int i;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ((COUIButton) view.requireViewById(R$id.btn_spring_festival_watermark_guide)).setOnClickListener(new tlk(this, 1));
        Resources resources = view.getResources();
        this.E = (SuitableSizeTextView) view.requireViewById(R$id.invisible_title_text);
        this.F = (SuitableSizeTextView) view.requireViewById(R$id.invisible_desc_text);
        DialogSizeForm.a aVar = DialogSizeForm.Companion;
        AppUiResponder.b k = k();
        aVar.getClass();
        DialogSizeForm a2 = DialogSizeForm.a.a(k);
        SuitableSizeTextView suitableSizeTextView = this.E;
        SuitableSizeTextView suitableSizeTextView2 = this.F;
        Intrinsics.checkNotNull(resources);
        if (a2 == DialogSizeForm.MEDIUM_SCREEN_NARROW) {
            z = true;
        } else {
            z = false;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.base_common_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.base_multiple_page_guides_text_field_margin_start);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R$dimen.base_multiple_page_guides_image_field_min_size);
        if (suitableSizeTextView != null) {
            suitableSizeTextView.setText(resources.getString(R$string.basebiz_spring_festival_watermark_guide_panel_title));
        }
        if (suitableSizeTextView2 != null) {
            suitableSizeTextView2.setText(resources.getString(R$string.basebiz_spring_festival_watermark_guide_panel_description));
        }
        if (z) {
            i = (this.C - dimensionPixelSize3) - dimensionPixelSize2;
        } else {
            i = this.C;
        }
        int i2 = i - (dimensionPixelSize * 2);
        if (suitableSizeTextView != null) {
            ViewGroup.LayoutParams layoutParams = suitableSizeTextView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i2;
                suitableSizeTextView.setLayoutParams(layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        if (suitableSizeTextView2 != null) {
            ViewGroup.LayoutParams layoutParams2 = suitableSizeTextView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = i2;
                suitableSizeTextView2.setLayoutParams(layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        kg8.i("SpringFestivalWatermarkGuideFragment", new n4l(a2), 2);
        View requireViewById = view.requireViewById(R$id.pager_spring_festival_watermark_guide);
        if (requireViewById instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) requireViewById;
        } else {
            constraintLayout = null;
        }
        if (constraintLayout != null) {
            constraintLayout.post(new bkj(1, this, view, resources));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.base_dialog_spring_festival_watermark_guid;
    }
}
