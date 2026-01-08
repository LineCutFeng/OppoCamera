package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.progressbar.COUICircularProgressDrawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jc2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5829a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc2(Object obj, int i) {
        this.f5829a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f5829a;
        Object obj = this.b;
        switch (i) {
            case 0:
                oc2 oc2 = (oc2) obj;
                Intrinsics.checkNotNullParameter(oc2, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                if (oc2.d) {
                    oc2.d(floatValue);
                    return;
                } else {
                    oc2.e(floatValue);
                    return;
                }
            default:
                COUICircularProgressDrawable.d((COUICircularProgressDrawable) obj, valueAnimator);
                return;
        }
    }
}
