package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import com.oplus.gallery.olivesdk.view.OliveView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wih implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11709a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wih(Object obj, int i) {
        this.f11709a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        int i = this.f11709a;
        Object obj = this.b;
        switch (i) {
            case 0:
                xih.a((zih) obj, valueAnimator);
                return;
            default:
                OliveView oliveView = (OliveView) obj;
                int i2 = OliveView.j;
                Intrinsics.checkNotNullParameter(oliveView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    float floatValue = ((Float) animatedValue).floatValue();
                    OliveView.AnimationStrategy animationStrategy = oliveView.i;
                    OliveView.AnimationStrategy.a aVar = OliveView.AnimationStrategy.a.SCALE;
                    ega video = oliveView.getVideo();
                    if (video == null) {
                        view = null;
                    } else {
                        view = video.getView();
                    }
                    animationStrategy.onVideoAnimUpdate$olive_viewplayer_release(aVar, floatValue, view);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
    }
}
