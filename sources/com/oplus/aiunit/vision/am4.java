package com.oplus.aiunit.vision;

import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkResponseCallback.kt */
/* loaded from: classes9.dex */
public final class am4<Return> implements bx2<Return> {
    @Override // com.oplus.aiunit.vision.bx2
    public final void a(pyi<Return> pyi, x41<Return> x41) {
        Unit unit;
        Intrinsics.checkNotNullParameter(x41, "appResultCallback");
        if (pyi != null) {
            if (pyi.a() == 0) {
                x41.onSuccess(pyi.c());
            } else {
                x41.onFailed(pyi.a(), pyi.b());
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            x41.onFailed(ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, null);
        }
    }
}
