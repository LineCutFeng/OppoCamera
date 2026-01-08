package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public final class dxd implements hca<Bundle, Unit> {
    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        boolean z;
        Intrinsics.checkNotNullParameter(zfi, "chain");
        Integer num = jxd.f6083a;
        if (!jxd.d || !jxd.e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kim.e(R$string.photoeditorpage_olive_cover_hdr_algorithm_downloading_toast);
            zfi.b(zfi.c);
        } else if (jxd.d().o()) {
            zfi.a(zfi.c);
        } else {
            zfi.proceed(zfi.c);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
