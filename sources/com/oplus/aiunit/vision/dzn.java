package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkSection.kt */
/* loaded from: classes10.dex */
public final class dzn implements CustomInfoEditDialogHelper.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkSection f3490a;
    public final /* synthetic */ Context b;

    public dzn(WatermarkSection watermarkSection, BaseActivity baseActivity) {
        this.f3490a = watermarkSection;
        this.b = baseActivity;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.b
    public final void a(int i) {
        CustomInfoEditDialogHelper customInfoEditDialogHelper;
        if (i == 1 && (customInfoEditDialogHelper = this.f3490a.Q) != null) {
            String string = this.b.getString(R$string.picture_editor_privacy_watermark_diy_input_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            customInfoEditDialogHelper.b(string);
        }
    }
}
