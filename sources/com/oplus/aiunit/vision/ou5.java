package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ou5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8225a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ou5(Object obj, int i) {
        this.f8225a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f8225a;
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
            default:
                e95 e95 = (e95) obj;
                Intrinsics.checkNotNullParameter(e95, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                e95.f3588a.invalidate();
                return;
        }
    }
}
