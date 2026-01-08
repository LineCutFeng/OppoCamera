package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class p2 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $keyInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p2(y15 y15) {
        super(0);
        this.$keyInfo = y15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "offerOptimizeQueue, current keyInfo, already in job queue, keyInfo.id:" + this.$keyInfo.f12357a;
    }
}
