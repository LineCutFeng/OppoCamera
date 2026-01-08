package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import com.coui.appcompat.edittext.COUIEditText;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ErrorMsgAnimHelper.kt */
/* loaded from: classes10.dex */
public final class ec7 {

    /* renamed from: a  reason: collision with root package name */
    public final ValueAnimator f3632a;
    public final ValueAnimator b;
    public float c;

    /* compiled from: ErrorMsgAnimHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements COUIEditText.OnErrorStateChangedListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ec7 f3633a;
        public final /* synthetic */ COUIEditText b;

        public a(ec7 ec7, COUIEditText cOUIEditText) {
            this.f3633a = ec7;
            this.b = cOUIEditText;
        }

        @Override // com.coui.appcompat.edittext.COUIEditText.OnErrorStateChangedListener
        public final void onErrorStateChangeAnimationEnd(boolean z) {
            int i;
            COUIEditText cOUIEditText = this.b;
            Editable text = cOUIEditText.getText();
            if (text != null) {
                i = text.length();
            } else {
                i = 0;
            }
            cOUIEditText.setSelection(i);
        }

        @Override // com.coui.appcompat.edittext.COUIEditText.OnErrorStateChangedListener
        public final void onErrorStateChanged(boolean z) {
            ec7 ec7 = this.f3633a;
            ValueAnimator valueAnimator = ec7.f3632a;
            if (valueAnimator.isStarted()) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = ec7.b;
            if (valueAnimator2.isStarted()) {
                valueAnimator2.cancel();
            }
            if (z) {
                valueAnimator.start();
            } else {
                valueAnimator2.start();
            }
        }
    }

    public ec7(COUIEditText cOUIEditText, TextView textView) {
        Intrinsics.checkNotNullParameter(cOUIEditText, "colorEditText");
        Intrinsics.checkNotNullParameter(textView, "errorMessageTextView");
        PathInterpolator pathInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        cOUIEditText.addOnErrorStateChangedListener(new a(this, cOUIEditText));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        this.f3632a = ofFloat;
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(textView) { // from class: com.oplus.aiunit.vision.cc7
            public final /* synthetic */ TextView b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ec7 ec7 = ec7.this;
                Intrinsics.checkNotNullParameter(ec7, "this$0");
                TextView textView2 = this.b;
                Intrinsics.checkNotNullParameter(textView2, "$errorMessageTextView");
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                ec7.c = ((Float) animatedValue).floatValue();
                textView2.setVisibility(0);
                textView2.setAlpha(ec7.c);
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat2, "ofFloat(...)");
        this.b = ofFloat2;
        ofFloat2.setDuration(283L);
        ofFloat2.setInterpolator(pathInterpolator);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(textView) { // from class: com.oplus.aiunit.vision.dc7
            public final /* synthetic */ TextView b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                boolean z;
                ec7 ec7 = ec7.this;
                Intrinsics.checkNotNullParameter(ec7, "this$0");
                TextView textView2 = this.b;
                Intrinsics.checkNotNullParameter(textView2, "$errorMessageTextView");
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                ec7.c = floatValue;
                int i = 0;
                if (floatValue == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = 8;
                }
                textView2.setVisibility(i);
                textView2.setAlpha(ec7.c);
            }
        });
    }
}
