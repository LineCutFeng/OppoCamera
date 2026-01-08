package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IAllocator.kt */
/* loaded from: classes9.dex */
public final class xm1 extends Lambda implements Function0<String> {
    final /* synthetic */ long $timeOutMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xm1(long j) {
        super(0);
        this.$timeOutMs = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("allocateWait, lock "), this.$timeOutMs, " ms by decoder is used up");
    }
}
