package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationTransformPrebuild.kt */
/* loaded from: classes8.dex */
public final class esh extends Lambda implements Function0<String> {
    final /* synthetic */ tii $visibleRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public esh(tii tii) {
        super(0);
        this.$visibleRect = tii;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        tii tii = this.$visibleRect;
        return "[calculateVisibleArea]: visibleArea=" + tii;
    }
}
