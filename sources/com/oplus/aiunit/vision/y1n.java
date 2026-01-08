package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SimpleAnimaScene.kt */
@SourceDebugExtension({"SMAP\nSimpleAnimaScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleAnimaScene.kt\ncom/oplus/support/dmp/aiask/anima/TvToResultAnimaScene\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,560:1\n1#2:561\n*E\n"})
/* loaded from: classes8.dex */
public final class y1n extends hnk {
    public final View i;
    public final View j;
    public final View k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final ArrayList<Animator> o;
    public Function1<? super Animator, Unit> p;
    public x1n q;
    public final Handler r;
    public cu6 s;

    public y1n(TextView textView, LinearLayout linearLayout, ChipGroup chipGroup) {
        super("TvToResultAnimaScene", null);
        boolean z;
        boolean z2;
        this.i = textView;
        this.j = linearLayout;
        this.k = chipGroup;
        boolean z3 = true;
        if (textView == null) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        if (linearLayout == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.m = z2;
        this.n = chipGroup != null ? false : z3;
        this.o = new ArrayList<>();
        this.r = new Handler(Looper.getMainLooper());
    }

    public static void e(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
        view.setAlpha(0.0f);
        view.setLayoutParams(layoutParams2);
        view.setVisibility(0);
    }

    @Override // com.oplus.aiunit.vision.hnk
    public final void b(ink ink) {
        Intrinsics.checkNotNullParameter(ink, "onCompleted");
        this.p = ink;
        View view = this.k;
        View view2 = this.j;
        View view3 = this.i;
        if (view3 == null && view2 == null && view == null) {
            ink.invoke((ink) null);
            return;
        }
        boolean z = this.n;
        boolean z2 = this.m;
        boolean z3 = this.l;
        if (!z3 || !z2 || !z) {
            ArrayList<Animator> arrayList = this.o;
            if (!z3 && view3 != null) {
                view3.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                arrayList.add(d(8, view3));
            }
            if (!z && view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                arrayList.add(d(16, view));
            }
            if (z2) {
                f(ink);
            } else if (view2 != null) {
                e(view2);
                v1n v1n = new v1n(view2, this, ink);
                cu6 cu6 = new cu6(1, this, new w1n(view2, this, ink), view2);
                this.s = cu6;
                Handler handler = this.r;
                if (handler != null) {
                    handler.removeCallbacks(cu6);
                }
                if (handler != null) {
                    handler.postDelayed(cu6, 32);
                }
                x1n x1n = new x1n(view2, this, v1n);
                this.q = x1n;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnGlobalLayoutListener(x1n);
                }
            }
        } else {
            ink.invoke((ink) null);
        }
    }

    @Override // com.oplus.aiunit.vision.hnk, com.oplus.aiunit.vision.dcb
    public final boolean cancel() {
        View view;
        ViewTreeObserver viewTreeObserver;
        Handler handler;
        if (!super.cancel()) {
            return false;
        }
        Function1<? super Animator, Unit> function1 = this.p;
        if (function1 != null) {
            function1.invoke(null);
        }
        this.p = null;
        cu6 cu6 = this.s;
        if (!(cu6 == null || (handler = this.r) == null)) {
            handler.removeCallbacks(cu6);
        }
        x1n x1n = this.q;
        if (x1n == null || (view = this.j) == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return true;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(x1n);
        return true;
    }

    public final AnimatorSet d(int i, View view) {
        int measuredHeight = view.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        int c = wr4.c(i);
        int c2 = wr4.c(16);
        view.setLayoutParams(layoutParams2);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, measuredHeight);
        ofInt.setDuration(400L);
        ofInt.setInterpolator(new COUIMoveEaseInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view) { // from class: com.oplus.aiunit.vision.r1n
            public final /* synthetic */ View b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ConstraintLayout.LayoutParams layoutParams3 = ConstraintLayout.LayoutParams.this;
                Intrinsics.checkNotNullParameter(layoutParams3, "$params");
                View view2 = this.b;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                ((ViewGroup.MarginLayoutParams) layoutParams3).height = ((Integer) animatedValue).intValue();
                view2.setLayoutParams(layoutParams3);
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(0, c);
        ofInt2.setDuration(150L);
        ofInt2.setInterpolator(new COUIMoveEaseInterpolator());
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(c2, c, layoutParams2, view) { // from class: com.oplus.aiunit.vision.s1n

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f9725a;
            public final /* synthetic */ int b;
            public final /* synthetic */ ConstraintLayout.LayoutParams c;
            public final /* synthetic */ View d;

            {
                this.f9725a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ConstraintLayout.LayoutParams layoutParams3 = this.c;
                Intrinsics.checkNotNullParameter(layoutParams3, "$params");
                View view2 = this.d;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = intValue;
                ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = (int) ((((float) intValue) * ((float) this.f9725a)) / ((float) this.b));
                view2.setLayoutParams(layoutParams3);
            }
        });
        ObjectAnimator a2 = fz0.a(view, "alpha", 0.0f, 1.0f, 100, 300, new COUIMoveEaseInterpolator());
        a2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view) { // from class: com.oplus.aiunit.vision.t1n

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ View f10182a;

            {
                this.f10182a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view2 = this.f10182a;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                view2.setAlpha(((Float) animatedValue).floatValue());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofInt, a2, ofInt2);
        animatorSet.addListener(new u1n(this, view, c, c2));
        return animatorSet;
    }

    public final void f(Function1<? super Animator, Unit> function1) {
        ArrayList<Animator> arrayList = this.o;
        if (!arrayList.isEmpty()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            function1.invoke(animatorSet);
            return;
        }
        function1.invoke(null);
    }
}
