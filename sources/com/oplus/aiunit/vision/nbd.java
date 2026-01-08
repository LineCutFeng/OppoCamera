package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import com.oplus.gallery.basebiz.widget.MultiLayerImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nbd implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7523a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nbd(Object obj, int i) {
        this.f7523a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer num;
        int i = this.f7523a;
        boolean z = true;
        Object obj = this.b;
        switch (i) {
            case 0:
                MultiLayerImageView multiLayerImageView = (MultiLayerImageView) obj;
                int i2 = MultiLayerImageView.f13516a;
                Intrinsics.checkNotNullParameter(multiLayerImageView, "this$0");
                int action = motionEvent.getAction();
                if (action == 0) {
                    multiLayerImageView.c(true);
                } else if (action == 1 || action == 3) {
                    multiLayerImageView.c(false);
                }
                return false;
            default:
                pqa pqa = (pqa) obj;
                Intrinsics.checkNotNullParameter(pqa, "this$0");
                if (motionEvent != null) {
                    num = Integer.valueOf(motionEvent.getAction());
                } else {
                    num = null;
                }
                if (num != null && num.intValue() == 0) {
                    pqa.b(pqa.b, true);
                    PathInterpolator pathInterpolator = ish.f5621a;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.9f);
                    ofFloat.setDuration(200L);
                    PathInterpolator pathInterpolator2 = ish.f5621a;
                    ofFloat.setInterpolator(pathInterpolator2);
                    Intrinsics.checkNotNull(ofFloat);
                    pqa.b = ofFloat;
                    ofFloat.addUpdateListener(new uii(pqa, 4));
                    ValueAnimator valueAnimator = pqa.b;
                    View view2 = pqa.f8612a;
                    view2.clearAnimation();
                    ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.9f, 1.0f, 0.9f, ((float) view2.getWidth()) / 2.0f, ((float) view2.getHeight()) / 2.0f);
                    scaleAnimation.setDuration(200);
                    scaleAnimation.setFillAfter(true);
                    scaleAnimation.setInterpolator(pathInterpolator2);
                    scaleAnimation.setAnimationListener(new oqa(valueAnimator));
                    view2.startAnimation(scaleAnimation);
                } else {
                    if ((num == null || num.intValue() != 1) && (num == null || num.intValue() != 3)) {
                        z = false;
                    }
                    if (z) {
                        pqa.b(pqa.b, false);
                        pqa.a(pqa.c, pqa.f8612a);
                    }
                }
                return false;
        }
    }
}
