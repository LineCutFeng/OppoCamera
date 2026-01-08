package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.util.function.IntConsumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class cm6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2894a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cm6(int i, Object obj, Object obj2) {
        this.f2894a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f2894a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((IntConsumer) obj).accept(((Integer) ((ValueAnimator) obj2).getAnimatedValue()).intValue());
                return;
            default:
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) obj2;
                j4j j4j = (j4j) obj;
                Intrinsics.checkNotNullParameter(j4j, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
                j4j.i.setLayoutParams(layoutParams);
                return;
        }
    }
}
