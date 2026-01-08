package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AndesEntityUtil.kt */
/* loaded from: classes7.dex */
public final class pt0 extends Lambda implements Function1<xt0, Comparable<?>> {
    public static final pt0 INSTANCE = new pt0();

    public pt0() {
        super(1);
    }

    public final Comparable<?> invoke(xt0 xt0) {
        Intrinsics.checkNotNullParameter(xt0, "it");
        return Float.valueOf(-xt0.h);
    }
}
