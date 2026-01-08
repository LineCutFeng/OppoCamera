package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnhancerProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class ga7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $dumpTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ga7(long j) {
        super(0);
        this.$dumpTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[debugDumpBitmap] dumpTime = "), this.$dumpTime, "ms");
    }
}
