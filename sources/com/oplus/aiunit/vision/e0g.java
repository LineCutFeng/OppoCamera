package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class e0g extends Lambda implements Function0<String> {
    final /* synthetic */ long $longPressTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0g(long j) {
        super(0);
        this.$longPressTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trackOnHandUp] long press time is less than lns long press limit, longPressTime=" + this.$longPressTime;
    }
}
