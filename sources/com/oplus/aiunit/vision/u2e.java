package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class u2e extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $needUpdateOriginal;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u2e(boolean z) {
        super(0);
        this.$needUpdateOriginal = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateRecommendCoverTipsPosition] needUpdateOriginal: " + this.$needUpdateOriginal;
    }
}
