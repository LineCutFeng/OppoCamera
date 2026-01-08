package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class wyn implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11911a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wyn(Object obj, int i) {
        this.f11911a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f11911a;
        Object obj = this.b;
        switch (i) {
            case 0:
                WatermarkSection watermarkSection = (WatermarkSection) obj;
                doj doj = WatermarkSection.X;
                Intrinsics.checkNotNullParameter(watermarkSection, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNullExpressionValue(animatedValue, "getAnimatedValue(...)");
                RelativeLayout relativeLayout = watermarkSection.B;
                if (relativeLayout != null) {
                    relativeLayout.setAlpha(((Float) animatedValue).floatValue());
                    return;
                }
                return;
            default:
                k7h k7h = (k7h) obj;
                Intrinsics.checkNotNullParameter(k7h, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                k7h.F.invalidate();
                return;
        }
    }
}
