package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class z6e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12864a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z6e(Object obj, int i) {
        this.f12864a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        int i = this.f12864a;
        Float f2 = null;
        Float f3 = null;
        View view = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                OliveView oliveView = (OliveView) obj;
                int i2 = OliveView.j;
                Intrinsics.checkNotNullParameter(oliveView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    float floatValue = ((Float) animatedValue).floatValue();
                    OliveView.AnimationStrategy animationStrategy = oliveView.i;
                    OliveView.AnimationStrategy.a aVar = OliveView.AnimationStrategy.a.ALPHA;
                    cga image = oliveView.getImage();
                    if (image != null) {
                        view = image.getView();
                    }
                    animationStrategy.onImageAnimUpdate$olive_viewplayer_release(aVar, floatValue, view);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            case 1:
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
                    FrameLayout frameLayout = photoCastingDeviceListDialog.n;
                    if (frameLayout != null) {
                        frameLayout.setAlpha(floatValue2);
                        return;
                    }
                    return;
                }
                return;
            default:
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
                v40.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList<Float> arrayList2 = v40.h;
                if (arrayList2.size() >= 16) {
                    ArrayList<Float> arrayList3 = v40.i;
                    if (arrayList3.size() >= 16) {
                        for (int i3 = 0; i3 < 16; i3++) {
                            float floatValue3 = arrayList2.get(i3).floatValue();
                            float floatValue4 = arrayList3.get(i3).floatValue();
                            Float f4 = arrayList2.get(i3);
                            Intrinsics.checkNotNullExpressionValue(f4, "get(...)");
                            arrayList.add(Float.valueOf(((floatValue4 - f4.floatValue()) * f) + floatValue3));
                        }
                        if (v40.f11092a.q != null) {
                            RectF rectF = v40.j;
                            Object obj2 = arrayList.get(0);
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            float floatValue5 = ((Number) obj2).floatValue();
                            Object obj3 = arrayList.get(1);
                            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                            float floatValue6 = ((Number) obj3).floatValue();
                            Object obj4 = arrayList.get(2);
                            Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                            float floatValue7 = ((Number) obj4).floatValue();
                            Object obj5 = arrayList.get(3);
                            Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                            rectF.set(floatValue5, floatValue6, floatValue7, ((Number) obj5).floatValue());
                            RectF rectF2 = v40.k;
                            Object obj6 = arrayList.get(4);
                            Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                            float floatValue8 = ((Number) obj6).floatValue();
                            Object obj7 = arrayList.get(5);
                            Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                            float floatValue9 = ((Number) obj7).floatValue();
                            Object obj8 = arrayList.get(6);
                            Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
                            float floatValue10 = ((Number) obj8).floatValue();
                            Object obj9 = arrayList.get(7);
                            Intrinsics.checkNotNullExpressionValue(obj9, "get(...)");
                            rectF2.set(floatValue8, floatValue9, floatValue10, ((Number) obj9).floatValue());
                        }
                        AnimationGradientTexture animationGradientTexture = v40.b;
                        if (animationGradientTexture != null) {
                            Object obj10 = arrayList.get(8);
                            Intrinsics.checkNotNullExpressionValue(obj10, "get(...)");
                            float floatValue11 = ((Number) obj10).floatValue();
                            Object obj11 = arrayList.get(9);
                            Intrinsics.checkNotNullExpressionValue(obj11, "get(...)");
                            float floatValue12 = ((Number) obj11).floatValue();
                            Object obj12 = arrayList.get(10);
                            Intrinsics.checkNotNullExpressionValue(obj12, "get(...)");
                            float floatValue13 = ((Number) obj12).floatValue();
                            Object obj13 = arrayList.get(11);
                            Intrinsics.checkNotNullExpressionValue(obj13, "get(...)");
                            animationGradientTexture.n.set(floatValue11, floatValue12, floatValue13, ((Number) obj13).floatValue());
                            Object obj14 = arrayList.get(12);
                            Intrinsics.checkNotNullExpressionValue(obj14, "get(...)");
                            float floatValue14 = ((Number) obj14).floatValue();
                            Object obj15 = arrayList.get(13);
                            Intrinsics.checkNotNullExpressionValue(obj15, "get(...)");
                            float floatValue15 = ((Number) obj15).floatValue();
                            Object obj16 = arrayList.get(14);
                            Intrinsics.checkNotNullExpressionValue(obj16, "get(...)");
                            float floatValue16 = ((Number) obj16).floatValue();
                            Object obj17 = arrayList.get(15);
                            Intrinsics.checkNotNullExpressionValue(obj17, "get(...)");
                            animationGradientTexture.o.set(floatValue14, floatValue15, floatValue16, ((Number) obj17).floatValue());
                            animationGradientTexture.r = f;
                            return;
                        }
                        return;
                    }
                }
                v40.c();
                return;
        }
    }
}
