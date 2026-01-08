package com.oplus.aiunit.vision;

import android.view.animation.BaseInterpolator;
import android.view.animation.PathInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvInterpolator.kt */
/* loaded from: classes9.dex */
public final class v8b extends BaseInterpolator {

    /* renamed from: a  reason: collision with root package name */
    public final BaseInterpolator f11136a;

    public v8b(PathInterpolator pathInterpolator) {
        Intrinsics.checkNotNullParameter(pathInterpolator, "interpolator");
        this.f11136a = pathInterpolator;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return 1.0f - this.f11136a.getInterpolation(1.0f - f);
    }
}
