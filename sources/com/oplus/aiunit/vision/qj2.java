package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.coui.appcompat.pressfeedback.COUICardFeedbackHelper;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class qj2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9013a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qj2(Object obj, int i) {
        this.f9013a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9013a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUICardFeedbackHelper.c((COUICardFeedbackHelper) obj, valueAnimator);
                return;
            case 1:
                View view = (View) obj;
                int i2 = WatermarkMasterSection.F0;
                Intrinsics.checkNotNullParameter(view, "$it");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                view.setClipBounds(new Rect(0, ((Integer) animatedValue).intValue(), view.getWidth(), view.getHeight()));
                return;
            default:
                Ref.FloatRef floatRef = (Ref.FloatRef) obj;
                Intrinsics.checkNotNullParameter(floatRef, "$currentAnimatedValue");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                floatRef.element = ((Float) animatedValue2).floatValue();
                return;
        }
    }
}
