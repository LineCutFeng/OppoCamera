package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class tth implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return 1.0f - ((float) Math.pow((double) (1.0f - f), (double) 2.5f));
    }
}
