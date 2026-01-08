package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Expr.kt */
/* loaded from: classes5.dex */
public final class p91 extends cl7 {

    /* renamed from: a  reason: collision with root package name */
    public final pim f8389a;
    public final cl7 b;

    public p91(pim pim, cl7 cl7) {
        Intrinsics.checkNotNullParameter(pim, "name");
        Intrinsics.checkNotNullParameter(cl7, "value");
        this.f8389a = pim;
        this.b = cl7;
    }

    @Override // com.oplus.aiunit.vision.cl7
    public final <R> R a(dl7<? extends R> dl7) {
        Intrinsics.checkNotNullParameter(dl7, "visitor");
        return (R) dl7.a(this);
    }
}
