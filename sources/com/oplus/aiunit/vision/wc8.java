package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FuncLayoutManager.kt */
/* loaded from: classes9.dex */
public final class wc8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $parentHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wc8(int i) {
        super(0);
        this.$parentHeight = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("preMeasureChild parentHeight:"), this.$parentHeight, " error");
    }
}
