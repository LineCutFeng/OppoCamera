package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public final class k7e extends Lambda implements Function0<String> {
    final /* synthetic */ long $srcPrimaryPresentationTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k7e(long j) {
        super(0);
        this.$srcPrimaryPresentationTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateOriginalCoverPosition] updating primary presentation time: " + this.$srcPrimaryPresentationTime;
    }
}
