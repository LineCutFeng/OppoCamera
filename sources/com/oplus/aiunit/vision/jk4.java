package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorManagementAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class jk4 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isWindowWideColorGamut;
    final /* synthetic */ boolean $shouldUpdateWindowWCG;
    final /* synthetic */ ik4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jk4(boolean z, boolean z2, ik4 ik4) {
        super(0);
        this.$isWindowWideColorGamut = z;
        this.$shouldUpdateWindowWCG = z2;
        this.this$0 = ik4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[adjustColorManagerV1] isWindowWideColorGamut: " + this.$isWindowWideColorGamut + ", shouldUpdateWindowWideColorGamut: " + this.$shouldUpdateWindowWCG + ", isWideColorGamutEnabled: " + this.this$0.n5();
    }
}
