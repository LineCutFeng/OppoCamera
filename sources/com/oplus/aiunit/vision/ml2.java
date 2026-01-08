package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.seekbar.COUISeekBar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ml2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7221a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ml2(Object obj, int i) {
        this.f7221a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f7221a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUISeekBar) obj).lambda$getEnlargeAnimator$0(valueAnimator);
                return;
            default:
                rf6 rf6 = (rf6) obj;
                Intrinsics.checkNotNullParameter(rf6, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                rf6.l = intValue;
                cca cca = rf6.c;
                if (cca != null) {
                    cca.d(Integer.valueOf(intValue));
                    return;
                }
                return;
        }
    }
}
