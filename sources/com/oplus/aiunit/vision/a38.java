package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class a38 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1769a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a38(Object obj, int i) {
        this.f1769a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f1769a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                Intrinsics.checkNotNullParameter(valueAnimator, "p0");
                function1.invoke(valueAnimator);
                return;
            default:
                RotateClipFrameView rotateClipFrameView = (RotateClipFrameView) obj;
                int i2 = RotateClipFrameView.e0;
                Intrinsics.checkNotNullParameter(rotateClipFrameView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                rotateClipFrameView.g.setAlpha((int) (((float) intValue) * 0.5f));
                rotateClipFrameView.h.setAlpha(intValue);
                rotateClipFrameView.postInvalidateOnAnimation();
                return;
        }
    }
}
