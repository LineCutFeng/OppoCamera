package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import com.oplus.aiunit.vision.kil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gil implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kil f4597a;
    public final /* synthetic */ nxl b;

    public /* synthetic */ gil(kil kil, nxl nxl) {
        this.f4597a = kil;
        this.b = nxl;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kil kil = this.f4597a;
        Intrinsics.checkNotNullParameter(kil, "this$0");
        nxl nxl = this.b;
        Intrinsics.checkNotNullParameter(nxl, "$rect");
        Intrinsics.checkNotNullParameter(valueAnimator, "v");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        kil.d.f6339a.set(nxl.e);
        kil.b bVar = kil.d;
        PointF pointF = bVar.b;
        PointF pointF2 = nxl.e;
        float f = pointF2.x;
        PointF pointF3 = nxl.f;
        float a2 = kw5.a(pointF3.x, f, floatValue, f);
        float f2 = pointF2.y;
        pointF.set(a2, ((pointF3.y - f2) * floatValue) + f2);
        PointF pointF4 = bVar.c;
        PointF pointF5 = nxl.h;
        float f3 = pointF5.x;
        PointF pointF6 = nxl.g;
        float a3 = kw5.a(pointF6.x, f3, floatValue, f3);
        float f4 = pointF5.y;
        pointF4.set(a3, ((pointF6.y - f4) * floatValue) + f4);
        bVar.d.set(pointF5);
        PointF pointF7 = bVar.f;
        PointF pointF8 = bVar.b;
        float f5 = (float) 2;
        pointF7.set((pointF8.x + pointF4.x) / f5, (pointF8.y + pointF4.y) / f5);
        bVar.j = (int) ((1.0f - floatValue) * ((float) kil.c.h));
        kil.b.invalidate();
    }
}
