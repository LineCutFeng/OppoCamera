package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import com.oplus.gallery.photoeditor.editingvvm.operating.ResultCode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecoverPreviewInterceptor.kt */
/* loaded from: classes10.dex */
public final class na3 extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final RecoverPreviewManager f7506a;

    public na3(RecoverPreviewManager recoverPreviewManager) {
        Intrinsics.checkNotNullParameter(recoverPreviewManager, "recoverPreviewManager");
        this.f7506a = recoverPreviewManager;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        ResultCode resultCode;
        Intrinsics.checkNotNullParameter(bundle, "param");
        oa3 oa3 = this.f7506a.k;
        if (oa3 != null) {
            resultCode = oa3.f7956a;
        } else {
            resultCode = null;
        }
        if (resultCode == ResultCode.SUCCESS) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.b(BundleKt.bundleOf(new Pair("failReason", "check recover data source fail.")));
    }
}
