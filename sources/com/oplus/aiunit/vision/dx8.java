package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeoUpdateJob.kt */
/* loaded from: classes8.dex */
public final class dx8 extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dx8(long j) {
        super(0);
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lh0.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[GeoUpdateJob] Geo query job finish, duration: "), " ms");
    }
}
