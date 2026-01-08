package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.mse;
import com.oplus.aiunit.vision.tp4;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecoverPreviewInterceptor.kt */
/* loaded from: classes10.dex */
public final class a extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final RecoverPreviewManager f14928a;

    public a(RecoverPreviewManager recoverPreviewManager) {
        Intrinsics.checkNotNullParameter(recoverPreviewManager, "recoverPreviewManager");
        this.f14928a = recoverPreviewManager;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(bundle, "param");
        mse mse = this.f14928a.j;
        if (mse == null || !mse.d) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (mse == null || !mse.b) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.getParam().putInt("result", RecoverPreviewManager.ProcessType.ProcessIpu.getType());
        aVar.proceed(aVar.getParam());
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void d(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.getParam().putInt("result", RecoverPreviewManager.ProcessType.ProcessParametric.getType());
        aVar.proceed(aVar.getParam());
    }
}
