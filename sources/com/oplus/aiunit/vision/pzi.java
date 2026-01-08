package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictButtonConfigUtils.kt */
/* loaded from: classes8.dex */
public final class pzi extends Lambda implements Function0<String> {
    final /* synthetic */ int $targetHeightPx;
    final /* synthetic */ int $targetWidthPx;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pzi(int i, int i2) {
        super(0);
        this.$targetWidthPx = i;
        this.$targetHeightPx = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "target bitmap info targetWidthPx" + this.$targetWidthPx + ", targetHeightPx" + this.$targetHeightPx;
    }
}
