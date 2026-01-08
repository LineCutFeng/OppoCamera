package com.oplus.gallery.photoeditor.editingvvm.component;

import android.os.Bundle;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.b2d;
import com.oplus.aiunit.vision.c2d;
import com.oplus.aiunit.vision.d2d;
import com.oplus.aiunit.vision.e2d;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.z1d;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class d implements a.AbstractC0922a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f14792a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public d(f fVar, zfi zfi) {
        this.f14792a = fVar;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void a(int i) {
        int round;
        f fVar = this.f14792a;
        if (!fVar.g && fVar.k != (round = Math.round(((((float) i) * 1.0f) * ((float) 70)) / ((float) 100)))) {
            fVar.k = round;
            fVar.f.invoke(new NotificationAction.g(null, null, true, round, null, null, null, 115));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void c() {
        StringBuilder sb = new StringBuilder("[onDownloadFail] isCanceled:");
        f fVar = this.f14792a;
        al2.b(sb, fVar.g, "ModelDownloadAndInstallInterceptor", 3);
        if (!fVar.g) {
            fVar.h = true;
            z1d z1d = fVar.j;
            if (z1d != null) {
                NetworkMonitor.f(z1d);
            }
            fVar.j = null;
            fVar.c(this.b, Integer.valueOf(R$string.base_plugin_download_fail));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void e() {
        StringBuilder sb = new StringBuilder("[onDownloadSuccess] isCanceled:");
        f fVar = this.f14792a;
        al2.b(sb, fVar.g, "ModelDownloadAndInstallInterceptor", 3);
        if (!fVar.g) {
            fVar.f.invoke(new NotificationAction.g(null, fVar.f14794a.getString(R$string.base_plugin_installing, fVar.b, ""), true, 70, null, null, null, 113));
            b2d b2d = new b2d(fVar);
            c2d c2d = new c2d(fVar);
            fVar.e.d(b2d, new d2d(fVar), new e2d(fVar, this.b), c2d);
            z1d z1d = fVar.j;
            if (z1d != null) {
                NetworkMonitor.f(z1d);
            }
            fVar.j = null;
        }
    }
}
