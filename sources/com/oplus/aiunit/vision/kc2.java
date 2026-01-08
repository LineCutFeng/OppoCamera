package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.progressbar.COUICircularProgressDrawable;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class kc2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6255a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kc2(Object obj, int i) {
        this.f6255a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        boolean z;
        int i = this.f6255a;
        Object obj = this.b;
        switch (i) {
            case 0:
                oc2 oc2 = (oc2) obj;
                Intrinsics.checkNotNullParameter(oc2, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                if (oc2.d) {
                    oc2.e(floatValue);
                    return;
                } else {
                    oc2.d(floatValue);
                    return;
                }
            case 1:
                COUICircularProgressDrawable.b((COUICircularProgressDrawable) obj, valueAnimator);
                return;
            case 2:
                PhotoPagerSection.b bVar = (PhotoPagerSection.b) obj;
                Intrinsics.checkNotNullParameter(bVar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Function1<Float, Unit> function1 = bVar.j;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                function1.invoke((Float) animatedValue2);
                return;
            default:
                COUIAnimateTextView cOUIAnimateTextView = (COUIAnimateTextView) obj;
                int i2 = COUIAnimateTextView.x;
                cOUIAnimateTextView.getClass();
                if (valueAnimator.getAnimatedValue() != null) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float duration = (float) cOUIAnimateTextView.f16050a.getDuration();
                    float f2 = duration - ((float) cOUIAnimateTextView.j);
                    if (floatValue2 > f2 / duration) {
                        f = 1.0f;
                    } else {
                        f = floatValue2 * (duration / f2);
                    }
                    int ceil = ((int) Math.ceil((double) (f * ((float) (cOUIAnimateTextView.e.length() - 1))))) + 1;
                    cOUIAnimateTextView.postInvalidate();
                    if (ceil >= cOUIAnimateTextView.e.length()) {
                        ceil = cOUIAnimateTextView.e.length() - 1;
                    }
                    if (ceil > cOUIAnimateTextView.t) {
                        cOUIAnimateTextView.t = ceil;
                        int i3 = ceil + 1;
                        if (i3 < cOUIAnimateTextView.e.length()) {
                            char charAt = cOUIAnimateTextView.e.charAt(ceil);
                            char charAt2 = cOUIAnimateTextView.e.charAt(i3);
                            if (Character.isHighSurrogate(charAt)) {
                                z = Character.isLowSurrogate(charAt2);
                            } else {
                                z = false;
                            }
                            if (z) {
                                cOUIAnimateTextView.setText(cOUIAnimateTextView.e.subSequence(0, ceil + 2));
                                return;
                            }
                        }
                        if (!Character.isLowSurrogate(cOUIAnimateTextView.e.charAt(ceil))) {
                            cOUIAnimateTextView.setText(cOUIAnimateTextView.e.subSequence(0, i3));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
