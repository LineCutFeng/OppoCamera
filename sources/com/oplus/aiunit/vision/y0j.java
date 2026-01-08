package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class y0j extends Lambda implements Function0<String> {
    final /* synthetic */ s1j $greeting;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y0j(s1j s1j) {
        super(0);
        this.$greeting = s1j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantGreetingData, greetingId:" + this.$greeting.f9722a;
    }
}
