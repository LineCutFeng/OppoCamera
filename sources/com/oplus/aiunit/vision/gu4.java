package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConvertPrivacyDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class gu4 implements b3a<qld> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hu4 f4754a;

    public gu4(hu4 hu4) {
        this.f4754a = hu4;
    }

    @Override // com.oplus.aiunit.vision.b3a
    public final void a(y2a y2a) {
        qld qld = (qld) y2a;
        Intrinsics.checkNotNullParameter(qld, "alert");
        qld.dismiss();
        z2a z2a = this.f4754a.b;
        if (z2a != null) {
            z2a.a(qld.b);
        }
    }
}
