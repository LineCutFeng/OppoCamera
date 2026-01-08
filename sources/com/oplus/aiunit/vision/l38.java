package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatTimeAnimator.kt */
/* loaded from: classes9.dex */
public final class l38 extends i9m {
    public float h;
    public float i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l38(PathInterpolator pathInterpolator) {
        super(pathInterpolator);
        Intrinsics.checkNotNullParameter(pathInterpolator, "interpolator");
    }

    @Override // com.oplus.aiunit.vision.i9m
    public final String toString() {
        return super.toString() + " \n startF = " + this.h + " \n endF = " + this.i;
    }
}
