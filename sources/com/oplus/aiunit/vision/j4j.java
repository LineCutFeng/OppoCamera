package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimpleAnimaScene.kt */
/* loaded from: classes8.dex */
public final class j4j extends hnk {
    public final View i;
    public final rln j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j4j(ConstraintLayout constraintLayout, rln rln, w wVar) {
        super("ResultToQueryAnimaScene", wVar);
        Intrinsics.checkNotNullParameter(constraintLayout, "mRootContainer");
        Intrinsics.checkNotNullParameter(rln, "mViewControl");
        this.i = constraintLayout;
        this.j = rln;
    }

    public static ObjectAnimator d(View view) {
        ObjectAnimator a2 = fz0.a(view, "alpha", view.getAlpha(), 0.0f, 0, 100, new COUIMoveEaseInterpolator());
        a2.addListener(new h4j(view));
        return a2;
    }

    @Override // com.oplus.aiunit.vision.hnk
    public final void b(ink ink) {
        Intrinsics.checkNotNullParameter(ink, "onCompleted");
        ink.invoke((ink) e());
    }

    public final AnimatorSet e() {
        rln rln = this.j;
        rln.f9531a.e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        dmn dmn = rln.f9531a;
        ViewGroup.LayoutParams layoutParams = dmn.e.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int measuredHeight = dmn.e.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        View view = this.i;
        int measuredHeight2 = view.getMeasuredHeight();
        ArrayList arrayList = new ArrayList();
        arrayList.add(d(dmn.j));
        arrayList.add(d(dmn.m));
        arrayList.add(d(dmn.k));
        arrayList.add(d(dmn.l));
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ValueAnimator ofInt = ValueAnimator.ofInt(measuredHeight2, measuredHeight);
        ofInt.setDuration(400L);
        ofInt.setInterpolator(new COUIMoveEaseInterpolator());
        ofInt.addUpdateListener(new cm6(1, layoutParams2, this));
        arrayList.add(ofInt);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new i4j(this, layoutParams2));
        return animatorSet;
    }
}
