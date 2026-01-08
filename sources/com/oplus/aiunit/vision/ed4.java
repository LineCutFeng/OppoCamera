package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutAnimationViewModel.kt */
/* loaded from: classes8.dex */
public final class ed4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ float $progress;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ed4(int i, float f) {
        super(0);
        this.$layoutSlot = i;
        this.$progress = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyPopoutAnimation] layoutSlot=" + this.$layoutSlot + ", progress=" + this.$progress;
    }
}
