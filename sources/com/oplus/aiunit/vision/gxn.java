package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class gxn extends Lambda implements Function0<String> {
    final /* synthetic */ int $compositionTextSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gxn(int i) {
        super(0);
        this.$compositionTextSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[onProgressChanged] progress: "), this.$compositionTextSize, ", max: 2");
    }
}
