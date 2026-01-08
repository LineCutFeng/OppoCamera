package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class uwn implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11009a;
    public final /* synthetic */ View b;

    public /* synthetic */ uwn(View view, int i) {
        this.f11009a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f11009a;
        View view = this.b;
        switch (i) {
            case 0:
                int i2 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                if (view != null) {
                    view.setClipBounds(new Rect(intValue, 0, view.getWidth(), view.getHeight()));
                    return;
                }
                return;
            default:
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                view.setTranslationY(((Float) animatedValue2).floatValue());
                return;
        }
    }
}
