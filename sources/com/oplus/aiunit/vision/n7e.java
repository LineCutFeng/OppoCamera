package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public final class n7e extends Lambda implements Function0<String> {
    final /* synthetic */ long $endTimeUs;
    final /* synthetic */ long $startTimeUs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n7e(long j, long j2) {
        super(0);
        this.$startTimeUs = j;
        this.$endTimeUs = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateVideoTrimRange] create new olive, startTimeUs=" + this.$startTimeUs + ", endTimeUs=" + this.$endTimeUs;
    }
}
