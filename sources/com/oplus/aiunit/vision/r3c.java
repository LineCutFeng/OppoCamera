package com.oplus.aiunit.vision;

import kotlin.ranges.RangesKt;

/* compiled from: MainSelectionSpringAnimHelper.kt */
/* loaded from: classes8.dex */
public final class r3c extends ghh {
    @Override // com.oplus.aiunit.vision.ghh, android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return RangesKt.coerceAtMost(super.getInterpolation(f) + 0.1f, 1.0f);
    }
}
