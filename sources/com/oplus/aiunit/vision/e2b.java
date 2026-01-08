package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.meowai.client.InpaintClient;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class e2b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3519a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e2b(Object obj, int i) {
        this.f3519a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        int i2 = this.f3519a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                InpaintClient.InternalPaintCallback.a((InpaintClient.InternalPaintCallback) obj, valueAnimator);
                return;
            default:
                DeToolkitCheckedTextView deToolkitCheckedTextView = (DeToolkitCheckedTextView) obj;
                int i3 = DeToolkitCheckedTextView.g;
                Intrinsics.checkNotNullParameter(deToolkitCheckedTextView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Drawable mutate = deToolkitCheckedTextView.getBackground().mutate();
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                mutate.setAlpha(((Integer) animatedValue).intValue());
                if (deToolkitCheckedTextView.e) {
                    if (deToolkitCheckedTextView.f) {
                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                        i = 255 - ((Integer) animatedValue2).intValue();
                    } else {
                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                        i = ((Integer) animatedValue3).intValue();
                    }
                    deToolkitCheckedTextView.setTextColor(((((58624 + i) << 8) + i) << 8) + i);
                    return;
                }
                return;
        }
    }
}
