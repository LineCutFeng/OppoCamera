package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class xwd implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ axd f12302a;
    public final /* synthetic */ hca.a b;

    public /* synthetic */ xwd(axd axd, zfi zfi) {
        this.f12302a = axd;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        boolean z2;
        axd axd = this.f12302a;
        Intrinsics.checkNotNullParameter(axd, "this$0");
        hca.a<Bundle, Unit> aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "$chain");
        Intrinsics.checkNotNullParameter(connectType, "<anonymous parameter 0>");
        axd.getClass();
        if (NetworkMonitor.b()) {
            z2 = bq4.e("olive_cover_proxdr_plugins_network_install_agreed", false, 6);
        } else {
            z2 = bq4.e("olive_cover_proxdr_plugins_normal_install_agreed", false, 6);
        }
        if (!z2 || !z) {
            kg8.c("ModelDownloadInterceptor", 3, new ywd(z2, z));
            axd.c(aVar);
        }
    }
}
