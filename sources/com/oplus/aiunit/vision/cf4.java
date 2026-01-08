package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class cf4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $layoutSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cf4(int i) {
        super(0);
        this.$layoutSlot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyPopoutInternal] enable popout for layoutSlot:" + this.$layoutSlot;
    }
}
