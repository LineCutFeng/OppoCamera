package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class o8d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7937a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o8d(Object obj, int i) {
        this.f7937a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f7937a;
        Object obj = this.b;
        switch (i) {
            case 0:
                q8d q8d = (q8d) obj;
                Intrinsics.checkNotNullParameter(q8d, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                q8d.c = ((Float) animatedValue).floatValue();
                return;
            default:
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(function1, "$onUpdate");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                function1.invoke((Integer) animatedValue2);
                return;
        }
    }
}
