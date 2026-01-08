package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.gallery.olivesdk.view.OliveView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class cwk implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3024a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cwk(Object obj, int i) {
        this.f3024a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f3024a;
        View view = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ewk ewk = (ewk) obj;
                Intrinsics.checkNotNullParameter(ewk, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                ViewParent parent = ewk.i().getParent();
                if (parent instanceof ViewGroup) {
                    view = (ViewGroup) parent;
                }
                if (view != null) {
                    ewk.i().setAlpha(1.0f);
                    ewk.i().setScaleX(1.0f);
                    ewk.i().setScaleY(1.0f);
                    ewk.i().setTranslationY((float) RangesKt.coerceAtLeast((view.getBottom() - view.getPaddingBottom()) - ewk.i().getBottom(), 0));
                    return;
                }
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
                    cga image = oliveView.getImage();
                    if (image != null) {
                        view = image.getView();
                    }
                    animationStrategy.onImageAnimUpdate$olive_viewplayer_release(aVar, floatValue, view);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
    }
}
