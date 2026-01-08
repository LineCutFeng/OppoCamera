package com.oplus.aiunit.vision;

import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Expr.kt */
/* loaded from: classes5.dex */
public final class iob extends cl7 {

    /* renamed from: a  reason: collision with root package name */
    public final BigDecimal f5574a;

    public iob(BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(bigDecimal, "value");
        this.f5574a = bigDecimal;
    }

    @Override // com.oplus.aiunit.vision.cl7
    public final <R> R a(dl7<? extends R> dl7) {
        Intrinsics.checkNotNullParameter(dl7, "visitor");
        return (R) dl7.d(this);
    }
}
