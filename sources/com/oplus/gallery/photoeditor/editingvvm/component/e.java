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
public final class e implements a.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f14793a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public e(f fVar, zfi zfi) {
        this.f14793a = fVar;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.b
    public final void a() {
        StringBuilder sb = new StringBuilder("[onInstallSuccess] isCanceled:");
        f fVar = this.f14793a;
        al2.b(sb, fVar.g, "ModelDownloadAndInstallInterceptor", 3);
        if (!fVar.g) {
            boolean booleanValue = fVar.d.a(false).getFirst().booleanValue();
            hca.a<Bundle, Unit> aVar = this.b;
            if (booleanValue) {
                fVar.i = true;
                if (fVar.e.e >= 10) {
                    f.b(fVar, aVar);
                    return;
                }
                return;
            }
            fVar.c(aVar, Integer.valueOf(R$string.base_plugin_install_fail));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.b
    public final void b() {
        StringBuilder sb = new StringBuilder("[onInstallFail] isCanceled:");
        f fVar = this.f14793a;
        sb.append(fVar.g);
        sb.append(", isDownloadFailed:");
        al2.b(sb, fVar.h, "ModelDownloadAndInstallInterceptor", 3);
        if (!fVar.g && !fVar.h) {
            fVar.c(this.b, Integer.valueOf(R$string.base_plugin_install_fail));
        }
    }
}
