package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import com.oplus.gallery.photoeditor.editingvvm.component.f;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class z1d implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f12806a;
    public final /* synthetic */ hca.a b;

    public /* synthetic */ z1d(f fVar, zfi zfi) {
        this.f12806a = fVar;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        f fVar = this.f12806a;
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        hca.a<Bundle, Unit> aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "$chain");
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        if (connectType == NetworkMonitor.ConnectType.MOBILE && z && !vid.c()) {
            kg8.b("ModelDownloadAndInstallInterceptor", 3, "[onStateChange]: mobile but not allowed");
            fVar.getClass();
            kg8.b("ModelDownloadAndInstallInterceptor", 3, "[cancelDownload]");
            fVar.g = true;
            z1d z1d = fVar.j;
            if (z1d != null) {
                NetworkMonitor.f(z1d);
            }
            fVar.j = null;
            a aVar2 = fVar.e;
            aVar2.f14789a = null;
            aVar2.b = null;
            fVar.d.h();
            fVar.c(aVar, null);
        }
    }
}
