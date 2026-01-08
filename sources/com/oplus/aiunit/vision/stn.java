package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import kotlin.Unit;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class stn implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkMasterSection f10076a;

    public stn(WatermarkMasterSection watermarkMasterSection) {
        this.f10076a = watermarkMasterSection;
    }

    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        gmd<Unit> gmd = this.f10076a.F;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.PRIVACY_DIALOG_POSITIVE_CLICK, null, 0, 0, null, null, null, null, false, 1073741822));
        }
    }
}
