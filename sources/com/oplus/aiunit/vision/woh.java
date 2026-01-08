package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class woh extends Lambda implements Function0<String> {
    final /* synthetic */ int $currentFocusSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public woh(int i) {
        super(0);
        this.$currentFocusSlot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkFocusSlotIfNeeded] ready, go! currentFocusSlot=" + this.$currentFocusSlot;
    }
}
