package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.util.SizeF;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qxf implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f9205a;
    public final /* synthetic */ qpb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    public /* synthetic */ qxf(float f, qpb qpb, View view, float f2, float f3) {
        this.f9205a = f;
        this.b = qpb;
        this.c = view;
        this.d = f2;
        this.e = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = PhotoLnSSection.F;
        qpb qpb = this.b;
        Intrinsics.checkNotNullParameter(qpb, "$shadowBuilder");
        View view = this.c;
        Intrinsics.checkNotNullParameter(view, "$dragView");
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        float f = this.f9205a * floatValue;
        float f2 = floatValue * floatValue;
        qpb.c = f;
        SizeF sizeF = new SizeF(this.d * f2, this.e * f2);
        Intrinsics.checkNotNullParameter(sizeF, "<set-?>");
        qpb.f = sizeF;
        view.updateDragShadow(qpb);
    }
}
