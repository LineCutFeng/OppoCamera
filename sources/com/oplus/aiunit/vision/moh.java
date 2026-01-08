package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final class moh extends Lambda implements Function0<String> {
    final /* synthetic */ int $slot;
    final /* synthetic */ int $viewDataCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public moh(int i, int i2) {
        super(0);
        this.$viewDataCount = i;
        this.$slot = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateSlotSelection] ignore, invalid data range, total=" + this.$viewDataCount + ", slot=" + this.$slot;
    }
}
