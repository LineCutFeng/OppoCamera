package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.supertext.core.view.ExtractionIconView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class t82 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10244a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t82(Object obj, int i) {
        this.f10244a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f10244a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(function1, "$updateListener");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                function1.invoke(Float.valueOf(((Float) animatedValue).floatValue()));
                return;
            default:
                ExtractionIconView extractionIconView = (ExtractionIconView) obj;
                int i2 = ExtractionIconView.Q;
                Intrinsics.checkNotNullParameter(extractionIconView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                extractionIconView.A = ((Integer) animatedValue2).intValue();
                extractionIconView.invalidate();
                return;
        }
    }
}
