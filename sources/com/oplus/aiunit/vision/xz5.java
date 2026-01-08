package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class xz5 extends Lambda implements Function0<Long> {
    public static final xz5 INSTANCE = new xz5();

    public xz5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(vz5.i.incrementAndGet());
    }
}
