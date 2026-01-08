package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class s2e extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $needUpdateCover;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s2e(boolean z) {
        super(0);
        this.$needUpdateCover = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateRecommendCoverTipsPosition] needUpdateCover: " + this.$needUpdateCover;
    }
}
