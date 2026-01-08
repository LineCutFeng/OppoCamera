package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class xx extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xx(long j) {
        super(0);
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "AiCompositionTimeline. Start observer AiCompositionResult  startTime=" + this.$startTime;
    }
}
