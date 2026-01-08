package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class t5e extends Lambda implements Function0<String> {
    final /* synthetic */ long $leftHandleTime;
    final /* synthetic */ float $selectPosPercent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t5e(long j, float f) {
        super(0);
        this.$leftHandleTime = j;
        this.$selectPosPercent = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyUpdateLeftHandleTimeMsWithPercent] leftTime=" + this.$leftHandleTime + ", selectPosPercent=" + this.$selectPosPercent;
    }
}
