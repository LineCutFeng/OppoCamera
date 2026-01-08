package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.pressfeedback.COUICardFeedbackHelper;
import com.coui.appcompat.tips.COUIMarqueeTextView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class rj2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9500a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rj2(Object obj, int i) {
        this.f9500a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9500a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUICardFeedbackHelper.a((COUICardFeedbackHelper) obj, valueAnimator);
                return;
            default:
                COUIMarqueeTextView.a((COUIMarqueeTextView) obj, valueAnimator);
                return;
        }
    }
}
