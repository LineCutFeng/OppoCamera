package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class t2d extends he1 {
    public final Context e;
    public final c10 f;
    public final mt5 g;
    public final String h;

    public t2d(Context context, c10 c10, mt5 mt5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c10, "aiFilterDialogHelper");
        Intrinsics.checkNotNullParameter(mt5, "downloadObserver");
        this.e = context;
        this.f = c10;
        this.g = mt5;
        this.h = context.getResources().getString(R$string.picture3d_ai_filter_dialog_install_title);
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        super.a(ofi, y2a, z2a, vn0);
        this.g.b = new s2d(y2a, this);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        if (vn0 == null || vn0.b != 6) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        f77 f77 = new f77();
        w5j w5j = new w5j(context, this.h, 7, false);
        w5j.f = null;
        w5j.g = null;
        w5j.h = f77;
        return w5j;
    }
}
