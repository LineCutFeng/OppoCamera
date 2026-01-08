package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class xyn implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12330a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xyn(Object obj, int i) {
        this.f12330a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f12330a;
        Object obj = this.b;
        switch (i) {
            case 0:
                WatermarkSection watermarkSection = (WatermarkSection) obj;
                doj doj = WatermarkSection.X;
                Intrinsics.checkNotNullParameter(watermarkSection, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNullExpressionValue(animatedValue, "getAnimatedValue(...)");
                LinearLayout linearLayout = watermarkSection.C;
                if (linearLayout != null) {
                    linearLayout.setAlpha(((Float) animatedValue).floatValue());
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
