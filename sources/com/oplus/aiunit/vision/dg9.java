package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Expr.kt */
/* loaded from: classes5.dex */
public final class dg9 extends cl7 {

    /* renamed from: a  reason: collision with root package name */
    public final cl7 f3259a;

    public dg9(cl7 cl7) {
        Intrinsics.checkNotNullParameter(cl7, "expression");
        this.f3259a = cl7;
    }

    @Override // com.oplus.aiunit.vision.cl7
    public final <R> R a(dl7<? extends R> dl7) {
        Intrinsics.checkNotNullParameter(dl7, "visitor");
        return (R) dl7.b(this);
    }
}
