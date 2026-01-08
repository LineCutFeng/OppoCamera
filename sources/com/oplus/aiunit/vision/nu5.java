package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView;
import com.oplus.gallery.photoeditor.widget.BaseShapeView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nu5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7773a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nu5(Object obj, int i) {
        this.f7773a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f7773a;
        Object obj = this.b;
        switch (i) {
            case 0:
                qu5 qu5 = (qu5) obj;
                Intrinsics.checkNotNullParameter(qu5, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                DragAnimationView dragAnimationView = qu5.l;
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                dragAnimationView.setProgress(((float) ((Integer) animatedValue).intValue()) / ((float) 450));
                qu5.l.invalidate();
                return;
            case 1:
                BaseShapeView baseShapeView = (BaseShapeView) obj;
                int i2 = BaseShapeView.q;
                Intrinsics.checkNotNullParameter(baseShapeView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                baseShapeView.h = ((Float) animatedValue2).floatValue();
                baseShapeView.postInvalidateOnAnimation();
                return;
            default:
                e95 e95 = (e95) obj;
                Intrinsics.checkNotNullParameter(e95, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                e95.f3588a.invalidate();
                return;
        }
    }
}
