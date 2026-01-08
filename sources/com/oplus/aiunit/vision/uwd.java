package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.proxdr.plugins.checker.OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class uwd implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor f11005a;

    public /* synthetic */ uwd(OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor) {
        this.f11005a = oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        boolean z2;
        OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor = this.f11005a;
        Intrinsics.checkNotNullParameter(oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor, "this$0");
        Intrinsics.checkNotNullParameter(connectType, "<anonymous parameter 0>");
        oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.getClass();
        if (NetworkMonitor.b()) {
            z2 = bq4.e("olive_cover_proxdr_plugins_network_install_agreed", false, 6);
        } else {
            z2 = bq4.e("olive_cover_proxdr_plugins_normal_install_agreed", false, 6);
        }
        if (!z2 || !z) {
            kg8.c("ModelBackgroundDownloadInterceptor", 3, new vwd(z2, z));
            oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.b();
        }
    }
}
