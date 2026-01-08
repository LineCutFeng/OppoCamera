package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class cy extends Lambda implements Function0<String> {
    final /* synthetic */ long $createSessionStartTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cy(long j) {
        super(0);
        this.$createSessionStartTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("AiCompositionTimeline. AiCompositionSession create complete. costTime=");
        long j = this.$createSessionStartTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
