package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorManagementAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class kk4 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isScreenSupportWCG;
    final /* synthetic */ boolean $isSupportColorManagement;
    final /* synthetic */ boolean $shouldUpdateWindowWCG;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kk4(boolean z, boolean z2, boolean z3) {
        super(0);
        this.$isSupportColorManagement = z;
        this.$isScreenSupportWCG = z2;
        this.$shouldUpdateWindowWCG = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[adjustColorManagerV2] isSupportColorManagement=" + this.$isSupportColorManagement + ", isScreenSupportWCG=" + this.$isScreenSupportWCG + ", shouldUpdateWindowWCG=" + this.$shouldUpdateWindowWCG;
    }
}
