package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fil implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kil f4156a;
    public final /* synthetic */ nxl b;

    public /* synthetic */ fil(kil kil, nxl nxl) {
        this.f4156a = kil;
        this.b = nxl;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kil kil = this.f4156a;
        Intrinsics.checkNotNullParameter(kil, "this$0");
        nxl nxl = this.b;
        Intrinsics.checkNotNullParameter(nxl, "$rect");
        Intrinsics.checkNotNullParameter(valueAnimator, "v");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        PointF pointF = kil.d.f;
        PointF pointF2 = nxl.e;
        float f = pointF2.x;
        PointF pointF3 = nxl.h;
        float f2 = (float) 2;
        pointF.set((f + pointF3.x) / f2, (pointF2.y + pointF3.y) / f2);
        kil.d.h = intValue;
        kil.b.invalidate();
    }
}
