package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
/* loaded from: classes9.dex */
public final class q4m extends Lambda implements Function0<String> {
    final /* synthetic */ int $newOffsetLimitSize;
    final /* synthetic */ int $oldOffsetLimitSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q4m(int i, int i2) {
        super(0);
        this.$oldOffsetLimitSize = i;
        this.$newOffsetLimitSize = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[changeWindowControlSlotSize] " + this.$oldOffsetLimitSize + " to  " + this.$newOffsetLimitSize;
    }
}
