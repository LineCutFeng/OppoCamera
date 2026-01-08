package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class u8c extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isBottomImmersive;
    final /* synthetic */ boolean $needAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u8c(boolean z, boolean z2) {
        super(0);
        this.$isBottomImmersive = z;
        this.$needAnimation = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startBottomImmersiveTint isBottomImmersive " + this.$isBottomImmersive + ", needAnimation " + this.$needAnimation;
    }
}
