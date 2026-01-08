package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class b5c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2219a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b5c(Object obj, int i) {
        this.f2219a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f2219a;
        Object obj = this.b;
        switch (i) {
            case 0:
                f5c f5c = (f5c) obj;
                Intrinsics.checkNotNullParameter(f5c, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                for (View view : f5c.f3997a.b(f5c.c)) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    f5c.a(((Float) animatedValue).floatValue(), view);
                }
                return;
            default:
                View view2 = (View) obj;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                view2.setAlpha(((Float) animatedValue2).floatValue());
                return;
        }
    }
}
