package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.rn;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.proxdr.plugins.checker.OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public final class wwd implements rn.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor f11885a;

    public wwd(OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor) {
        this.f11885a = oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor;
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void c(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        this.f11885a.b();
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onProgress(int i) {
        OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor = this.f11885a;
        if (!oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.f14877a && oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.b != i) {
            oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.b = i;
            OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.d(new OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.a.d(i));
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onSuccess() {
        OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor = this.f11885a;
        if (!oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.f14877a) {
            kg8.b("ModelBackgroundDownloadInterceptor", 3, "[downloadSuccess]");
            jxd.e = null;
            OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.d(OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.a.c.f14880a);
            uwd uwd = oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.c;
            if (uwd != null) {
                NetworkMonitor.f(uwd);
            }
            oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.c = null;
            oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.c();
            hca.a<Bundle, Unit> aVar = oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.e;
            if (aVar != null) {
                aVar.a(aVar.getParam());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onCancel() {
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onStart() {
    }
}
