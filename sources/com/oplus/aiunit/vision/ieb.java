package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CachePool.kt */
/* loaded from: classes12.dex */
public final class ieb extends Lambda implements Function1<nja, Integer> {
    public static final ieb INSTANCE = new ieb();

    public ieb() {
        super(1);
    }

    public final Integer invoke(nja nja) {
        Intrinsics.checkNotNullParameter(nja, "it");
        return 1;
    }
}
