package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SfImageRenderer.kt */
/* loaded from: classes8.dex */
public final class k4k extends Lambda implements Function0<String> {
    final /* synthetic */ int $delayFrameCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k4k(int i) {
        super(0);
        this.$delayFrameCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "postDelayFrameCallback:need delay " + this.$delayFrameCount;
    }
}
