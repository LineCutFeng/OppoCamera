package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorPrivacyWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class ip6 implements CustomInfoEditDialogHelper.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gp6 f5586a;
    public final /* synthetic */ Context b;

    public ip6(gp6 gp6, Context context) {
        this.f5586a = gp6;
        this.b = context;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.b
    public final void a(int i) {
        CustomInfoEditDialogHelper customInfoEditDialogHelper;
        if (i == 1 && (customInfoEditDialogHelper = this.f5586a.E) != null) {
            String string = this.b.getString(R$string.picture_editor_privacy_watermark_diy_input_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            customInfoEditDialogHelper.b(string);
        }
    }
}
