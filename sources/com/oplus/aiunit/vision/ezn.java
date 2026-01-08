package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.SpringFestivalWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.Unit;

/* compiled from: WatermarkSection.kt */
/* loaded from: classes10.dex */
public final class ezn implements CustomInfoEditDialogHelper.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkSection f3905a;
    public final /* synthetic */ int b;

    public ezn(WatermarkSection watermarkSection, int i) {
        this.f3905a = watermarkSection;
        this.b = i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void a() {
        gmd<Unit> gmd;
        WatermarkSection watermarkSection = this.f3905a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkSection.R;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter = watermarkSection.v;
        int i = this.b;
        if (springFestivalWatermarkStyleAdapter != null) {
            springFestivalWatermarkStyleAdapter.L(i);
        }
        if (i == SpringFestivalStyle.LOTS.ordinal() && (gmd = watermarkSection.T) != null) {
            gmd.a(new w0o(WatermarkUiBeanId.SET_SPRING_ITEM_TEXT, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, this.b, R$string.picture_editor_text_watermark_spring_festival_lots_again, false, false, false, 121634814));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void c(String str) {
        WatermarkSection watermarkSection = this.f3905a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkSection.R;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        gmd<Unit> gmd = watermarkSection.T;
        if (gmd != null) {
            gmd.a(new w0o(WatermarkUiBeanId.SET_SPRING_WATERMARK_CUSTOMINFO, null, 0, SpringFestivalStyle.CUSTOM.ordinal(), str, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217614));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void b(String str) {
    }
}
