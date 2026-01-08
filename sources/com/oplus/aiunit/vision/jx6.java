package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class jx6 implements CustomInfoEditDialogHelper.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dx6 f6081a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;

    public jx6(dx6 dx6, View view, int i) {
        this.f6081a = dx6;
        this.b = view;
        this.c = i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void a() {
        CustomInfoEditDialogHelper customInfoEditDialogHelper = this.f6081a.p0;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void c(String str) {
        dx6 dx6 = this.f6081a;
        dx6.M0(str);
        CustomInfoEditDialogHelper customInfoEditDialogHelper = dx6.p0;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        WatermarkMenuAdapter watermarkMenuAdapter = dx6.Q;
        if (watermarkMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
            watermarkMenuAdapter = null;
        }
        watermarkMenuAdapter.T(this.c, this.b);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void b(String str) {
    }
}
