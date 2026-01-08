package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.heytap.addon.view.animation.OplusBezierInterpolator;

/* compiled from: BezierInterpolatorWrapper.kt */
/* loaded from: classes6.dex */
public final class q22 implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final OplusBezierInterpolator f8783a;

    public q22(double d) {
        this.f8783a = new OplusBezierInterpolator(0.25d, 0.1d, d, 1.0d, true);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        OplusBezierInterpolator oplusBezierInterpolator = this.f8783a;
        if (oplusBezierInterpolator != null) {
            return oplusBezierInterpolator.getInterpolation(f);
        }
        return 0.0f;
    }
}
