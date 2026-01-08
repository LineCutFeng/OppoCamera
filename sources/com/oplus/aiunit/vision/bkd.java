package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoNetworkAlertInterceptor.kt */
/* loaded from: classes10.dex */
public final class bkd<D> extends um1<D> {
    public final Context e;

    public bkd(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.e = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<D> vn0) {
        return !NetworkMonitor.d;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return new fim(-1, context.getString(R$string.common_network_disconnected), null);
    }
}
