package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
/* loaded from: classes9.dex */
public final class r4m extends Lambda implements Function0<String> {
    final /* synthetic */ int $appendingLimitOffsetSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r4m(int i) {
        super(0);
        this.$appendingLimitOffsetSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[changeWindowControlSlotSize] appendingLimitOffsetSize = "), this.$appendingLimitOffsetSize, ". return");
    }
}
