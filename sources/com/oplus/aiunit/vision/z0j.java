package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class z0j extends Lambda implements Function0<String> {
    final /* synthetic */ v1j $popup;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z0j(v1j v1j) {
        super(0);
        this.$popup = v1j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantGuidPopData, guidePopId:" + this.$popup.f11068a;
    }
}
