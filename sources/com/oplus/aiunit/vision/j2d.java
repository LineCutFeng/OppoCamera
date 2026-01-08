package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.photoeditor.editingvvm.component.g;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class j2d implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f5725a;
    public final /* synthetic */ hca.a b;

    public /* synthetic */ j2d(g gVar, hca.a aVar) {
        this.f5725a = gVar;
        this.b = aVar;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        g gVar = this.f5725a;
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        hca.a<Bundle, Unit> aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "$chain");
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        if (connectType == NetworkMonitor.ConnectType.MOBILE && z && !vid.c()) {
            kg8.e("ModelDownloadInterceptor", "[onStateChange]: mobile but not allowed", null);
            gVar.getClass();
            kg8.e("ModelDownloadInterceptor", "[cancelDownload] ", null);
            gVar.d = true;
            j2d j2d = gVar.e;
            if (j2d != null) {
                NetworkMonitor.f(j2d);
            }
            gVar.e = null;
            gVar.f14795a.h();
            gVar.c(aVar, false);
            Bundle param = aVar.getParam();
            param.putBoolean("switch_to_mobile", true);
            aVar.b(param);
        }
    }
}
