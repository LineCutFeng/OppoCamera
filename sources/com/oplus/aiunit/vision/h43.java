package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class h43 extends Lambda implements Function0<String> {
    final /* synthetic */ int $singleSleepTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h43(int i) {
        super(0);
        this.$singleSleepTime = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "sleepInScan, single sleep time:" + this.$singleSleepTime;
    }
}
