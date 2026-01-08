package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResizableSlidingWindow.kt */
/* loaded from: classes10.dex */
public final class awi extends Lambda implements Function0<String> {
    final /* synthetic */ int $newOffsetLimit;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public awi(int i) {
        super(0);
        this.$newOffsetLimit = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[changeOffsetLimit] newOffsetLimit=" + this.$newOffsetLimit;
    }
}
