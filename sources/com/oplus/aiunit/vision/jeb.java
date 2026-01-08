package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CachePool.kt */
/* loaded from: classes9.dex */
public final class jeb extends Lambda implements Function1<oja, Integer> {
    public static final jeb INSTANCE = new jeb();

    public jeb() {
        super(1);
    }

    public final Integer invoke(oja oja) {
        Intrinsics.checkNotNullParameter(oja, "it");
        return 1;
    }
}
