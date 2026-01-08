package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public final class swd implements hca<Bundle, Unit> {
    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        boolean z = false;
        if (bq4.e("local_hdr_switch_read", false, 6) && bq4.e("feature_is_support_olive_sdr_to_hdr", false, 6)) {
            z = true;
        }
        Object obj = zfi.c;
        if (!z) {
            zfi.a(obj);
        } else {
            zfi.proceed(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
