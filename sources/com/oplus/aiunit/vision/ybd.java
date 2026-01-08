package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;

/* compiled from: MultiModalRequest.kt */
/* loaded from: classes7.dex */
public final class ybd extends dv1 {
    @JvmField
    public final int e = 3;
    @JvmField
    public bbi f;

    @Override // com.oplus.aiunit.vision.dv1
    public final String toString() {
        String str = this.f3427a;
        String h = st0.h(this.b);
        String str2 = this.c;
        String str3 = this.d;
        StringBuilder a2 = xdo.a("MultiModalRequest{rawQuery='", str, "', entityType=", h, ", requestQuery='");
        ydo.a(a2, str2, "', completedQuery='", str3, "', compositePositionType='");
        return cic.a(a2, this.e, "'}");
    }
}
