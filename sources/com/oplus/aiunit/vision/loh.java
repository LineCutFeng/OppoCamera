package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final class loh extends Lambda implements Function0<String> {
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public loh(int i) {
        super(0);
        this.$slot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateSlotSelection] ignore, focusHint not ready, slot=" + this.$slot;
    }
}
