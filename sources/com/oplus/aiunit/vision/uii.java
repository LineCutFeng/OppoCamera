package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.aiunit.vision.vx0;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import com.oplus.supertext.core.view.SuperTextScaleImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class uii implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10826a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uii(Object obj, int i) {
        this.f10826a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        int i = this.f10826a;
        View view = null;
        Float f2 = null;
        Float f3 = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                Intrinsics.checkNotNullParameter(valueAnimator, "p0");
                function1.invoke(valueAnimator);
                return;
            case 1:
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
                    if (video != null) {
                        view = video.getView();
                    }
                    animationStrategy.onVideoAnimUpdate$olive_viewplayer_release(aVar, floatValue, view);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            case 2:
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = (PhotoCastingDeviceListDialog) obj;
                PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                if (animatedValue2 instanceof Float) {
                    f3 = (Float) animatedValue2;
                }
                if (f3 != null) {
                    float floatValue2 = f3.floatValue();
                    COUICardView cOUICardView = photoCastingDeviceListDialog.o;
                    if (cOUICardView != null) {
                        cOUICardView.setAlpha(floatValue2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                v40 v40 = (v40) obj;
                Intrinsics.checkNotNullParameter(v40, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                if (animatedValue3 instanceof Float) {
                    f2 = (Float) animatedValue3;
                }
                if (f2 != null) {
                    f = f2.floatValue();
                } else {
                    f = 1.0f;
                }
                v40.f11092a.Q = f;
                AnimationGradientTexture animationGradientTexture = v40.b;
                if (animationGradientTexture != null) {
                    RectF d = v40.d(v40.p, v40.q, f);
                    animationGradientTexture.n.set(d.left, d.top, d.right, d.bottom);
                    animationGradientTexture.s = f;
                }
                v40.j.set(v40.d(v40.n, v40.o, f));
                v40.k.set(v40.d(v40.l, v40.m, f));
                yyl yyl = v40.v;
                if (yyl != null) {
                    yyl.c.set(v40.d(v40.r, v40.s, f));
                    yyl.b.set(v40.d(v40.t, v40.u, f));
                }
                vx0.a aVar2 = v40.w;
                if (aVar2 != null) {
                    aVar2.b(f);
                    return;
                }
                return;
            case 4:
                pqa pqa = (pqa) obj;
                Intrinsics.checkNotNullParameter(pqa, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                pqa.c = ((Float) animatedValue4).floatValue();
                if (pqa.d && ((float) valueAnimator.getCurrentPlayTime()) > ((float) valueAnimator.getDuration()) * 0.4f) {
                    pqa.d = false;
                    valueAnimator.cancel();
                    pqa.a(pqa.c, pqa.f8612a);
                    return;
                }
                return;
            default:
                SuperTextScaleImageView.c((SuperTextScaleImageView) obj, valueAnimator);
                return;
        }
    }
}
