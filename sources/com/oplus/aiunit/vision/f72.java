package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlockSlidingWindow.kt */
/* loaded from: classes10.dex */
public final class f72 extends Lambda implements Function0<String> {
    final /* synthetic */ int $blockIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f72(int i) {
        super(0);
        this.$blockIndex = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("updateBlockData. blockIndex:"), this.$blockIndex, " indexInCache is invalid, return");
    }
}
