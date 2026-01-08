package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SynergyTouchHelper.kt */
/* loaded from: classes9.dex */
public final class kol extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSynergyEnable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kol(boolean z) {
        super(0);
        this.$isSynergyEnable = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isTouchEventFromSynergyDevice. isSynergyEnable = " + this.$isSynergyEnable;
    }
}
