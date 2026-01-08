package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicSection.kt */
/* loaded from: classes10.dex */
public final class f5d extends Lambda implements Function0<String> {
    final /* synthetic */ float $drawingSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f5d(float f) {
        super(0);
        this.$drawingSize = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tue.b(new StringBuilder("[calcStrokeWidth] invalid drawingBound size("), this.$drawingSize, ')');
    }
}
