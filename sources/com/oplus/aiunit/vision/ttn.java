package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import kotlin.Unit;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class ttn implements mwe.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkMasterSection f10519a;

    public ttn(WatermarkMasterSection watermarkMasterSection) {
        this.f10519a = watermarkMasterSection;
    }

    @Override // com.oplus.aiunit.vision.mwe.a
    public final void a() {
        gmd<Unit> gmd = this.f10519a.F;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.PRIVACY_DIALOG_NEGATIVE_CLICK, null, 0, 0, null, null, null, null, false, 1073741822));
        }
    }
}
