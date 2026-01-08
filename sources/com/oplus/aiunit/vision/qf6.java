package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class qf6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8965a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qf6(Object obj, int i) {
        this.f8965a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f8965a;
        Object obj = this.b;
        switch (i) {
            case 0:
                rf6 rf6 = (rf6) obj;
                Intrinsics.checkNotNullParameter(rf6, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                rf6.g = ((Integer) animatedValue).intValue();
                return;
            case 1:
                fq0 fq0 = (fq0) obj;
                Intrinsics.checkNotNullParameter(fq0, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Function1<? super Float, Unit> function1 = fq0.d;
                if (function1 != null) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                    function1.invoke((Float) animatedValue2);
                    return;
                }
                return;
            default:
                kil kil = (kil) obj;
                Intrinsics.checkNotNullParameter(kil, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "v");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                kil.d.g = ((Float) animatedValue3).floatValue();
                kil.b.invalidate();
                return;
        }
    }
}
