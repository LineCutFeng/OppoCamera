package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProXDRProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class v4i extends Lambda implements Function0<String> {
    final /* synthetic */ long $costTime;
    final /* synthetic */ p4i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v4i(p4i p4i, long j) {
        super(0);
        this.this$0 = p4i;
        this.$costTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[readCoverImage] finish. isSuccess = ");
        sb.append(this.this$0.c);
        sb.append(", costTime = ");
        return tmc.a(sb, this.$costTime, "ms");
    }
}
