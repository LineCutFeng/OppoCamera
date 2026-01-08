package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.Unit;

/* compiled from: WatermarkSection.kt */
/* loaded from: classes10.dex */
public final class zyn implements CustomInfoEditDialogHelper.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkSection f13193a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;

    public zyn(WatermarkSection watermarkSection, View view, int i) {
        this.f13193a = watermarkSection;
        this.b = view;
        this.c = i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void a() {
        CustomInfoEditDialogHelper customInfoEditDialogHelper = this.f13193a.P;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void c(String str) {
        WatermarkSection watermarkSection = this.f13193a;
        gmd<Unit> gmd = watermarkSection.T;
        if (gmd != null) {
            gmd.a(new w0o(WatermarkUiBeanId.SET_WATERMARK_CUSTOM_INFO, null, 0, 0, null, false, 0, 0, str, 0, 0, 0, 0, 0, false, false, false, 134217214));
        }
        CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkSection.P;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        WatermarkMenuAdapter watermarkMenuAdapter = watermarkSection.q;
        if (watermarkMenuAdapter != null) {
            watermarkMenuAdapter.T(this.c, this.b);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void b(String str) {
    }
}
