package com.oplus.aiunit.vision;

import java.util.function.IntUnaryOperator;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class uyl implements IntUnaryOperator {
    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        return RangesKt.coerceAtLeast(i - 1, 0);
    }
}
