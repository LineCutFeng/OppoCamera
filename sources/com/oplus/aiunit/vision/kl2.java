package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.sharepage.widget.GalleryFadeBackImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class kl2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6365a;
    public final /* synthetic */ View b;

    public /* synthetic */ kl2(View view, int i) {
        this.f6365a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        int i = this.f6365a;
        View view2 = this.b;
        switch (i) {
            case 0:
                ((COUISearchViewAnimate) view2).lambda$initSearchViewEnterAnimator$1(valueAnimator);
                return;
            case 1:
                OliveView oliveView = (OliveView) view2;
                int i2 = OliveView.j;
                Intrinsics.checkNotNullParameter(oliveView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    float floatValue = ((Float) animatedValue).floatValue();
                    OliveView.AnimationStrategy animationStrategy = oliveView.i;
                    OliveView.AnimationStrategy.a aVar = OliveView.AnimationStrategy.a.ALPHA;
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
            default:
                GalleryFadeBackImageView galleryFadeBackImageView = (GalleryFadeBackImageView) view2;
                int i3 = GalleryFadeBackImageView.f;
                galleryFadeBackImageView.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue("scaleHolder");
                if (animatedValue2 != null) {
                    float floatValue2 = ((Float) animatedValue2).floatValue();
                    galleryFadeBackImageView.c = floatValue2;
                    galleryFadeBackImageView.setScaleX(floatValue2);
                    galleryFadeBackImageView.setScaleY(galleryFadeBackImageView.c);
                    return;
                }
                return;
        }
    }
}
