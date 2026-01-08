package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vhd implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xhd f11264a;
    public final /* synthetic */ hca.a b;

    public /* synthetic */ vhd(xhd xhd, hca.a aVar) {
        this.f11264a = xhd;
        this.b = aVar;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        xhd xhd = this.f11264a;
        Intrinsics.checkNotNullParameter(xhd, "this$0");
        hca.a<Bundle, Unit> aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "$chain");
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        kg8.c("NetworkConfirmInterceptor", 3, new whd(connectType, z));
        if (z) {
            xhd.g(aVar);
            vhd vhd = xhd.c;
            if (vhd != null) {
                NetworkMonitor.f(vhd);
            }
        }
    }
}
