package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.oplus.gallery.sharepage.widget.GalleryFadeBackImageView;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.VideoOliveCoverView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jl2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5937a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jl2(Object obj, int i) {
        this.f5937a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Float f;
        float f2;
        int i = this.f5937a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUISearchViewAnimate) obj).lambda$initSearchViewEnterAnimator$0(valueAnimator);
                return;
            case 1:
                vii vii = (vii) obj;
                Intrinsics.checkNotNullParameter(vii, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Rect rect = vii.c;
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) animatedValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                vii.b = animatedFraction;
                vii.f11279a.invoke(vii.c, Float.valueOf(animatedFraction));
                return;
            case 2:
                v40 v40 = (v40) obj;
                Intrinsics.checkNotNullParameter(v40, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                if (animatedValue2 instanceof Float) {
                    f = (Float) animatedValue2;
                } else {
                    f = null;
                }
                if (f != null) {
                    f2 = f.floatValue();
                } else {
                    f2 = 1.0f;
                }
                v40.f = f2;
                return;
            case 3:
                GalleryFadeBackImageView galleryFadeBackImageView = (GalleryFadeBackImageView) obj;
                int i2 = GalleryFadeBackImageView.f;
                galleryFadeBackImageView.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue("scaleHolder");
                if (animatedValue3 != null) {
                    float floatValue = ((Float) animatedValue3).floatValue();
                    galleryFadeBackImageView.c = floatValue;
                    galleryFadeBackImageView.setScaleX(floatValue);
                    galleryFadeBackImageView.setScaleY(galleryFadeBackImageView.c);
                    return;
                }
                return;
            default:
                VideoOliveCoverView videoOliveCoverView = (VideoOliveCoverView) obj;
                int i3 = VideoOliveCoverView.Q;
                Intrinsics.checkNotNullParameter(videoOliveCoverView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue4).intValue();
                videoOliveCoverView.C = intValue;
                videoOliveCoverView.j = tgc.x((((float) intValue) / 255.0f) * 100.0f);
                videoOliveCoverView.invalidate();
                return;
        }
    }
}
