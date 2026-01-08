package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiUpdateJob.kt */
/* loaded from: classes8.dex */
public final class vgh extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ rgh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vgh(rgh rgh, long j) {
        super(0);
        this.this$0 = rgh;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("unsolved=");
        sb.append(this.this$0.l);
        sb.append(",duration: ");
        return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
    }
}
