package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class vwa extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasEnhanceOperatingInStack;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vwa(boolean z) {
        super(0);
        this.$hasEnhanceOperatingInStack = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "hasEnhanceOperatingInStack= " + this.$hasEnhanceOperatingInStack;
    }
}
