package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.photoeditor.widget.DownloadState;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ul6 implements z2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fm6 f10849a;

    public /* synthetic */ ul6(fm6 fm6) {
        this.f10849a = fm6;
    }

    @Override // com.oplus.aiunit.vision.z2a
    public final void a(int i) {
        fm6 fm6 = this.f10849a;
        fm6.getClass();
        kg8.e("EditorMosaicUIController", "finish, alertType = " + i, null);
        vn0<Bundle> vn0 = fm6.A;
        y2a y2a = vn0.c;
        if (y2a != null) {
            y2a.dismiss();
        }
        vn0.c = null;
        if (i == 200 || i == 110) {
            fm6.F.setState(DownloadState.STATE_DOWNLOAD_FINISH);
            fm6.F.setCompoundDrawables(null, null, null, null);
            fm6.z0();
        }
    }
}
