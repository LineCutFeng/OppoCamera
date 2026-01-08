package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class nx6 implements CustomInfoEditDialogHelper.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dx6 f7822a;
    public final /* synthetic */ Context b;

    public nx6(Context context, dx6 dx6) {
        this.f7822a = dx6;
        this.b = context;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.b
    public final void a(int i) {
        CustomInfoEditDialogHelper customInfoEditDialogHelper;
        if (i == 1 && (customInfoEditDialogHelper = this.f7822a.q0) != null) {
            String string = this.b.getString(R$string.picture_editor_privacy_watermark_diy_input_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            customInfoEditDialogHelper.b(string);
        }
    }
}
