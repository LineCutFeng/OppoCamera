package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bnn implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2447a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bnn(Object obj, int i) {
        this.f2447a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f2447a;
        Object obj = this.b;
        switch (i) {
            case 0:
                cnn cnn = (cnn) obj;
                Intrinsics.checkNotNullParameter(cnn, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                if (cnn.g) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    cnn.a(1.0f - ((Float) animatedValue).floatValue());
                    return;
                }
                return;
            default:
                ImageView imageView = (ImageView) obj;
                PathInterpolator pathInterpolator = WatermarkMenuAdapter.p;
                Intrinsics.checkNotNullParameter(imageView, "$itemView");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNullExpressionValue(animatedValue2, "getAnimatedValue(...)");
                imageView.setAlpha(((Float) animatedValue2).floatValue());
                return;
        }
    }
}
