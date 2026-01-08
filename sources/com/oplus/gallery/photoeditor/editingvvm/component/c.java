package com.oplus.gallery.photoeditor.editingvvm.component;

import android.os.Bundle;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import kotlin.Unit;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class c implements a.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ModelBackgroundDownloadInterceptor f14791a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public c(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor, zfi zfi) {
        this.f14791a = modelBackgroundDownloadInterceptor;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.b
    public final void a() {
        StringBuilder sb = new StringBuilder("[onInstallSuccess] isCanceled:");
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.f14791a;
        al2.b(sb, modelBackgroundDownloadInterceptor.e, "ModelBackgroundDownloadInterceptor", 3);
        if (!modelBackgroundDownloadInterceptor.e) {
            boolean booleanValue = modelBackgroundDownloadInterceptor.c.a(false).getFirst().booleanValue();
            hca.a<Bundle, Unit> aVar = this.b;
            if (booleanValue) {
                modelBackgroundDownloadInterceptor.g = true;
                if (modelBackgroundDownloadInterceptor.d.e >= 10) {
                    modelBackgroundDownloadInterceptor.d(R$string.base_plugin_download_finished);
                    modelBackgroundDownloadInterceptor.e();
                    Bundle param = aVar.getParam();
                    param.putBoolean("background_download", true);
                    aVar.a(param);
                    return;
                }
                return;
            }
            modelBackgroundDownloadInterceptor.c(aVar, Integer.valueOf(R$string.base_plugin_install_fail));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.b
    public final void b() {
        StringBuilder sb = new StringBuilder("[onInstallFail] isCanceled:");
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.f14791a;
        sb.append(modelBackgroundDownloadInterceptor.e);
        sb.append(", isDownloadFailed:");
        al2.b(sb, modelBackgroundDownloadInterceptor.f, "ModelBackgroundDownloadInterceptor", 3);
        if (!modelBackgroundDownloadInterceptor.e && !modelBackgroundDownloadInterceptor.f) {
            modelBackgroundDownloadInterceptor.c(this.b, Integer.valueOf(R$string.base_plugin_install_fail));
        }
    }
}
