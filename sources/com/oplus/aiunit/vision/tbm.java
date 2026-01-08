package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class tbm extends Lambda implements Function0<String> {
    final /* synthetic */ int $newMarginTop;
    final /* synthetic */ int $top;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tbm(int i, int i2) {
        super(0);
        this.$top = i;
        this.$newMarginTop = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshFastScrollViewMargin, top = " + this.$top + ", newMarginTop = " + this.$newMarginTop;
    }
}
