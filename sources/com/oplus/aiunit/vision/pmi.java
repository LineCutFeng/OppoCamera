package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecyclerViewFastScroller.kt */
/* loaded from: classes8.dex */
public final class pmi extends Lambda implements Function0<String> {
    final /* synthetic */ float $dLength;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pmi(float f) {
        super(0);
        this.$dLength = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return j61.a(new StringBuilder("computePositionForOffsetAndScroll: dLength="), this.$dLength, " or NaN");
    }
}
