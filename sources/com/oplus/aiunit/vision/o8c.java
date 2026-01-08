package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class o8c extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isBottomImmersive;
    final /* synthetic */ boolean $isTopImmersive;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o8c(boolean z, boolean z2) {
        super(0);
        this.$isBottomImmersive = z;
        this.$isTopImmersive = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshViewBlur " + this.$isBottomImmersive + ", " + this.$isTopImmersive;
    }
}
