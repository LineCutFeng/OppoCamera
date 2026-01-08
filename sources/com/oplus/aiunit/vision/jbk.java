package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareViewTranslationAnim.kt */
/* loaded from: classes10.dex */
public final class jbk {

    /* renamed from: a  reason: collision with root package name */
    public AnimatorSet f5828a;
    public float b;

    public static ValueAnimator b(boolean z, RoundLinearLayout roundLinearLayout) {
        float f;
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(new COUIEaseInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(roundLinearLayout, z) { // from class: com.oplus.aiunit.vision.ibk

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ View f5421a;
            public final /* synthetic */ boolean b;

            {
                this.f5421a = r1;
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view = this.f5421a;
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                view.setAlpha(floatValue);
                if (this.b) {
                    float f3 = (floatValue * 0.2f) + 0.8f;
                    view.setScaleX(f3);
                    view.setScaleY(f3);
                }
            }
        });
        Intrinsics.checkNotNull(ofFloat);
        return ofFloat;
    }

    public static ValueAnimator c(int i, int i2, RoundLinearLayout roundLinearLayout) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) i, (float) i2);
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new COUIInEaseInterpolator());
        ofFloat.addUpdateListener(new uwn(roundLinearLayout, 1));
        Intrinsics.checkNotNull(ofFloat);
        return ofFloat;
    }

    public final ValueAnimator a(boolean z, long j, View view) {
        float f;
        float f2 = this.b;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(new COUIEaseInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view, this) { // from class: com.oplus.aiunit.vision.hbk

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ View f5007a;
            public final /* synthetic */ jbk b;

            {
                this.f5007a = r1;
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view2 = this.f5007a;
                Intrinsics.checkNotNullParameter(view2, "$outsideView");
                jbk jbk = this.b;
                Intrinsics.checkNotNullParameter(jbk, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                view2.setAlpha(floatValue);
                jbk.b = floatValue;
            }
        });
        Intrinsics.checkNotNull(ofFloat);
        return ofFloat;
    }
}
