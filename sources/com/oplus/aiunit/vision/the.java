package com.oplus.aiunit.vision;

import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkResponseCallback.kt */
/* loaded from: classes9.dex */
public final class the<T> implements bx2<uhe<T>> {
    @Override // com.oplus.aiunit.vision.bx2
    public final void a(pyi<uhe<T>> pyi, x41<uhe<T>> x41) {
        Intrinsics.checkNotNullParameter(x41, "appResultCallback");
        if (pyi == null) {
            kg8.o("OplusResponseDataConvert", "convert, failed! responseBean is null", null);
            x41.onFailed(ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, null);
        } else if (pyi.a() == 0) {
            uhe<T> c = pyi.c();
            if (c == null) {
                kg8.o("OplusResponseDataConvert", "convert, failed! oplusResponseData is null", null);
                x41.onFailed(ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, null);
            } else if (c.a() == 200) {
                x41.onSuccess(c);
            } else {
                kg8.o("OplusResponseDataConvert", "convert, failed! oplusResponseData code=" + c.a(), null);
                x41.onFailed(c.a(), c.c());
            }
        } else {
            kg8.o("OplusResponseDataConvert", "convert, failed! oplusResponseData code=" + pyi.a(), null);
            x41.onFailed(pyi.a(), pyi.b());
        }
    }
}
