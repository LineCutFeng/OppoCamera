package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class w6h implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float abs = Math.abs(f - 1.0f);
        return ((float) 1) - (((abs * abs) * abs) * abs);
    }
}
