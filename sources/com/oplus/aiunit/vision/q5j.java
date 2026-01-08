package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import com.oplus.gallery.olivesdk.view.OliveView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class q5j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8816a;
    public final /* synthetic */ View b;

    public /* synthetic */ q5j(View view, int i) {
        this.f8816a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        int i = this.f8816a;
        View view2 = this.b;
        switch (i) {
            case 0:
                RotateClipFrameView.d.invoke$lambda$1$lambda$0((RotateClipFrameView) view2, valueAnimator);
                return;
            default:
                OliveView oliveView = (OliveView) view2;
                int i2 = OliveView.j;
                Intrinsics.checkNotNullParameter(oliveView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    float floatValue = ((Float) animatedValue).floatValue();
                    OliveView.AnimationStrategy animationStrategy = oliveView.i;
                    OliveView.AnimationStrategy.a aVar = OliveView.AnimationStrategy.a.SCALE;
                    cga image = oliveView.getImage();
                    if (image == null) {
                        view = null;
                    } else {
                        view = image.getView();
                    }
                    animationStrategy.onImageAnimUpdate$olive_viewplayer_release(aVar, floatValue, view);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
    }
}
