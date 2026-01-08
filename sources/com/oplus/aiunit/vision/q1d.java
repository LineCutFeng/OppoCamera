package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.photoeditor.editingvvm.component.ModelBackgroundDownloadInterceptor;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class q1d implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ModelBackgroundDownloadInterceptor f8777a;
    public final /* synthetic */ hca.a b;

    public /* synthetic */ q1d(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor, zfi zfi) {
        this.f8777a = modelBackgroundDownloadInterceptor;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.f8777a;
        Intrinsics.checkNotNullParameter(modelBackgroundDownloadInterceptor, "this$0");
        hca.a<Bundle, Unit> aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "$chain");
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        if (connectType == NetworkMonitor.ConnectType.MOBILE && z && !vid.c()) {
            kg8.b("ModelBackgroundDownloadInterceptor", 3, "[onStateChange]  mobile but not allowed");
            modelBackgroundDownloadInterceptor.b();
            kg8.b("ModelBackgroundDownloadInterceptor", 3, "[postCancelNotification]");
            t3c.a().postDelayed(new on4(modelBackgroundDownloadInterceptor, 4), 500);
            modelBackgroundDownloadInterceptor.c(aVar, null);
        }
    }
}
