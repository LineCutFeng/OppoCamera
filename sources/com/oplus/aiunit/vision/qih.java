package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class qih extends Lambda implements Function0<String> {
    final /* synthetic */ int $videoHeight;
    final /* synthetic */ int $videoWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qih(int i, int i2) {
        super(0);
        this.$videoWidth = i;
        this.$videoHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemStateForLivephoto] disable for oliveResolutionLimit, videoWidth=" + this.$videoWidth + ", videoHeight=" + this.$videoHeight;
    }
}
