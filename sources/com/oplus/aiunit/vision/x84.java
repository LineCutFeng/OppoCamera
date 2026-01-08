package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.basebiz.R$string;

/* compiled from: CollageExportViewBinder.kt */
/* loaded from: classes8.dex */
public final class x84 {

    /* renamed from: a  reason: collision with root package name */
    public h6i f12007a;

    public final void a(Activity activity, z84 z84) {
        boolean z;
        h6i h6i = this.f12007a;
        if (h6i == null || !h6i.f()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            h6i.a aVar = new h6i.a(new ContextThemeWrapper(activity, d0m.b()), true);
            aVar.f8573a.setNegativeButton(R$string.base_cancel, (DialogInterface.OnClickListener) new xve(z84, 2));
            aVar.c = new t84(this, 0);
            aVar.i(R$string.common_msg_saving);
            aVar.f(false);
            aVar.e(false);
            h6i k = aVar.a();
            k.k();
            this.f12007a = k;
        }
    }
}
