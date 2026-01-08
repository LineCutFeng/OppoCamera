package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LiftAndShiftImpl.kt */
/* loaded from: classes9.dex */
public final class ymb extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDevicesSupportAi;
    final /* synthetic */ boolean $isSupportMatting;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ymb(boolean z, boolean z2) {
        super(0);
        this.$isDevicesSupportAi = z;
        this.$isSupportMatting = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[supportLnS] isDevicesSupportAi = " + this.$isDevicesSupportAi + ", isSupportMatting = " + this.$isSupportMatting;
    }
}
