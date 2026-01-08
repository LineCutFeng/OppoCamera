package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class n8c extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isBottomImmersive;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n8c(boolean z) {
        super(0);
        this.$isBottomImmersive = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onBottomImmersiveStateChanged " + this.$isBottomImmersive;
    }
}
