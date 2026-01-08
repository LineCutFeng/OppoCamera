package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.photoeditor.editingvvm.component.ScanBackgroundInterceptor;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class wdj implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ScanBackgroundInterceptor f11661a;
    public final /* synthetic */ hca.a b;

    public /* synthetic */ wdj(ScanBackgroundInterceptor scanBackgroundInterceptor, zfi zfi) {
        this.f11661a = scanBackgroundInterceptor;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        ScanBackgroundInterceptor scanBackgroundInterceptor = this.f11661a;
        Intrinsics.checkNotNullParameter(scanBackgroundInterceptor, "this$0");
        hca.a<Bundle, Unit> aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "$chain");
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        if (connectType == NetworkMonitor.ConnectType.MOBILE && z && !vid.c()) {
            kg8.b("ScanBackgroundInterceptor", 3, "[onStateChange]  mobile but not allowed");
            scanBackgroundInterceptor.b();
            kg8.b("ScanBackgroundInterceptor", 3, "[postCancelNotification]");
            t3c.a().postDelayed(new bk3(scanBackgroundInterceptor, 7), 1000);
            scanBackgroundInterceptor.c(aVar, null, null);
        }
    }
}
