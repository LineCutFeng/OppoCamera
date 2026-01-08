package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Expr.kt */
/* loaded from: classes5.dex */
public final class r0c extends cl7 {

    /* renamed from: a  reason: collision with root package name */
    public final cl7 f9225a;
    public final pim b;
    public final cl7 c;

    public r0c(cl7 cl7, pim pim, cl7 cl72) {
        Intrinsics.checkNotNullParameter(cl7, "left");
        Intrinsics.checkNotNullParameter(pim, "operator");
        Intrinsics.checkNotNullParameter(cl72, "right");
        this.f9225a = cl7;
        this.b = pim;
        this.c = cl72;
    }

    @Override // com.oplus.aiunit.vision.cl7
    public final <R> R a(dl7<? extends R> dl7) {
        Intrinsics.checkNotNullParameter(dl7, "visitor");
        return (R) dl7.f(this);
    }
}
