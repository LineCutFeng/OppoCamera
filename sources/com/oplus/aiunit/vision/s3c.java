package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainSelectionSpringAnimHelper.kt */
/* loaded from: classes8.dex */
public class s3c implements l7l {

    /* renamed from: a  reason: collision with root package name */
    public static final float[] f9748a = {-1.398f, 41.388f, -237.747f, 840.233f, -2010.859f, 3245.998f, -3446.339f, 2294.411f, -865.54f, 140.822f};
    public static final float[] b = {0.298f, 16.093f, -38.414f, -91.937f, 725.368f, -1923.402f, 2826.048f, -2424.209f, 1136.005f, -224.856f};

    public static ValueAnimator f() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(288L);
        ofFloat.setInterpolator(new r3c(b));
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    public static ValueAnimator g() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setDuration(210L);
        ofFloat.setInterpolator(new ghh(f9748a));
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    @Override // com.oplus.aiunit.vision.l7l
    public void c() {
    }

    @Override // com.oplus.aiunit.vision.l7l
    public void d() {
    }

    @Override // com.oplus.aiunit.vision.l7l
    public void b(boolean z) {
    }
}
