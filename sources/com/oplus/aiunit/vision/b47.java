package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateUpdateDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class b47 implements b3a<ai5> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d47 f2214a;

    public b47(d47 d47) {
        this.f2214a = d47;
    }

    @Override // com.oplus.aiunit.vision.b3a
    public final void a(y2a y2a) {
        ai5 ai5 = (ai5) y2a;
        Intrinsics.checkNotNullParameter(ai5, "alert");
        d47 d47 = this.f2214a;
        d47.f.d();
        z2a z2a = d47.b;
        if (z2a != null) {
            z2a.a(ai5.d);
        }
    }
}
