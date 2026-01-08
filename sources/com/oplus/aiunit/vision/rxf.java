package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.util.SizeF;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rxf implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f9684a;
    public final /* synthetic */ av5 b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ qpb e;
    public final /* synthetic */ View f;
    public final /* synthetic */ PhotoLnSSection g;

    public /* synthetic */ rxf(float f, av5 av5, float f2, float f3, qpb qpb, View view, PhotoLnSSection photoLnSSection) {
        this.f9684a = f;
        this.b = av5;
        this.c = f2;
        this.d = f3;
        this.e = qpb;
        this.f = view;
        this.g = photoLnSSection;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = PhotoLnSSection.F;
        av5 av5 = this.b;
        Intrinsics.checkNotNullParameter(av5, "$dragItem");
        qpb qpb = this.e;
        Intrinsics.checkNotNullParameter(qpb, "$shadowBuilder");
        View view = this.f;
        Intrinsics.checkNotNullParameter(view, "$dragView");
        PhotoLnSSection photoLnSSection = this.g;
        Intrinsics.checkNotNullParameter(photoLnSSection, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        float f = (0.4f * floatValue) + 0.6f;
        boolean z = true;
        float f2 = (float) 1;
        float f3 = this.f9684a;
        float a2 = kw5.a(f2, f3, floatValue, f3) * av5.b;
        float f4 = f2 - floatValue;
        float f5 = this.c * f4;
        float f6 = this.d * f4;
        ValueAnimator valueAnimator2 = photoLnSSection.q;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            z = false;
        }
        if (!z) {
            qpb.c = f;
            SizeF sizeF = new SizeF(f5, f6);
            Intrinsics.checkNotNullParameter(sizeF, "<set-?>");
            qpb.f = sizeF;
        }
        qpb.d = a2;
        view.updateDragShadow(qpb);
    }
}
