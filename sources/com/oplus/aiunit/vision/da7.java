package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnhancerInputParamsConverter.kt */
/* loaded from: classes10.dex */
public final class da7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $startMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public da7(long j) {
        super(0);
        this.$startMs = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lh0.a(System.currentTimeMillis(), this.$startMs, new StringBuilder("[extractImageExifInfo] consuming = "), "ms");
    }
}
