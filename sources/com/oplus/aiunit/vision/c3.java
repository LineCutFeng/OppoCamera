package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class c3 extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c3(long j) {
        super(0);
        this.$it = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[BestTakeTimeCosting] getFaceInfoList, scanImage cost time:" + this.$it;
    }
}
