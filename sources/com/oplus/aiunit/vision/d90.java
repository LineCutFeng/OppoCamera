package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$string;

/* compiled from: AiRepairPreCheck.java */
/* loaded from: classes10.dex */
public final class d90 extends xsg {
    public final Context d;
    public final vn0<Bundle> e = new vn0<>(new Bundle());
    public final c90 f = new c90(this);

    public d90(BaseActivity baseActivity) {
        this.d = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.xsg
    public final boolean a() {
        wua wua = this.f12252a;
        if (!wua.f11863a) {
            kim.h(this.d.getString(R$string.picture3d_photo_editor_repair_toast_no_face));
        }
        return wua.f11863a;
    }
}
