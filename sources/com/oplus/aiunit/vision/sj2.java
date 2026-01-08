package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.coui.appcompat.pressfeedback.COUICardFeedbackHelper;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class sj2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9949a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sj2(Object obj, int i) {
        this.f9949a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9949a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUICardFeedbackHelper.b((COUICardFeedbackHelper) obj, valueAnimator);
                return;
            default:
                View view = (View) obj;
                int i2 = WatermarkMasterSection.F0;
                Intrinsics.checkNotNullParameter(view, "$it");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                view.setClipBounds(new Rect(0, ((Integer) animatedValue).intValue(), view.getWidth(), view.getHeight()));
                return;
        }
    }
}
