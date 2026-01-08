package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class qm2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9057a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qm2(Object obj, int i) {
        this.f9057a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9057a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIVerticalSeekBar.b((COUIVerticalSeekBar) obj, valueAnimator);
                return;
            case 1:
                vf6 vf6 = (vf6) obj;
                Intrinsics.checkNotNullParameter(vf6, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                vf6.f = intValue;
                vf6.d(intValue);
                return;
            case 2:
                dx6 dx6 = (dx6) obj;
                PathInterpolator pathInterpolator = dx6.B0;
                Intrinsics.checkNotNullParameter(dx6, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNullExpressionValue(animatedValue2, "getAnimatedValue(...)");
                LinearLayout linearLayout = dx6.d0;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNormalMenuLayout");
                    linearLayout = null;
                }
                linearLayout.setAlpha(((Float) animatedValue2).floatValue());
                return;
            default:
                kil kil = (kil) obj;
                Intrinsics.checkNotNullParameter(kil, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "v");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                kil.d.h = ((Integer) animatedValue3).intValue();
                kil.b.invalidate();
                return;
        }
    }
}
