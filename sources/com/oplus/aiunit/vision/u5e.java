package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class u5e extends Lambda implements Function0<String> {
    final /* synthetic */ long $rightHandleTime;
    final /* synthetic */ float $selectPosPercent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u5e(long j, float f) {
        super(0);
        this.$rightHandleTime = j;
        this.$selectPosPercent = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyUpdateRightHandleTimeMsWithPercent] rightTime=" + this.$rightHandleTime + " selectPosPercent=" + this.$selectPosPercent;
    }
}
