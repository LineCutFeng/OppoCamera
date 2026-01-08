package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Expr.kt */
/* loaded from: classes5.dex */
public final class san extends cl7 {

    /* renamed from: a  reason: collision with root package name */
    public final pim f9829a;

    public san(pim pim) {
        Intrinsics.checkNotNullParameter(pim, "name");
        this.f9829a = pim;
    }

    @Override // com.oplus.aiunit.vision.cl7
    public final <R> R a(dl7<? extends R> dl7) {
        Intrinsics.checkNotNullParameter(dl7, "visitor");
        return (R) dl7.c(this);
    }
}
