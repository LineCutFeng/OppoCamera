package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheManager.kt */
/* loaded from: classes10.dex */
public final class pu2 extends Lambda implements Function1<xl7<h16, ?>, h16> {
    public static final pu2 INSTANCE = new pu2();

    public pu2() {
        super(1);
    }

    public final h16 invoke(xl7<h16, ?> xl7) {
        Intrinsics.checkNotNullParameter(xl7, "it");
        return (h16) xl7.e();
    }
}
