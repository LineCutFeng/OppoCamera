package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.kil;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ll2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6821a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ll2(Object obj, int i) {
        this.f6821a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f6821a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUISeekBar.a((COUISeekBar) obj, valueAnimator);
                return;
            case 1:
                rf6 rf6 = (rf6) obj;
                Intrinsics.checkNotNullParameter(rf6, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                rf6.g(kw6.d(((Float) animatedValue).floatValue(), rf6.g));
                return;
            case 2:
                z8j z8j = (z8j) obj;
                Intrinsics.checkNotNullParameter(z8j, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                z8j.p(((Integer) animatedValue2).intValue());
                return;
            case 3:
                wj5 wj5 = (wj5) obj;
                Intrinsics.checkNotNullParameter(wj5, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                wj5.f(((Float) animatedValue3).floatValue(), wj5.e);
                return;
            case 4:
                AiCompositionMaskView.a((AiCompositionMaskView) obj, valueAnimator);
                return;
            default:
                kil kil = (kil) obj;
                Intrinsics.checkNotNullParameter(kil, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "v");
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue4).floatValue();
                kil.b bVar = kil.d;
                kil.c cVar = kil.c;
                float f = cVar.g;
                bVar.i = f8d.a(1.0f, floatValue, f - cVar.e, f);
                bVar.j = (int) (((float) cVar.h) * floatValue);
                kil.b.invalidate();
                return;
        }
    }
}
