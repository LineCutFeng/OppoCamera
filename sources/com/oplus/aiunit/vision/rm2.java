package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.RectF;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.aiunit.vision.kil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class rm2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9532a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rm2(Object obj, int i) {
        this.f9532a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9532a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIVerticalSeekBar.d((COUIVerticalSeekBar) obj, valueAnimator);
                return;
            default:
                kil kil = (kil) obj;
                Intrinsics.checkNotNullParameter(kil, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "v");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                kil.b bVar = kil.d;
                bVar.k = intValue;
                RectF rectF = bVar.l;
                PointF pointF = bVar.d;
                rectF.offsetTo(pointF.x - ((float) kil.c.b), pointF.y);
                kil.b bVar2 = kil.d;
                RectF rectF2 = bVar2.m;
                PointF pointF2 = bVar2.c;
                rectF2.offsetTo(pointF2.x, pointF2.y);
                kil.b.invalidate();
                return;
        }
    }
}
