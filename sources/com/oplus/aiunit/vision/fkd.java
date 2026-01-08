package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public final class fkd extends he1 {
    public final Context e;
    public final String f;

    public fkd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
        this.f = context.getResources().getString(R$string.common_network_disconnected);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        return !NetworkMonitor.d;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return new fim(2, this.f, new ekd(this));
    }
}
