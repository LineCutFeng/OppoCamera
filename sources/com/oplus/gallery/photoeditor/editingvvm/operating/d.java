package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.tp4;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecoverPreviewInterceptor.kt */
/* loaded from: classes10.dex */
public final class d extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final RecoverPreviewManager f14931a;

    public d(RecoverPreviewManager recoverPreviewManager) {
        Intrinsics.checkNotNullParameter(recoverPreviewManager, "recoverPreviewManager");
        this.f14931a = recoverPreviewManager;
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01b0  */
    @Override // com.oplus.aiunit.vision.tp4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.os.Bundle r13) {
        /*
        // Method dump skipped, instructions count: 445
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.d.b(android.os.Bundle):boolean");
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        int i = aVar.getParam().getInt("result");
        String str = "not support parametric";
        if (i != RecoverPreviewManager.ProcessType.ProcessParametric.getType() && i == RecoverPreviewManager.ProcessType.ProcessIpu.getType()) {
            str = "not support ipu";
        }
        aVar.b(BundleKt.bundleOf(new Pair("failReason", str)));
    }
}
