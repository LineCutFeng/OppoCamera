package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.LongRange;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class v4h extends Lambda implements Function0<String> {
    final /* synthetic */ LongRange $timeRange;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v4h(LongRange longRange) {
        super(0);
        this.$timeRange = longRange;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "splitSubTimeRangeList. timeRange(" + this.$timeRange + ") is invalid.";
    }
}
