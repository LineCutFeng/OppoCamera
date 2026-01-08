package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: YearMonthPresentation.kt */
/* loaded from: classes10.dex */
public final class c9o extends drl {
    public c9o(glb glb, d9o d9o, CoroutineScope coroutineScope) {
        super(glb, d9o, coroutineScope);
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final int d(int i, glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        int i2 = glb.f;
        int i3 = glb.b;
        return RangesKt.coerceAtLeast(MathKt.roundToInt((((float) (i - ((i3 - 1) * i2))) * 1.0f) / ((float) i3)), 1);
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final float x() {
        return 0.5f;
    }
}
