package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelligentEditingRecommendationUtils.kt */
/* loaded from: classes10.dex */
public final class z5b extends Lambda implements Function0<String> {
    final /* synthetic */ yde $splitRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z5b(yde yde) {
        super(0);
        this.$splitRecord = yde;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isBestTakeEnhancedFromRecordList] isEnhanced:" + ((l4) this.$splitRecord).k;
    }
}
