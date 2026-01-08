package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import kotlin.Unit;

/* compiled from: WatermarkSection.kt */
/* loaded from: classes10.dex */
public final class azn implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkSection f2163a;

    public azn(WatermarkSection watermarkSection) {
        this.f2163a = watermarkSection;
    }

    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        WatermarkSection watermarkSection = this.f2163a;
        gmd<Unit> gmd = watermarkSection.T;
        if (gmd != null) {
            gmd.a(new w0o(WatermarkUiBeanId.PRIVACY_DIALOG_POSITIVE_CLICK, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217726));
        }
        WatermarkMenuAdapter watermarkMenuAdapter = watermarkSection.q;
        if (watermarkMenuAdapter != null) {
            watermarkMenuAdapter.S(1, true);
        }
    }
}
