package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AndesEntityUtil.kt */
/* loaded from: classes7.dex */
public final class qt0 extends Lambda implements Function1<xt0, Comparable<?>> {
    public static final qt0 INSTANCE = new qt0();

    public qt0() {
        super(1);
    }

    public final Comparable<?> invoke(xt0 xt0) {
        Intrinsics.checkNotNullParameter(xt0, "it");
        return Integer.valueOf(xt0.f12256a);
    }
}
