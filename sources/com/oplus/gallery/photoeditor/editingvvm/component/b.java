package com.oplus.gallery.photoeditor.editingvvm.component;

import android.os.Bundle;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.cmd;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.q1d;
import com.oplus.aiunit.vision.r1d;
import com.oplus.aiunit.vision.s1d;
import com.oplus.aiunit.vision.t1d;
import com.oplus.aiunit.vision.u1d;
import com.oplus.aiunit.vision.v1d;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class b implements a.AbstractC0922a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ModelBackgroundDownloadInterceptor f14790a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public b(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor, zfi zfi) {
        this.f14790a = modelBackgroundDownloadInterceptor;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void a(int i) {
        int round;
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.f14790a;
        if (!modelBackgroundDownloadInterceptor.e && modelBackgroundDownloadInterceptor.i != (round = Math.round(((((float) i) * 1.0f) * ((float) 70)) / ((float) 100)))) {
            modelBackgroundDownloadInterceptor.i = round;
            cmd.b(modelBackgroundDownloadInterceptor.f14785a, "download", 125, modelBackgroundDownloadInterceptor.b, new r1d(modelBackgroundDownloadInterceptor, R$string.base_plugin_downloading, round));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void c() {
        StringBuilder sb = new StringBuilder("[onDownloadFail] isCanceled:");
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.f14790a;
        al2.b(sb, modelBackgroundDownloadInterceptor.e, "ModelBackgroundDownloadInterceptor", 3);
        if (!modelBackgroundDownloadInterceptor.e) {
            modelBackgroundDownloadInterceptor.f = true;
            q1d q1d = modelBackgroundDownloadInterceptor.h;
            if (q1d != null) {
                NetworkMonitor.f(q1d);
            }
            modelBackgroundDownloadInterceptor.h = null;
            modelBackgroundDownloadInterceptor.d.e(null);
            modelBackgroundDownloadInterceptor.c(this.b, Integer.valueOf(R$string.base_plugin_download_fail));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void e() {
        StringBuilder sb = new StringBuilder("[onDownloadSuccess] isCanceled:");
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.f14790a;
        al2.b(sb, modelBackgroundDownloadInterceptor.e, "ModelBackgroundDownloadInterceptor", 3);
        if (!modelBackgroundDownloadInterceptor.e) {
            s1d s1d = new s1d(modelBackgroundDownloadInterceptor);
            t1d t1d = new t1d(modelBackgroundDownloadInterceptor);
            modelBackgroundDownloadInterceptor.d.d(s1d, new u1d(modelBackgroundDownloadInterceptor), new v1d(modelBackgroundDownloadInterceptor, this.b), t1d);
            q1d q1d = modelBackgroundDownloadInterceptor.h;
            if (q1d != null) {
                NetworkMonitor.f(q1d);
            }
            modelBackgroundDownloadInterceptor.h = null;
        }
    }
}
