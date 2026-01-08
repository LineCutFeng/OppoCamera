package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class z28 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12816a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z28(Object obj, int i) {
        this.f12816a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f12816a;
        Object obj = this.b;
        switch (i) {
            case 0:
                b38 b38 = (b38) obj;
                Intrinsics.checkNotNullParameter(b38, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                b38.c = ((Float) animatedValue).floatValue();
                b38.b = valueAnimator.getAnimatedFraction();
                b38.f2201a.invoke(Float.valueOf(b38.c));
                return;
            default:
                RotateClipFrameView rotateClipFrameView = (RotateClipFrameView) obj;
                int i2 = RotateClipFrameView.e0;
                Intrinsics.checkNotNullParameter(rotateClipFrameView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Paint paint = rotateClipFrameView.k;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                paint.setAlpha(((Integer) animatedValue2).intValue());
                rotateClipFrameView.postInvalidateOnAnimation();
                return;
        }
    }
}
