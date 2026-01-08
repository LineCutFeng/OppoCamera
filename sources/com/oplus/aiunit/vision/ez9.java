package com.oplus.aiunit.vision;

import android.animation.TimeInterpolator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ez9 implements TimeInterpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f < 0.06896552f) {
            return f / 0.06896552f;
        }
        if (f < 0.37931034f) {
            return 1.0f;
        }
        if (f < 0.7241379f) {
            return (0.7241379f - f) / 0.3448276f;
        }
        return 0.0f;
    }
}
